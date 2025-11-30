package com.mod2.citizen.spring.infrastructure.persistence.repository;

import com.mod2.citizen.spring.infrastructure.persistence.entity.CitizenAccountEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CitizenJpaRepository extends JpaRepository<CitizenAccountEntity, Long> {
    Optional<CitizenAccountEntity> findByUsername(String username);
}
