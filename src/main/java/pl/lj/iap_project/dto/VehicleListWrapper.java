package pl.lj.iap_project.dto;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlElementWrapper;
import pl.lj.iap_project.entity.Vehicle;

import java.util.List;

public class VehicleListWrapper {

    @JacksonXmlElementWrapper(useWrapping = false)
    public List<Vehicle> vehicles;

    public VehicleListWrapper() {}

    public VehicleListWrapper(List<Vehicle> vehicles) {
        this.vehicles = vehicles;
    }

    public List<Vehicle> getVehicles() {
        return vehicles;
    }

    public void setVehicles(List<Vehicle> vehicles) {
        this.vehicles = vehicles;
    }
}
