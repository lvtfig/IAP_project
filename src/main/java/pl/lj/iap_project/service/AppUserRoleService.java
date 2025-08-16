package pl.lj.iap_project.service;

import pl.lj.iap_project.entity.AppUserRole;

import java.util.List;
import java.util.Optional;

public interface AppUserRoleService {
    AppUserRole save(AppUserRole role);
    AppUserRole getRoleByName(String role);
    Optional<AppUserRole> findByRole(String role);
    List<AppUserRole> findAll();
    Optional<AppUserRole> findById(Long id);
}