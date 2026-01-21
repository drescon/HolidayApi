package com.co.drescon.holidayapi.api.modules.users.infrastructure.adapters.output.persistence.mapper;

import com.co.drescon.holidayapi.api.modules.users.domain.model.User;
import com.co.drescon.holidayapi.api.modules.users.infrastructure.adapters.output.persistence.entity.EntityUser;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring", uses = {RoleMapper.class})
public interface UserMapper {

    User toDomain(EntityUser entity);

    @InheritInverseConfiguration
    EntityUser toEntity(User domain);
}