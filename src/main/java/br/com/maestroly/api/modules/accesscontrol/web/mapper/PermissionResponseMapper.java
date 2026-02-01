package br.com.maestroly.api.modules.accesscontrol.web.mapper;

import br.com.maestroly.api.modules.accesscontrol.domain.model.Permission;
import br.com.maestroly.api.modules.accesscontrol.web.dto.PermissionResponse;
import org.mapstruct.Mapper;

import java.util.Set;

@Mapper(componentModel = "spring")
public interface PermissionResponseMapper {
    PermissionResponse toResponse(Permission permission);

    Set<PermissionResponse> toResponseSet(Set<Permission> permissions);
}
