package com.mod2.citizen.domain.usecase;

import com.mod2.citizen.domain.model.CitizenAccount;
import com.mod2.citizen.domain.repository.CitizenCredentialRepository;

public class CitizenRegisterUseCase {

    private final CitizenCredentialRepository repository;

    public CitizenRegisterUseCase(CitizenCredentialRepository repository) {
        this.repository = repository;
    }

    public CitizenAccount execute(String username, String rawPassword) {

        if (repository.existsByUsername(username)) {
            throw new IllegalArgumentException("Usuário já existe: " + username);
        }

        CitizenAccount account = new CitizenAccount(username, rawPassword);

        return repository.save(account);
    }
}
