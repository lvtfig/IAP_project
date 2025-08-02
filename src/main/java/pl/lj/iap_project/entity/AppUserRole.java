package pl.lj.iap_project.entity;

import jakarta.persistence.*;

@Entity
public class AppUserRole {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String role;

    // Konstruktor bezargumentowy (wymagany przez JPA)
    public AppUserRole() {
    }

    // Konstruktor z argumentem: rola
    public AppUserRole(String role) {
        this.role = role;
    }

    // Gettery i settery
    public Long getId() { return id; }

    public void setId(Long id) { this.id = id; }

    public String getRole() { return role; }

    public void setRole(String role) { this.role = role; }
}