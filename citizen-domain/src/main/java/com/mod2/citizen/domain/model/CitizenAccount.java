package com.mod2.citizen.domain.model;

import java.util.Objects;

public class CitizenAccount {

    private Long id;
    private String username;
    private String password;
    private boolean active;

    public CitizenAccount(Long id, String username, String password, boolean active) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.active = active;
    }

    public CitizenAccount(String username, String password) {
        this(null, username, password, true);
    }

    public Long getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public boolean isActive() {
        return active;
    }

    public void deactivate() {
        this.active = false;
    }

    @Override
    public boolean equals(Object o) {

        if (this == o) return true;

        if (!(o instanceof CitizenAccount)) return false;

        CitizenAccount that = (CitizenAccount) o;

        return Objects.equals(id, that.id)
                && Objects.equals(username, that.username);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, username);
    }
}
