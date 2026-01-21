package com.co.drescon.holidayapi.api.modules.users.infrastructure.adapters.output.persistence.repository;

import com.co.drescon.holidayapi.api.modules.users.infrastructure.adapters.output.persistence.entity.EntityUser;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;
import java.util.Set;

public interface UserRepository extends CrudRepository<EntityUser, Integer> {
    Optional<EntityUser> findByUsernameAndEnabledIsTrue(String username);
}
