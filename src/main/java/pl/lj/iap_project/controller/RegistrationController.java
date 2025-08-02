package pl.lj.iap_project.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import pl.lj.iap_project.dto.AppUserRegistrationDto;
import pl.lj.iap_project.service.AppUserService;

@Controller
public class RegistrationController {

    private final AppUserService appUserService;

    @Autowired
    public RegistrationController(AppUserService appUserService) {
        this.appUserService = appUserService;
    }

    @GetMapping("/register")
    public String showRegistrationForm(Model model) {
        model.addAttribute("appUser", new AppUserRegistrationDto());
        return "register";
    }

    @PostMapping("/register")
    public String register(@ModelAttribute("appUser") @Valid AppUserRegistrationDto userDto,
                           BindingResult result,
                           Model model) {
        if (result.hasErrors()) {
            return "register";
        }

        try {
            appUserService.registerUser(userDto);
        } catch (IllegalArgumentException e) {
            model.addAttribute("error", e.getMessage()); // zmieniono nazwę na 'error'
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
            return "Konto zostało aktywowane!";
        } else {
            return "Nieprawidłowy lub wygasły token.";
        }
    }
}