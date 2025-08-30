package pl.lj.iap_project.controller;

import java.io.IOException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import pl.lj.iap_project.entity.*;
import pl.lj.iap_project.service.*;
import pl.lj.iap_project.util.RoleUtils;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.stream.Collectors;

@Controller
public class ReservationController {

    private final ReservationService reservationService;
    private final VehicleService vehicleService;
    private final AppUserService appUserService;

    @Autowired
    public ReservationController(ReservationService reservationService,
                                 VehicleService vehicleService,
                                 AppUserService appUserService) {
        this.reservationService = reservationService;
        this.vehicleService = vehicleService;
        this.appUserService = appUserService;
    }

    @PostMapping("/reserve/{vehicleId}")
    public String reserveVehicle(@PathVariable Long vehicleId,
                                 @AuthenticationPrincipal UserDetails currentUser,
                                 HttpServletRequest request) {
        Optional<Vehicle> vehicleOpt = vehicleService.findById(vehicleId);
        if (vehicleOpt.isEmpty()) {
            return "redirect:/offer?error=vehicle_not_found";
        }

        Vehicle vehicle = vehicleOpt.get();

        // Jeśli pojazd jest już zarezerwowany — nie pozwalamy
        if (reservationService.findByVehicleAndStatus(vehicle, ReservationStatus.CONFIRMED).isPresent()) {
            return "redirect:/offer?error=already_reserved";
        }

        // Jeśli użytkownik już złożył PENDING na ten pojazd — nie dublujemy
        if (reservationService.findByVehicleAndStatus(vehicle, ReservationStatus.PENDING).isPresent()) {
            return "redirect:/offer?error=already_pending";
        }

        AppUser user = appUserService.findByEmail(currentUser.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Reservation reservation = new Reservation();
        reservation.setVehicle(vehicle);
        reservation.setCustomer(user);
        reservation.setStatus(ReservationStatus.PENDING);

        reservationService.save(reservation);

        return "redirect:/offer?success=pending";
    }

    @GetMapping("/all-reservations")
    public String showAllReservations(Model model) {
        List<Reservation> reservations = reservationService.findAll();

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
        List<String> formattedDates = reservations.stream()
                .map(r -> r.getCreatedAt().format(formatter))
                .collect(Collectors.toList());

        model.addAttribute("reservations", reservations);
        model.addAttribute("formattedDates", formattedDates);
        model.addAttribute("dashboardUrl", RoleUtils.getDashboardRedirectPath());

        return "all-reservations";
    }

    @PostMapping("/reservation/accept/{id}")
    public String acceptReservation(@PathVariable Long id) {
        Reservation reservation = reservationService.findById(id)
                .orElseThrow(() -> new RuntimeException("Reservation not found"));

        reservation.setStatus(ReservationStatus.CONFIRMED);
        reservation.setDecisionAt(LocalDateTime.now());

        reservationService.save(reservation);
        return "redirect:/all-reservations?success=accepted";
    }

    @PostMapping("/reservation/reject/{id}")
    public String rejectReservation(@PathVariable Long id) {
        Reservation reservation = reservationService.findById(id)
                .orElseThrow(() -> new RuntimeException("Reservation not found"));

        reservation.setStatus(ReservationStatus.REJECTED);
        reservation.setDecisionAt(LocalDateTime.now());

        reservationService.save(reservation);
        return "redirect:/all-reservations?success=rejected";
    }

    @GetMapping("/my-reservations")
    public String showMyReservations(Model model, @AuthenticationPrincipal UserDetails currentUser) {
        AppUser user = appUserService.findByEmail(currentUser.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));

        List<Reservation> activeReservations = reservationService.findByCustomer(user).stream()
                .filter(r -> r.getStatus() == ReservationStatus.PENDING || r.getStatus() == ReservationStatus.CONFIRMED)
                .sorted(Comparator.comparing(Reservation::getDecisionAt, Comparator.nullsLast(Comparator.reverseOrder())))
                .toList();

        List<Reservation> historyReservations = reservationService.findByCustomer(user).stream()
                .filter(r -> r.getStatus() == ReservationStatus.REJECTED || r.isCompleted()
                        || r.getStatus() == ReservationStatus.CANCELLED_BY_USER)
                .sorted(Comparator.comparing(Reservation::getDecisionAt, Comparator.nullsLast(Comparator.reverseOrder())))
                .toList();

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

        List<String> formattedActiveDates = activeReservations.stream()
                .map(r -> r.getCreatedAt().format(formatter))
                .collect(Collectors.toList());

        List<String> formattedHistoryDates = historyReservations.stream()
                .map(r -> r.getCreatedAt().format(formatter))
                .collect(Collectors.toList());

        model.addAttribute("activeReservations", activeReservations);
        model.addAttribute("completedReservations", historyReservations);
        model.addAttribute("activeDates", formattedActiveDates);
        model.addAttribute("historyDates", formattedHistoryDates);
        model.addAttribute("dashboardUrl", RoleUtils.getDashboardRedirectPath());

        return "my-reservations";
    }

    @PostMapping("/reservation/cancel/{id}")
    public String cancelReservation(@PathVariable Long id,
                                    @AuthenticationPrincipal UserDetails currentUser) {
        Reservation reservation = reservationService.findById(id)
                .orElseThrow(() -> new RuntimeException("Reservation not found"));

        // bezpieczeństwo: tylko właściciel może anulować
        if (!reservation.getCustomer().getEmail().equals(currentUser.getUsername())) {
            return "redirect:/my-reservations?error=unauthorized";
        }

        // tylko PENDING można anulować
        if (reservation.getStatus() == ReservationStatus.PENDING) {
            reservation.setStatus(ReservationStatus.CANCELLED_BY_USER);
            reservation.setDecisionAt(LocalDateTime.now());
            reservation.setCompleted(true);
            reservationService.save(reservation);
            return "redirect:/my-reservations?success=cancelled";
        }

        return "redirect:/my-reservations?error=invalid_status";
    }

    @PostMapping("/reservation/finish/{id}")
    public String finishReservation(@PathVariable Long id,
                                    @AuthenticationPrincipal UserDetails currentUser) {
        Reservation reservation = reservationService.findById(id)
                .orElseThrow(() -> new RuntimeException("Reservation not found"));

        if (!reservation.getCustomer().getEmail().equals(currentUser.getUsername())) {
            return "redirect:/my-reservations?error=unauthorized";
        }

        if (reservation.getStatus() == ReservationStatus.CONFIRMED && !reservation.isCompleted()) {
            reservation.setCompleted(true);
            reservation.setStatus(ReservationStatus.COMPLETED); // ← TO TU JEST KLUCZOWE
            reservation.setDecisionAt(LocalDateTime.now());
            reservationService.save(reservation);

            // ODBLOKOWANIE POJAZDU
            Vehicle vehicle = reservation.getVehicle();
            vehicle.setAvailable(true);
            vehicleService.save(vehicle);

            return "redirect:/my-reservations?success=finished";
        }

        return "redirect:/my-reservations?error=invalid_status";
    }

    @Autowired
    private InvoiceService invoiceService;

    @GetMapping("/reservation/invoice/{id}")
    public void generateInvoice(@PathVariable Long id,
                                @AuthenticationPrincipal UserDetails currentUser,
                                HttpServletResponse response) {
        try {
            Reservation reservation = reservationService.findById(id)
                    .orElseThrow(() -> new RuntimeException("Reservation not found"));

            if (!reservation.getCustomer().getEmail().equals(currentUser.getUsername())) {
                response.sendError(HttpServletResponse.SC_FORBIDDEN, "Brak dostępu do tej faktury.");
                return;
            }

            if (reservation.getStatus() != ReservationStatus.CONFIRMED &&
                    reservation.getStatus() != ReservationStatus.COMPLETED) {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST,
                        "Faktura dostępna tylko dla potwierdzonych lub zakończonych rezerwacji.");
                return;
            }

            Locale locale = LocaleContextHolder.getLocale();
            invoiceService.generateInvoice(reservation, response, locale);

        } catch (IOException e) {
            try {
                response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                        "Błąd podczas generowania faktury.");
            } catch (IOException ignored) {
            }
        }
    }
}