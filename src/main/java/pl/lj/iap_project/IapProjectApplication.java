package pl.lj.iap_project;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import pl.lj.iap_project.entity.AppUserRole;
import pl.lj.iap_project.entity.Vehicle;
import pl.lj.iap_project.entity.VehicleTag;
import pl.lj.iap_project.repository.VehicleRepository;
import pl.lj.iap_project.repository.VehicleTagRepository;
import pl.lj.iap_project.service.AppUserRoleService;
import org.springframework.scheduling.annotation.EnableScheduling;

import java.util.List;

@SpringBootApplication(scanBasePackages = "pl.lj.iap_project")
@EnableScheduling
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

    @Bean
    public CommandLineRunner loadVehicles(
            VehicleRepository vehicleRepository,
            VehicleTagRepository vehicleTagRepository
    ) {
        return args -> {
            if (vehicleRepository.count() == 0) {

                VehicleTag tagMiejskie = vehicleTagRepository.save(new VehicleTag("miejski"));
                VehicleTag tagSportowe = vehicleTagRepository.save(new VehicleTag("sportowy"));
                VehicleTag tagElektryczne = vehicleTagRepository.save(new VehicleTag("elektryczny"));

                Vehicle v1 = new Vehicle("Toyota Corolla", 2020, 132, "/toyota.jpg", true);
                v1.setTags(List.of(tagMiejskie));

                Vehicle v2 = new Vehicle("Ford Mustang", 2018, 450, "/mustang.jpg", true);
                v2.setTags(List.of(tagSportowe));

                Vehicle v3 = new Vehicle("Tesla Model 3", 2022, 283, "/tesla.jpg", true);
                v3.setTags(List.of(tagElektryczne, tagMiejskie));

                vehicleRepository.saveAll(List.of(v1, v2, v3));
            }
        };
    }
}