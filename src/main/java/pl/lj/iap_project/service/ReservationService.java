package pl.lj.iap_project.service;

import pl.lj.iap_project.entity.Reservation;
import pl.lj.iap_project.entity.AppUser;
import pl.lj.iap_project.entity.Vehicle;
import pl.lj.iap_project.entity.ReservationStatus;

import java.util.List;
import java.util.Optional;

public interface ReservationService {
    Reservation save(Reservation reservation);
    List<Reservation> findByCustomer(AppUser customer);
    List<Reservation> findByStatus(ReservationStatus status);
    Optional<Reservation> findByVehicleAndStatus(Vehicle vehicle, ReservationStatus status);
    List<Reservation> findByVehicle(Vehicle vehicle);
    Optional<Reservation> findById(Long id);
    List<Reservation> findAll();
    List<Reservation> findByCustomerAndCompleted(AppUser user, boolean completed);
    void delete(Reservation reservation);
    List<Reservation> findByStatusAndCompleted(ReservationStatus status, boolean completed);
}
