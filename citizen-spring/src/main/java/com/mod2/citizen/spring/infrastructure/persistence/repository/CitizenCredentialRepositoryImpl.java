package com.mod2.citizen.spring.infrastructure.persistence.repository;

import com.mod2.citizen.domain.model.CitizenAccount;
import com.mod2.citizen.domain.repository.CitizenCredentialRepository;
import com.mod2.citizen.spring.infrastructure.mapper.CitizenMapper;
import com.mod2.citizen.spring.infrastructure.persistence.entity.CitizenAccountEntity;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class CitizenCredentialRepositoryImpl implements CitizenCredentialRepository {

    private final CitizenJpaRepository jpa;
    private final CitizenMapper mapper;

    public CitizenCredentialRepositoryImpl(CitizenJpaRepository jpa,
                                           CitizenMapper mapper) {
        this.jpa = jpa;
        this.mapper = mapper;
    }

    @Override
    public Optional<CitizenAccount> findByUsername(String username) {
        return jpa.findByUsername(username).map(mapper::toDomain);
    }

    @Override
    public CitizenAccount save(CitizenAccount account) {
        CitizenAccountEntity entity = mapper.toEntity(account);
        CitizenAccountEntity saved = jpa.save(entity);
        return mapper.toDomain(saved);
    }

    @Override
    public boolean existsByUsername(String username) {
        return jpa.findByUsername(username).isPresent();
    }
}
