package pl.lj.iap_project.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import pl.lj.iap_project.entity.AppUser;
import pl.lj.iap_project.service.AppUserService;
import pl.lj.iap_project.util.RoleUtils;

import java.security.Principal;

@Controller
public class DashboardController {

    @Autowired
    private AppUserService appUserService;

    @GetMapping("/dashboard")
    public String dashboard(Principal principal, Model model) {
        String email = principal.getName();
        AppUser user = appUserService.findByEmail(email).orElseThrow();

        model.addAttribute("fullUserInfo", user.getFirstName() + " " +
                user.getLastName() + " (" + user.getEmail() + ")");
        return "dashboard";
    }

    @GetMapping("/dashboard-manager")
    public String dashboardManager(Principal principal, Model model) {
        String email = principal.getName();
        AppUser user = appUserService.findByEmail(email).orElseThrow();

        model.addAttribute("fullUserInfo", user.getFirstName() + " " +
                user.getLastName() + " (" + user.getEmail() + ")");
        return "dashboard-manager";
    }

    @GetMapping("/dashboard-admin")
    public String dashboardAdmin(Principal principal, Model model) {
        String email = principal.getName();
        AppUser user = appUserService.findByEmail(email).orElseThrow();

        model.addAttribute("fullUserInfo", user.getFirstName() + " " +
                user.getLastName() + " (" + user.getEmail() + ")");
        return "dashboard-admin";
    }

    @GetMapping("/access-denied")
    public String accessDenied() {
        return "access-denied";
    }

    @GetMapping("/redirect-dashboard")
    public String redirectToDashboard(Principal principal) {
        if (principal != null) {
            return "redirect:" + RoleUtils.getDashboardRedirectPath();
        }
        return "redirect:/login";
    }
}