package pl.lj.iap_project.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import pl.lj.iap_project.service.VehicleService;

@Controller
public class VehicleController {

    private final VehicleService vehicleService;

    @Autowired
    public VehicleController(VehicleService vehicleService) {
        this.vehicleService = vehicleService;
    }

    @GetMapping("/offer")
    public String showOfferPage(Model model) {
        model.addAttribute("vehicles", vehicleService.findAll());
        return "offer"; // będzie szukać pliku offer.jsp
    }
}