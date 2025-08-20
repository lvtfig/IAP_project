package pl.lj.iap_project.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import pl.lj.iap_project.entity.Reservation;
import pl.lj.iap_project.entity.ReservationStatus;
import pl.lj.iap_project.repository.ReservationRepository;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;

@Component
public class ReservationScheduler {

    private static final Logger logger = LoggerFactory.getLogger(ReservationScheduler.class);

    private final ReservationRepository reservationRepository;

    public ReservationScheduler(ReservationRepository reservationRepository) {
        this.reservationRepository = reservationRepository;
    }

    @Scheduled(fixedRate = 30000) // co 30 sekund
    public void rejectUnconfirmedReservations() {
        logger.info("Sprawdzanie niepotwierdzonych rezerwacji – {}", LocalDateTime.now());

        List<Reservation> pendingReservations = reservationRepository.findByStatus(ReservationStatus.PENDING);
        LocalDateTime now = LocalDateTime.now();

        for (Reservation reservation : pendingReservations) {
            Duration duration = Duration.between(reservation.getCreatedAt(), now);
            if (duration.toMinutes() >= 1) {
                logger.info("Odrzucanie rezerwacji ID={} – minęła 1 minuta od utworzenia.", reservation.getId());

                reservation.setStatus(ReservationStatus.REJECTED);
                reservation.setCompleted(true);
                reservation.setDecisionAt(now);
                reservationRepository.save(reservation);
            }
        }
    }
}