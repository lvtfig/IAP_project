package pl.lj.iap_project.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pl.lj.iap_project.entity.Reservation;
import pl.lj.iap_project.entity.AppUser;
import pl.lj.iap_project.entity.Vehicle;
import pl.lj.iap_project.entity.ReservationStatus;
import pl.lj.iap_project.repository.ReservationRepository;
import pl.lj.iap_project.service.ReservationService;

import java.util.List;
import java.util.Optional;

@Service
public class ReservationServiceImpl implements ReservationService {

    private final ReservationRepository reservationRepository;

    @Autowired
    public ReservationServiceImpl(ReservationRepository reservationRepository) {
        this.reservationRepository = reservationRepository;
    }

    @Override
    public Reservation save(Reservation reservation) {
        return reservationRepository.save(reservation);
    }

    @Override
    public List<Reservation> findByCustomer(AppUser customer) {
        return reservationRepository.findByCustomer(customer);
    }

    @Override
    public List<Reservation> findByStatus(ReservationStatus status) {
        return reservationRepository.findByStatus(status);
    }

    @Override
    public Optional<Reservation> findByVehicleAndStatus(Vehicle vehicle, ReservationStatus status) {
        return reservationRepository.findByVehicleAndStatus(vehicle, status);
    }

    @Override
    public List<Reservation> findByVehicle(Vehicle vehicle) {
        return reservationRepository.findByVehicle(vehicle);
    }

    @Override
    public Optional<Reservation> findById(Long id) {
        return reservationRepository.findById(id);
    }

    @Override
    public List<Reservation> findAll() {
        return reservationRepository.findAll();
    }

    @Override
    public List<Reservation> findByCustomerAndCompleted(AppUser user, boolean completed) {
        return reservationRepository.findByCustomerAndCompleted(user, completed);
    }

    @Override
    public void delete(Reservation reservation) {
        reservationRepository.delete(reservation);
    }

    @Override
    public List<Reservation> findByStatusAndCompleted(ReservationStatus status, boolean completed) {
        return reservationRepository.findByStatusAndCompleted(status, completed);
    }
}