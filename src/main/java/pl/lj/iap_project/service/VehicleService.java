package pl.lj.iap_project.service;

import pl.lj.iap_project.entity.Vehicle;

import java.util.List;

public interface VehicleService {
    List<Vehicle> findAll();
    Vehicle findById(Long id);
    void reserve(Long id);
}
