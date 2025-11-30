package com.mod2.citizen.spring.application.service;

import com.mod2.citizen.domain.exception.InvalidCredentialsException;
import com.mod2.citizen.domain.model.CitizenAccount;
import com.mod2.citizen.domain.repository.CitizenCredentialRepository;
import com.mod2.citizen.spring.api.dto.CitizenAuthRequest;
import com.mod2.citizen.spring.api.dto.CitizenAuthResponse;
import com.mod2.citizen.spring.infrastructure.jwt.CitizenJwtGenerator;
import org.springframework.stereotype.Service;

@Service
public class CitizenLoginService {

    private final CitizenCredentialRepository repository;
    private final CitizenJwtGenerator jwtGenerator;

    public CitizenLoginService(CitizenCredentialRepository repository,
                               CitizenJwtGenerator jwtGenerator) {
        this.repository = repository;
        this.jwtGenerator = jwtGenerator;
    }

    public CitizenAuthResponse login(CitizenAuthRequest request) {

        CitizenAccount account = repository.findByUsername(request.getUsername())
                .orElseThrow(InvalidCredentialsException::new);

        if (!account.getPassword().equals(request.getPassword())) {
            throw new InvalidCredentialsException();
        }

        String token = jwtGenerator.generateToken(account.getUsername());

        return new CitizenAuthResponse(token);
    }
}
