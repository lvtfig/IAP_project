package pl.lj.iap_project.service;

import pl.lj.iap_project.entity.Vehicle;

import java.util.List;
import java.util.Optional;

public interface VehicleService {
    List<Vehicle> findAll();
    void reserve(Long id);
    Optional<Vehicle> findById(Long id);
    void save(Vehicle vehicle);
    List<Vehicle> getAllVehicles();
}
