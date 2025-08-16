package pl.lj.iap_project.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.lj.iap_project.entity.AppUser;
import pl.lj.iap_project.entity.VerificationToken;

import java.util.Optional;

public interface VerificationTokenRepository extends JpaRepository<VerificationToken, Long> {
    Optional<VerificationToken> findByToken(String token);
    void deleteByUser(AppUser user);
}