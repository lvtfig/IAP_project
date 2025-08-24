package pl.lj.iap_project.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import pl.lj.iap_project.entity.AppUser;
import pl.lj.iap_project.entity.AppUserRole;
import pl.lj.iap_project.service.AppUserRoleService;
import pl.lj.iap_project.service.AppUserService;

import java.security.Principal;

@Controller
@RequiredArgsConstructor
public class UserManagementController {

    private final AppUserService appUserService;
    private final AppUserRoleService appUserRoleService;

    @PostMapping("/delete-user/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_MANAGER', 'ROLE_ADMIN')")
    public String deleteUser(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            appUserService.deleteUserById(id);
            redirectAttributes.addFlashAttribute("flashSuccess", "flash.user.delete.success");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("flashError", "flash.user.delete.error");
        }
        return "redirect:/client-list";
    }

    @GetMapping("/edit-user/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        AppUser user = appUserService.findById(id);
        model.addAttribute("user", user);
        model.addAttribute("allRoles", appUserRoleService.findAll());
        return "edit-user";
    }

    @PostMapping("/edit-user/{id}")
    public String updateUser(@PathVariable Long id,
                             @ModelAttribute("user") AppUser updatedUser,
                             @RequestParam(value = "roleId", required = false) Long roleId,
                             RedirectAttributes redirectAttributes,
                             Principal principal) {

        try {
            AppUser currentUser = appUserService.findByEmail(principal.getName()).orElseThrow();
            AppUser existingUser = appUserService.findById(id);

            // aktualizacja tylko podstawowych pól
            existingUser.setFirstName(updatedUser.getFirstName());
            existingUser.setLastName(updatedUser.getLastName());
            existingUser.setEmail(updatedUser.getEmail());
            existingUser.setEnabled(updatedUser.isEnabled());

            // jeśli edytuje admin – można zmienić rolę
            if (currentUser.getRole() != null
                    && "ROLE_ADMIN".equals(currentUser.getRole().getRole())
                    && roleId != null) {

                AppUserRole newRole = appUserRoleService.findById(roleId)
                        .orElseThrow(() -> new RuntimeException("Rola o podanym ID nie istnieje"));
                existingUser.setRole(newRole);
            }

            appUserService.save(existingUser);
            redirectAttributes.addFlashAttribute("flashSuccess", "flash.user.update.success");
        } catch (Exception ex) {
            redirectAttributes.addFlashAttribute("flashError", "flash.user.update.error");
        }

        return "redirect:/client-list";
    }
}