package com.mod2.citizen.spring.api.dto;

public class CitizenRegisterResponse {

    private Long id;
    private String username;

    public CitizenRegisterResponse() {
    }

    public CitizenRegisterResponse(Long id, String username) {
        this.id = id;
        this.username = username;
    }

    public Long getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }
}
