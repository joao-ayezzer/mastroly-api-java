package br.com.maestroly.api.modules.accesscontrol.application.command;

import br.com.maestroly.api.modules.accesscontrol.domain.valueobject.RoleScope;

import java.util.Set;

public record CreateRoleCommand(
        String name,
        String description,
        RoleScope scope,
        Set<String> permissionSlugs
) {
}
