package pl.lj.iap_project.entity;

import jakarta.persistence.*;
import java.util.Set;

@Entity
public class AppUserRole {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String role;

    @OneToMany(mappedBy = "role")
    private Set<AppUser> users; // odwrotna relacja (opcjonalna do użycia, ale dobra praktyka)

    public AppUserRole() {}

    public AppUserRole(String role) {
        this.role = role;
    }

    public Long getId() { return id; }

    public void setId(Long id) { this.id = id; }

    public String getRole() { return role; }

    public void setRole(String role) { this.role = role; }

    public Set<AppUser> getUsers() { return users; }

    public void setUsers(Set<AppUser> users) { this.users = users; }
}