package pl.lj.iap_project.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import pl.lj.iap_project.entity.ReservationStatus;
import pl.lj.iap_project.service.ReservationService;
import pl.lj.iap_project.service.VehicleService;
import pl.lj.iap_project.util.RoleUtils;

import java.security.Principal;

@Controller
public class VehicleController {

    private final VehicleService vehicleService;
    private final ReservationService reservationService;

    @Autowired
    public VehicleController(VehicleService vehicleService, ReservationService reservationService) {
        this.vehicleService = vehicleService;
        this.reservationService = reservationService;
        //this.findByStatusAndCompleted = findByStatusAndCompleted;
    }

    @GetMapping("/offer")
    public String showOfferPage(Model model, Principal principal) {
        model.addAttribute("vehicles", vehicleService.findAll());
        model.addAttribute("confirmedReservations", reservationService.findByStatusAndCompleted(ReservationStatus.CONFIRMED, false));
        model.addAttribute("pendingReservations", reservationService.findByStatus(ReservationStatus.PENDING));
        model.addAttribute("currentUserEmail", principal != null ? principal.getName() : "");
        model.addAttribute("dashboardUrl", RoleUtils.getDashboardRedirectPath());
        return "offer";
    }
}