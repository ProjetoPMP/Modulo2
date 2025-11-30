package com.mod2.citizen.domain.repository;

import com.mod2.citizen.domain.model.CitizenAccount;

import java.util.Optional;

public interface CitizenCredentialRepository {

    Optional<CitizenAccount> findByUsername(String username);

    CitizenAccount save(CitizenAccount account);

    boolean existsByUsername(String username);
}
