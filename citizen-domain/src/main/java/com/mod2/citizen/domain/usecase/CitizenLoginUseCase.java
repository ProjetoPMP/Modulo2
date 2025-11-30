package com.mod2.citizen.domain.usecase;

import com.mod2.citizen.domain.exception.InvalidCredentialsException;
import com.mod2.citizen.domain.model.CitizenAccount;
import com.mod2.citizen.domain.repository.CitizenCredentialRepository;

public class CitizenLoginUseCase {

    private final CitizenCredentialRepository repository;

    public CitizenLoginUseCase(CitizenCredentialRepository repository) {
        this.repository = repository;
    }

    public CitizenAccount execute(String username, String rawPassword) {

        return repository.findByUsername(username)
                .filter(acc -> acc.getPassword().equals(rawPassword))
                .orElseThrow(InvalidCredentialsException::new);
    }
}
