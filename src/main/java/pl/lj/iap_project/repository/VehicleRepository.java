package pl.lj.iap_project.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.lj.iap_project.entity.Vehicle;

public interface VehicleRepository extends JpaRepository<Vehicle, Long> {
}