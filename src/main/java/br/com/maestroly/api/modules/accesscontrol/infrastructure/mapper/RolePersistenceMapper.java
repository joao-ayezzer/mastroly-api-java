package br.com.maestroly.api.modules.accesscontrol.infrastructure.mapper;

import br.com.maestroly.api.modules.accesscontrol.domain.model.Role;
import br.com.maestroly.api.modules.accesscontrol.infrastructure.persistence.entity.RoleEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring", uses = PermissionPersistenceMapper.class)
public interface RolePersistenceMapper {

    Role toDomain(RoleEntity entity);
    RoleEntity toEntity(Role domain);
}
