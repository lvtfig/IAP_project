package pl.lj.iap_project.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pl.lj.iap_project.entity.Vehicle;
import pl.lj.iap_project.repository.VehicleRepository;
import pl.lj.iap_project.service.VehicleService;

import java.util.List;

@Service
public class VehicleServiceImpl implements VehicleService {

    @Autowired
    private VehicleRepository vehicleRepository;

    @Override
    public List<Vehicle> findAll() {
        return vehicleRepository.findAll();
    }

    @Override
    public Vehicle findById(Long id) {
        return vehicleRepository.findById(id).orElseThrow();
    }

    @Override
    public void reserve(Long id) {
        Vehicle vehicle = findById(id);
        vehicle.setAvailable(false);
        vehicleRepository.save(vehicle);
    }
}
