package com.mod2.citizen.spring.infrastructure.mapper;

import com.mod2.citizen.domain.model.CitizenAccount;
import com.mod2.citizen.spring.infrastructure.persistence.entity.CitizenAccountEntity;
import org.springframework.stereotype.Component;

@Component
public class CitizenMapper {

    public CitizenAccount toDomain(CitizenAccountEntity e) {
        return new CitizenAccount(
                e.getId(),
                e.getUsername(),
                e.getPassword(),
                e.isActive()
        );
    }

    public CitizenAccountEntity toEntity(CitizenAccount domain) {
        CitizenAccountEntity e = new CitizenAccountEntity();
        e.setUsername(domain.getUsername());
        e.setPassword(domain.getPassword());
        e.setActive(domain.isActive());
        return e;
    }
}
