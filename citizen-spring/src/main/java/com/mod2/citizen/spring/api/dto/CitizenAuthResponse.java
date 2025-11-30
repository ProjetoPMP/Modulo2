package com.mod2.citizen.spring.api.dto;

public class CitizenAuthResponse {

    private String token;

    public CitizenAuthResponse() {
    }

    public CitizenAuthResponse(String token) {
        this.token = token;
    }

    public String getToken() {
        return token;
    }
}
