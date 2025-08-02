package pl.lj.iap_project.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
public class VerificationToken {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String token;

    private LocalDateTime createdAt;
    private LocalDateTime expiresAt;

    @OneToOne
    @JoinColumn(nullable = false, name = "app_user_id")
    private pl.lj.iap_project.entity.AppUser user;

    public VerificationToken() {}

    public VerificationToken(String token, LocalDateTime createdAt, LocalDateTime expiresAt, pl.lj.iap_project.entity.AppUser user) {
        this.token = token;
        this.createdAt = createdAt;
        this.expiresAt = expiresAt;
        this.user = user;
    }

    // Gettery i settery

    public Long getId() { return id; }

    public String getToken() { return token; }

    public void setToken(String token) { this.token = token; }

    public LocalDateTime getCreatedAt() { return createdAt; }

    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getExpiresAt() { return expiresAt; }

    public void setExpiresAt(LocalDateTime expiresAt) { this.expiresAt = expiresAt; }

    public pl.lj.iap_project.entity.AppUser getUser() { return user; }

    public void setUser(pl.lj.iap_project.entity.AppUser user) { this.user = user; }
}