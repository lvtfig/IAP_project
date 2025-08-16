package pl.lj.iap_project.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pl.lj.iap_project.entity.AppUserRole;
import pl.lj.iap_project.repository.AppUserRoleRepository;
import pl.lj.iap_project.service.AppUserRoleService;

import java.util.List;
import java.util.Optional;

@Service
public class AppUserRoleServiceImpl implements AppUserRoleService {

    private final AppUserRoleRepository appUserRoleRepository;

    @Autowired
    public AppUserRoleServiceImpl(AppUserRoleRepository appUserRoleRepository) {
        this.appUserRoleRepository = appUserRoleRepository;
    }

    @Override
    public AppUserRole save(AppUserRole role) {
        return appUserRoleRepository.save(role);
    }

    @Override
    public Optional<AppUserRole> findByRole(String role) {
        return appUserRoleRepository.findByRole(role);
    }

    @Override
    public AppUserRole getRoleByName(String role) {
        return appUserRoleRepository.findByRole(role)
                .orElseThrow(() -> new RuntimeException("Role not found: " + role));
    }

    @Override
    public List<AppUserRole> findAll() {
        return appUserRoleRepository.findAll();
    }

    @Override
    public Optional<AppUserRole> findById(Long id) {
        return appUserRoleRepository.findById(id);
    }
}