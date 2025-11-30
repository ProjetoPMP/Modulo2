package com.mod2.citizen.spring.infrastructure.persistence.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "citizen_account")
public class CitizenAccountEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;
    private String password;
    private boolean active;

    public Long getId() { return id; }
    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public boolean isActive() { return active; }

    public void setUsername(String username) { this.username = username; }
    public void setPassword(String password) { this.password = password; }
    public void setActive(boolean active) { this.active = active; }
}
