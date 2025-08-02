package pl.lj.iap_project;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import pl.lj.iap_project.entity.AppUserRole;
import pl.lj.iap_project.service.AppUserRoleService;

@SpringBootApplication
public class IapProjectApplication {

    public static void main(String[] args) {
        SpringApplication.run(IapProjectApplication.class, args);
    }

    @Bean
    public CommandLineRunner run(AppUserRoleService roleService) {
        return args -> {
            String[] roles = {"ROLE_ADMIN", "ROLE_MANAGER", "ROLE_CLIENT"};
            for (String role : roles) {
                if (roleService.findByRole(role).isEmpty()) {
                    roleService.save(new AppUserRole(role));
                }
            }
        };
    }
}