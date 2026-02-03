package br.com.maestroly.api.modules.accesscontrol.application.usecase;

import br.com.maestroly.api.modules.accesscontrol.application.command.CreateRoleCommand;
import br.com.maestroly.api.modules.accesscontrol.application.exception.PermissionNotFoundException;
import br.com.maestroly.api.modules.accesscontrol.application.exception.RoleNameAlreadyExistsException;
import br.com.maestroly.api.modules.accesscontrol.domain.model.Permission;
import br.com.maestroly.api.modules.accesscontrol.domain.model.Role;
import br.com.maestroly.api.modules.accesscontrol.domain.repository.PermissionRepository;
import br.com.maestroly.api.modules.accesscontrol.domain.repository.RoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CreateRoleUseCase {
    private final PermissionRepository permissionRepository;
    private final RoleRepository roleRepository;

    public Role execute(CreateRoleCommand command) {
        var normalizedName = command.name().trim();

        if (roleRepository.existsByName(normalizedName)) {
            throw new RoleNameAlreadyExistsException(normalizedName);
        }

        Set<Permission> permissions = command.permissionSlugs()
                .stream()
                .map( slug -> permissionRepository.findBySlug(slug)
                        .orElseThrow(() -> new PermissionNotFoundException(slug))
                ).collect(Collectors.toSet());

        var role = Role.builder()
                .name(command.name())
                .scope(command.scope())
                .description(command.description())
                .permissions(permissions)
                .build();

        return roleRepository.save(role);

    }
}
