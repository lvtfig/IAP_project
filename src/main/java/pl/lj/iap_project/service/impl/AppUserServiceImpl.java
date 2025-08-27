package pl.lj.iap_project.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.lj.iap_project.dto.AppUserRegistrationDto;
import pl.lj.iap_project.entity.AppUser;
import pl.lj.iap_project.entity.AppUserRole;
import pl.lj.iap_project.entity.VerificationToken;
import pl.lj.iap_project.repository.AppUserRepository;
import pl.lj.iap_project.repository.AppUserRoleRepository;
import pl.lj.iap_project.repository.VerificationTokenRepository;
import pl.lj.iap_project.service.AppUserRoleService;
import pl.lj.iap_project.service.AppUserService;
import pl.lj.iap_project.service.VerificationTokenService;

import java.time.LocalDateTime;
import java.util.*;

@Service
public class AppUserServiceImpl implements AppUserService {

    private final AppUserRepository appUserRepository;
    private final AppUserRoleService appUserRoleService;
    private final VerificationTokenService verificationTokenService;
    private final PasswordEncoder passwordEncoder;
    private final JavaMailSender javaMailSender;
    private final VerificationTokenRepository verificationTokenRepository;
    private final AppUserRoleRepository appUserRoleRepository;

    @Autowired
    public AppUserServiceImpl(AppUserRepository appUserRepository,
                              AppUserRoleService appUserRoleService,
                              VerificationTokenService verificationTokenService,
                              PasswordEncoder passwordEncoder,
                              JavaMailSender javaMailSender,
                              VerificationTokenRepository verificationTokenRepository,
                              AppUserRoleRepository appUserRoleRepository) {
        this.appUserRepository = appUserRepository;
        this.appUserRoleService = appUserRoleService;
        this.verificationTokenService = verificationTokenService;
        this.passwordEncoder = passwordEncoder;
        this.javaMailSender = javaMailSender;
        this.verificationTokenRepository = verificationTokenRepository;
        this.appUserRoleRepository = appUserRoleRepository;
    }

    @Override
    public AppUser saveUser(AppUser user) {
        return appUserRepository.save(user);
    }

    @Override
    public Optional<AppUser> findByEmail(String email) {
        return appUserRepository.findByEmail(email);
    }

    @Override
    public void enableUser(String email) {
        appUserRepository.findByEmail(email).ifPresent(user -> {
            user.setEnabled(true);
            appUserRepository.save(user);
        });
    }

    @Override
    public boolean confirmToken(String token) {
        Optional<VerificationToken> optionalToken = verificationTokenService.findByToken(token);

        if (optionalToken.isEmpty()) {
            return false;
        }

        VerificationToken verificationToken = optionalToken.get();

        if (verificationToken.getExpiresAt().isBefore(LocalDateTime.now())) {
            return false;
        }

        AppUser user = verificationToken.getUser();
        user.setEnabled(true);
        appUserRepository.save(user);
        return true;
    }

    @Override
    public void registerUser(AppUserRegistrationDto dto, Locale locale) {
        // is email used already
        if (appUserRepository.findByEmail(dto.getEmail()).isPresent()) {
            throw new IllegalArgumentException("Użytkownik o podanym adresie e-mail już istnieje.");
        }

        // creating user
        AppUser user = new AppUser();
        user.setFirstName(dto.getFirstName());
        user.setLastName(dto.getLastName());
        user.setEmail(dto.getEmail());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setEnabled(false); // aktywacja dopiero po kliknięciu w link

        // user role
        AppUserRole clientRole = appUserRoleService.getRoleByName("ROLE_CLIENT");
        user.setRole(clientRole);

        // saving user
        appUserRepository.save(user);

        // creating token
        String token = UUID.randomUUID().toString();
        VerificationToken verificationToken = new VerificationToken(
                token,
                LocalDateTime.now(),
                LocalDateTime.now().plusHours(24),
                user
        );

        // saving token
        verificationTokenService.save(verificationToken);

        // sending activation email
        // Wczytaj odpowiedni bundle na podstawie locale
        ResourceBundle bundle = ResourceBundle.getBundle("i18n.messages", locale);
        String subject = bundle.getString("email.activation.subject");
        String content = bundle.getString("email.activation.content");

        // Podstawienie linku do treści
        String link = "http://localhost:8080/api/registration/confirm?token=" + token;
        String message = content + "\n" + link;

        // Wyślij wiadomość
        SimpleMailMessage mailMessage = new SimpleMailMessage();
        mailMessage.setTo(user.getEmail());
        mailMessage.setSubject(subject);
        mailMessage.setText(message);

        javaMailSender.send(mailMessage);
    }

    @Override
    public List<AppUser> findAll() {
        return appUserRepository.findAll();
    }

    @Transactional
    @Override
    public void deleteUserById(Long id) {
        Optional<AppUser> userOptional = appUserRepository.findById(id);
        if (userOptional.isPresent()) {
            AppUser user = userOptional.get();
            verificationTokenRepository.deleteByUser(user);  // najpierw usuń token
            appUserRepository.delete(user);                    // potem usuń użytkownika
        }
    }

    @Override
    public AppUser findById(Long id) {
        return appUserRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Użytkownik nie istnieje"));
    }

    @Override
    public void updateUser(Long id, AppUser updatedUser) {
        Optional<AppUser> optionalUser = appUserRepository.findById(id);

        if (optionalUser.isPresent()) {
            AppUser user = optionalUser.get();

            user.setFirstName(updatedUser.getFirstName());
            user.setLastName(updatedUser.getLastName());
            user.setEmail(updatedUser.getEmail());
            user.setEnabled(updatedUser.isEnabled());

            // UWAGA: tylko jeśli przesłano nową rolę
            if (updatedUser.getRole() != null && updatedUser.getRole().getId() != null) {
                user.setRole(updatedUser.getRole());
            }

            appUserRepository.save(user);
        }
    }

    @Override
    public void save(AppUser user) {
        appUserRepository.save(user);
    }

}