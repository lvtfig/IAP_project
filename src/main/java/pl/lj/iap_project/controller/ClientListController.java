package pl.lj.iap_project.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import pl.lj.iap_project.entity.AppUser;
import pl.lj.iap_project.entity.AppUserRole;
import pl.lj.iap_project.service.AppUserService;
import pl.lj.iap_project.util.RoleUtils;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Controller
public class ClientListController {

    private final AppUserService appUserService;

    @Autowired
    public ClientListController(AppUserService appUserService) {
        this.appUserService = appUserService;
    }

    @PreAuthorize("hasAnyAuthority('ROLE_MANAGER', 'ROLE_ADMIN')")
    @GetMapping("/client-list")
    public String showClientList(Model model) {
        List<AppUser> users = appUserService.findAll();

        List<AppUser> admins = users.stream()
                .filter(u -> u.getRole() != null && u.getRole().getRole().equals("ROLE_ADMIN"))
                .sorted(Comparator.comparingLong(AppUser::getId))
                .collect(Collectors.toList());

        List<AppUser> managers = users.stream()
                .filter(u -> u.getRole() != null && u.getRole().getRole().equals("ROLE_MANAGER"))
                .sorted(Comparator.comparingLong(AppUser::getId))
                .collect(Collectors.toList());

        List<AppUser> clients = users.stream()
                .filter(u -> u.getRole() != null && u.getRole().getRole().equals("ROLE_CLIENT"))
                .sorted(Comparator.comparingLong(AppUser::getId))
                .collect(Collectors.toList());

        model.addAttribute("admins", admins);
        model.addAttribute("managers", managers);
        model.addAttribute("clients", clients);
        model.addAttribute("dashboardUrl", RoleUtils.getDashboardRedirectPath());

        return "client-list";
    }

    @GetMapping("/delete-user/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_MANAGER', 'ROLE_ADMIN')")
    public String deleteUser(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            appUserService.deleteUserById(id);
            redirectAttributes.addFlashAttribute("successMessage", "Użytkownik został usunięty.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Nie udało się usunąć użytkownika.");
        }
        return "redirect:/client-list";
    }
}