package br.com.maestroly.api.modules.accesscontrol.web.mapper;

import br.com.maestroly.api.modules.accesscontrol.application.command.CreateRoleCommand;
import br.com.maestroly.api.modules.accesscontrol.web.dto.RoleCreateRequest;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface RoleRequestMapper {
    @Mapping(source = "permissionsSlugs", target = "permissionSlugs")
    CreateRoleCommand toCreateCommand(RoleCreateRequest createRequest);
}
