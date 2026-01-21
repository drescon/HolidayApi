package com.co.drescon.holidayapi.api.modules.users.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Set;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class User {
    private Integer id;
    private String username;
    private String password;
    private String email;
    private Boolean enabled;
    private LocalDateTime creationDate;
    private LocalDateTime modificationDate;
    private Set<Role> roles;
}