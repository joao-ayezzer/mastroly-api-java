package br.com.maestroly.api.modules.accesscontrol.web.dto;

import br.com.maestroly.api.modules.accesscontrol.domain.valueobject.RoleScope;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.Set;

public record RoleCreateRequest(
        @NotBlank(message = "O nome da role é obrigatório")
        String name,
        @NotNull(message = "O Escopo da role é obrigatório")
        RoleScope scope,
        String description,
        @NotEmpty(message = "Necessário ao menos uma permissão")
        Set<String> permissionsSlugs
) {
}
