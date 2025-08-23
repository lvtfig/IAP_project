package pl.lj.iap_project.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlElementWrapper;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@JacksonXmlRootElement(localName = "vehicle")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Vehicle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @JacksonXmlProperty(isAttribute = true)
    private Long id;

    @JacksonXmlProperty
    private String model;

    @JacksonXmlProperty
    private int year;

    @JacksonXmlProperty
    private int horsepower;

    @JacksonXmlProperty
    private String imageUrl;

    @JacksonXmlProperty
    private boolean available = true;

    //@JacksonXmlProperty
    //private int tags;

    @ManyToMany(cascade = {CascadeType.MERGE})
    @JoinTable(
            name = "vehicle_tags",
            joinColumns = @JoinColumn(name = "vehicle_id"),
            inverseJoinColumns = @JoinColumn(name = "tag_id")
    )
    @JacksonXmlElementWrapper(localName = "tags")
    @JacksonXmlProperty(localName = "tag")
    private List<VehicleTag> tags = new ArrayList<>();

    public Vehicle() {}

    public Vehicle(String model, int year, int horsepower, String imageUrl, boolean available) {
        this.model = model;
        this.year = year;
        this.horsepower = horsepower;
        this.imageUrl = imageUrl;
        this.available = available;
    }

    public Long getId() {
        return id;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public int getHorsepower() {
        return horsepower;
    }

    public void setHorsepower(int horsepower) {
        this.horsepower = horsepower;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public List<VehicleTag> getTags() {
        return tags;
    }

    public void setTags(List<VehicleTag> tags) {
        this.tags = tags;
    }
}