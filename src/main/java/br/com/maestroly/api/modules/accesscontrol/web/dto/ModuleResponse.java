package br.com.maestroly.api.modules.accesscontrol.web.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.Set;

public record ModuleResponse(
        String slug,
        String description,
        @JsonInclude(JsonInclude.Include.NON_EMPTY)
        Set<PermissionResponse> permissions
) {
}
