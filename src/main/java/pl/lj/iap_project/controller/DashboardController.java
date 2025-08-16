package pl.lj.iap_project.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import pl.lj.iap_project.util.RoleUtils;

import java.security.Principal;

@Controller
public class DashboardController {


    /*
    @GetMapping("/dashboard")
    public String dashboard(Principal principal, Model model) {
        model.addAttribute("email", principal.getName());
        return "dashboard";
    }
     */

    @GetMapping("/dashboard")
    public String dashboard(Principal principal, Model model) {
        if (principal != null) {
            model.addAttribute("user", principal.getName());
        } else {
            model.addAttribute("user", "Gość"); // albo "Niezalogowany"
        }
        return "dashboard";
    }

    @GetMapping("/dashboard-manager")
    public String dashboardManager(Principal principal, Model model) {
        model.addAttribute("username", principal.getName());
        return "dashboard-manager";
    }

    @GetMapping("/dashboard-admin")
    public String dashboardAdmin(Principal principal, Model model) {
        model.addAttribute("username", principal.getName());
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