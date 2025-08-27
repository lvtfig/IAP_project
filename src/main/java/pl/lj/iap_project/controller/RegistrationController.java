package pl.lj.iap_project.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import pl.lj.iap_project.dto.AppUserRegistrationDto;
import pl.lj.iap_project.service.AppUserService;
import pl.lj.iap_project.service.RecaptchaService;

import java.util.Locale;

@Controller
public class RegistrationController {

    private final AppUserService appUserService;
    private final RecaptchaService recaptchaService;

    @Autowired
    public RegistrationController(AppUserService appUserService, RecaptchaService recaptchaService) {
        this.appUserService = appUserService;
        this.recaptchaService = recaptchaService;
    }

    @GetMapping("/register")
    public String showRegistrationForm(Model model) {
        model.addAttribute("appUser", new AppUserRegistrationDto());
        return "register";
    }

    @PostMapping("/register")
    public String register(@ModelAttribute("appUser") @Valid AppUserRegistrationDto userDto,
                           BindingResult result,
                           @RequestParam(name = "g-recaptcha-response") String recaptchaResponse,
                           Model model) {
        // Walidacja recaptcha
        boolean isCaptchaValid = recaptchaService.verifyCaptcha(recaptchaResponse);
        if (!isCaptchaValid) {
            model.addAttribute("captchaError", "Potwierdź, że nie jesteś robotem.");
            return "register";
        }

        if (result.hasErrors()) {
            return "register";
        }

        try {
            Locale locale = LocaleContextHolder.getLocale();
            appUserService.registerUser(userDto, locale);
        } catch (IllegalArgumentException e) {
            model.addAttribute("error", e.getMessage());
            return "register";
        }

        return "redirect:/register-success";
    }

    @GetMapping("/register-success")
    public String showSuccessPage() {
        return "registration-success";
    }

    @GetMapping("/api/registration/confirm")
    @ResponseBody
    public String confirm(@RequestParam("token") String token) {
        boolean confirmed = appUserService.confirmToken(token);
        if (confirmed) {
            return "Konto zostało aktywowane! Account has been activated!";
        } else {
            return "Nieprawidłowy lub wygasły token.";
        }
    }
}