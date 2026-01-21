package com.co.drescon.holidayapi.api.modules.auth.domain.model;

import com.co.drescon.holidayapi.api.modules.users.domain.model.Role;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.Set;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AuthUser {
    private String username;
    private String password;
    private String email;
    private Boolean enabled;
    private LocalDateTime creationDate;
    private LocalDateTime modificationDate;
    private Set<Role> roles;
}
