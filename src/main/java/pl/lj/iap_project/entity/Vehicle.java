package pl.lj.iap_project.entity;

import jakarta.persistence.*;

@Entity
public class Vehicle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String model;
    private int year;
    private int horsepower;
    private String imageUrl;
    private boolean available = true;

    public Vehicle() {
        // Bezargumentowy konstruktor wymagany przez JPA
    }

    public Vehicle(String model, int year, int horsepower, String imageUrl, boolean available) {
        this.model = model;
        this.year = year;
        this.horsepower = horsepower;
        this.imageUrl = imageUrl;
        this.available = available;
    }

    // GETTERY I SETTERY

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
}