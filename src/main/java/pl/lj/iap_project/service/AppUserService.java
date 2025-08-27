package pl.lj.iap_project.service;

import pl.lj.iap_project.dto.AppUserRegistrationDto;
import pl.lj.iap_project.entity.AppUser;

import java.util.List;
import java.util.Locale;
import java.util.Optional;

public interface AppUserService {
    AppUser saveUser(AppUser user);
    Optional<AppUser> findByEmail(String email);
    void enableUser(String email);
    //void registerUser(AppUser user);
    void registerUser(AppUserRegistrationDto dto, Locale locale);
    boolean confirmToken(String token);
    List<AppUser> findAll();
    void deleteUserById(Long id);
    AppUser findById(Long id);
    void updateUser(Long id, AppUser updatedUser);
    void save(AppUser user);
}