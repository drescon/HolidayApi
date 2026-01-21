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
public class Role {
    private Integer id;
    private String name;
    private Boolean enabled;
    private LocalDateTime creationDate;
    private LocalDateTime modificationDate;
    private Set<Permission> permissions;
}