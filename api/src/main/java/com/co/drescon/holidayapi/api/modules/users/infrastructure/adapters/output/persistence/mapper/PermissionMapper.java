package com.co.drescon.holidayapi.api.modules.users.infrastructure.adapters.output.persistence.mapper;

import com.co.drescon.holidayapi.api.modules.users.domain.model.Permission;
import com.co.drescon.holidayapi.api.modules.users.infrastructure.adapters.output.persistence.entity.EntityPermission;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PermissionMapper {

    Permission toDomain(EntityPermission entity);

    @InheritInverseConfiguration
    EntityPermission toEntity(Permission domain);
}