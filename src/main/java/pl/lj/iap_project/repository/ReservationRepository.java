package pl.lj.iap_project.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.lj.iap_project.entity.Reservation;
import pl.lj.iap_project.entity.Vehicle;
import pl.lj.iap_project.entity.AppUser;
import pl.lj.iap_project.entity.ReservationStatus;

import java.util.List;
import java.util.Optional;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {
    List<Reservation> findByCustomer(AppUser customer);
    List<Reservation> findByStatus(ReservationStatus status);
    Optional<Reservation> findByVehicleAndStatus(Vehicle vehicle, ReservationStatus status);
    List<Reservation> findByVehicle(Vehicle vehicle);
    List<Reservation> findByCustomerAndCompleted(AppUser customer, boolean completed);
    List<Reservation> findByStatusAndCompleted(ReservationStatus status, boolean completed);
}