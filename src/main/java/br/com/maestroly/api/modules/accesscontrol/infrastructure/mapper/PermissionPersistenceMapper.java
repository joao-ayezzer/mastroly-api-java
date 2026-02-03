package br.com.maestroly.api.modules.accesscontrol.infrastructure.mapper;

import br.com.maestroly.api.modules.accesscontrol.domain.model.Permission;
import br.com.maestroly.api.modules.accesscontrol.infrastructure.persistence.entity.PermissionEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PermissionPersistenceMapper {

    PermissionEntity toEntity(Permission domain);
    Permission toDomain(PermissionEntity entity);

}
