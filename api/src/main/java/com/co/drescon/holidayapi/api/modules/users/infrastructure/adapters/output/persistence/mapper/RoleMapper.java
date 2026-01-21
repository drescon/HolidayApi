package com.co.drescon.holidayapi.api.modules.users.infrastructure.adapters.output.persistence.mapper;

import com.co.drescon.holidayapi.api.modules.users.domain.model.Role;
import com.co.drescon.holidayapi.api.modules.users.infrastructure.adapters.output.persistence.entity.EntityRole;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring", uses = {PermissionMapper.class})
public interface RoleMapper {

    Role toDomain(EntityRole entity);
    @InheritInverseConfiguration
    EntityRole toEntity(Role domain);
}