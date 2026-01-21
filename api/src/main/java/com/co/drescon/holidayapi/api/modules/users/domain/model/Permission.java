package com.co.drescon.holidayapi.api.modules.users.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Permission {
    private Integer id;
    private String name;
    private String description;
    private Boolean enabled;
    private LocalDateTime creationDate;
    private LocalDateTime modificationDate;
}