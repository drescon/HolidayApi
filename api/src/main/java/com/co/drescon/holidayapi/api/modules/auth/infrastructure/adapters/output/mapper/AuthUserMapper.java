package com.co.drescon.holidayapi.api.modules.auth.infrastructure.adapters.output.mapper;


import com.co.drescon.holidayapi.api.modules.auth.domain.model.AuthUser;
import com.co.drescon.holidayapi.api.modules.users.infrastructure.adapters.output.persistence.entity.EntityUser;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;


@Mapper (componentModel = "spring")
public interface AuthUserMapper {
    AuthUser toDomain(EntityUser user);

    @InheritInverseConfiguration
    EntityUser toEntity(AuthUser domain);
}
