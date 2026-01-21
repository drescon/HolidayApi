package com.co.drescon.holidayapi.api.modules.auth.application.ports.output;

import com.co.drescon.holidayapi.api.modules.auth.domain.model.AuthUser;

import java.util.Optional;

public interface AuthUserPort {
    Optional<AuthUser> findByUsername(String username);
    AuthUser save(AuthUser authUser);
}
