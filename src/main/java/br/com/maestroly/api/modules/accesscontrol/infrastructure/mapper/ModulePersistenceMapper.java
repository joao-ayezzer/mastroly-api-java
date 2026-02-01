package br.com.maestroly.api.modules.accesscontrol.infrastructure.mapper;

import br.com.maestroly.api.modules.accesscontrol.infrastructure.persistence.entity.ModuleEntity;
import br.com.maestroly.api.modules.accesscontrol.infrastructure.persistence.entity.PermissionEntity;
import br.com.maestroly.api.modules.accesscontrol.domain.model.Module;

import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

import java.util.Set;

@Mapper(componentModel = "spring", uses = PermissionMapper.class)
public interface ModulePersistenceMapper {

    ModuleEntity toEntity(Module domain);
    Module toDomain(ModuleEntity entity);


    @AfterMapping
    default void linkChildren(@MappingTarget ModuleEntity moduleEntity) {
        Set<PermissionEntity> perms = moduleEntity.getPermissions();
        if (perms == null) return;

        for (PermissionEntity p : perms) {
            p.setModule(moduleEntity);
        }
    }
}
