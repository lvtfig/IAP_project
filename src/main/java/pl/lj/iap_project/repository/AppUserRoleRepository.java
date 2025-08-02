package pl.lj.iap_project.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.lj.iap_project.entity.AppUserRole;

import java.util.Optional;

public interface AppUserRoleRepository extends JpaRepository<AppUserRole, Long> {
    Optional<AppUserRole> findByRole(String role);
}