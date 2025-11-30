package com.mod2.citizen.spring.api.dto;

public class CitizenAuthRequest {

    private String username;
    private String password;

    public CitizenAuthRequest() {
    }

    public CitizenAuthRequest(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }
}
