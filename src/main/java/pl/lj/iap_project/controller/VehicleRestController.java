package pl.lj.iap_project.controller;

import org.springframework.web.bind.annotation.*;
import pl.lj.iap_project.dto.VehicleListWrapper;
import pl.lj.iap_project.service.VehicleService;

@RestController
@RequestMapping("/api/vehicles")
public class VehicleRestController {

    private final VehicleService vehicleService;

    public VehicleRestController(VehicleService vehicleService) {
        this.vehicleService = vehicleService;
    }

    @GetMapping(produces = { "application/json", "application/xml" })
    public VehicleListWrapper getAllVehicles() {
        return new VehicleListWrapper(vehicleService.getAllVehicles());
    }
}