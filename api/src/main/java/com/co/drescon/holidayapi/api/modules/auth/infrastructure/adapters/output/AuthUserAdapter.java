package com.co.drescon.holidayapi.api.modules.auth.infrastructure.adapters.output;

import com.co.drescon.holidayapi.api.modules.auth.application.ports.output.AuthUserPort;
import com.co.drescon.holidayapi.api.modules.auth.domain.model.AuthUser;
import com.co.drescon.holidayapi.api.modules.auth.infrastructure.adapters.output.mapper.AuthUserMapper;
import com.co.drescon.holidayapi.api.modules.users.infrastructure.adapters.output.persistence.entity.EntityUser;
import com.co.drescon.holidayapi.api.modules.users.infrastructure.adapters.output.persistence.repository.UserRepository;

import java.util.Optional;

public class AuthUserAdapter implements AuthUserPort {
    private UserRepository userRepository;
    private AuthUserMapper authUserMapper;

    @Override
    public Optional<AuthUser> findByUsername(String username) {
        Optional<EntityUser> entityUser = userRepository.findByUsernameAndEnabledIsTrue(username);
        return entityUser.map(user -> authUserMapper.toDomain(user));
    }

    @Override
    public AuthUser save(AuthUser authUser) {
        return authUserMapper.toDomain(userRepository.save(authUserMapper.toEntity(authUser)));
    }
}
