package pl.lj.iap_project.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;
import pl.lj.iap_project.entity.AppUser;
import pl.lj.iap_project.repository.AppUserRepository;
import pl.lj.iap_project.service.AppUserDetailsService;

@Service
public class AppUserDetailsServiceImpl implements AppUserDetailsService {

    private final AppUserRepository appUserRepository;

    @Autowired
    public AppUserDetailsServiceImpl(AppUserRepository appUserRepository) {
        this.appUserRepository = appUserRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        AppUser user = appUserRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("Nie znaleziono użytkownika o adresie: " + email));

        if (!user.isEnabled()) {
            throw new UsernameNotFoundException("Konto użytkownika nie zostało jeszcze aktywowane");
        }

        return new org.springframework.security.core.userdetails.User(
                user.getEmail(),
                user.getPassword(),
                user.isEnabled(),
                true,
                true,
                true,
                user.getRoles().stream()
                        .map(role -> new SimpleGrantedAuthority(role.getRole())) // <- ważne
                        .toList()
        );
    }
}
