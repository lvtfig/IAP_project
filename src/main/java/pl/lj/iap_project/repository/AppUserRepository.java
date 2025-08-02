package pl.lj.iap_project.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.lj.iap_project.entity.AppUser;

import java.util.Optional;

public interface AppUserRepository extends JpaRepository<AppUser, Long> {
    Optional<AppUser> findByEmail(String email);
}