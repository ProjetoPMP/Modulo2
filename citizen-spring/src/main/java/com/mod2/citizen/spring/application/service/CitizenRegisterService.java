package com.mod2.citizen.spring.application.service;

import com.mod2.citizen.domain.model.CitizenAccount;
import com.mod2.citizen.domain.repository.CitizenCredentialRepository;
import com.mod2.citizen.spring.api.dto.CitizenRegisterRequest;
import com.mod2.citizen.spring.api.dto.CitizenRegisterResponse;
import org.springframework.stereotype.Service;

@Service
public class CitizenRegisterService {

    private final CitizenCredentialRepository repository;

    public CitizenRegisterService(CitizenCredentialRepository repository) {
        this.repository = repository;
    }

    public CitizenRegisterResponse register(CitizenRegisterRequest request) {

        CitizenAccount account = new CitizenAccount(
                request.getUsername(),
                request.getPassword()
        );

        CitizenAccount saved = repository.save(account);

        return new CitizenRegisterResponse(saved.getId(), saved.getUsername());
    }
}
