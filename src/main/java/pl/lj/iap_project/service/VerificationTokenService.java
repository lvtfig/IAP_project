package pl.lj.iap_project.service;

import pl.lj.iap_project.entity.VerificationToken;

import java.util.Optional;

public interface VerificationTokenService {
    void save(VerificationToken token);
    Optional<VerificationToken> findByToken(String token);
}