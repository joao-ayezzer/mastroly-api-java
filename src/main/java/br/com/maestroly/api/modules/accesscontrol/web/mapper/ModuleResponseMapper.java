package br.com.maestroly.api.modules.accesscontrol.web.mapper;

import br.com.maestroly.api.modules.accesscontrol.domain.model.Module;
import br.com.maestroly.api.modules.accesscontrol.web.dto.ModuleResponse;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring", uses = PermissionResponseMapper.class)
public interface ModuleResponseMapper {

    List<ModuleResponse> toResponseList(List<Module> modules);
}
