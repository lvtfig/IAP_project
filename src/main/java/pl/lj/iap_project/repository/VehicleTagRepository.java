package pl.lj.iap_project.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.lj.iap_project.entity.VehicleTag;

public interface VehicleTagRepository extends JpaRepository<VehicleTag, Long> {
}
