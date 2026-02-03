package br.com.maestroly.api.modules.accesscontrol.application.usecase;

import br.com.maestroly.api.modules.accesscontrol.application.command.CreateRoleCommand;
import br.com.maestroly.api.modules.accesscontrol.application.exception.PermissionNotFoundException;
import br.com.maestroly.api.modules.accesscontrol.application.exception.RoleNameAlreadyExistsException;
import br.com.maestroly.api.modules.accesscontrol.domain.model.Permission;
import br.com.maestroly.api.modules.accesscontrol.domain.model.Role;
import br.com.maestroly.api.modules.accesscontrol.domain.repository.PermissionRepository;
import br.com.maestroly.api.modules.accesscontrol.domain.repository.RoleRepository;
import br.com.maestroly.api.modules.accesscontrol.domain.valueobject.RoleScope;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Optional;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CreateRoleUseCaseTest {

    @Test
    void execute_whenRoleExists_throws() {
        var permissionRepository = new FakePermissionRepository();
        var roleRepository = new FakeRoleRepository();
        var useCase = new CreateRoleUseCase(permissionRepository, roleRepository);
        roleRepository.existsByNameResult = true;

        var command = new CreateRoleCommand("Admin", "desc", RoleScope.ADMIN_PANEL, Set.of("p1"));

        assertThrows(RoleNameAlreadyExistsException.class, () -> useCase.execute(command));
        assertEquals(0, permissionRepository.findBySlugCalls);
        assertEquals(0, roleRepository.saveCalls);
    }

    @Test
    void execute_whenPermissionMissing_throws() {
        var permissionRepository = new FakePermissionRepository();
        var roleRepository = new FakeRoleRepository();
        var useCase = new CreateRoleUseCase(permissionRepository, roleRepository);

        var command = new CreateRoleCommand("Admin", "desc", RoleScope.ADMIN_PANEL, Set.of("p1"));

        assertThrows(PermissionNotFoundException.class, () -> useCase.execute(command));
        assertEquals(1, permissionRepository.findBySlugCalls);
        assertEquals(0, roleRepository.saveCalls);
    }

    @Test
    void execute_whenValid_createsAndSavesRole() {
        var permissionRepository = new FakePermissionRepository();
        var roleRepository = new FakeRoleRepository();
        var useCase = new CreateRoleUseCase(permissionRepository, roleRepository);

        var permission = Permission.builder().slug("p1").description("Perm").build();
        permissionRepository.permissionsBySlug.put("p1", permission);

        var command = new CreateRoleCommand("Admin", "desc", RoleScope.ADMIN_PANEL, Set.of("p1"));

        var result = useCase.execute(command);

        assertEquals(1, permissionRepository.findBySlugCalls);
        assertEquals(1, roleRepository.saveCalls);
        assertSame(roleRepository.lastSaved, result);
        assertEquals("Admin", roleRepository.lastSaved.getName());
        assertEquals("desc", roleRepository.lastSaved.getDescription());
        assertEquals(RoleScope.ADMIN_PANEL, roleRepository.lastSaved.getScope());
        assertEquals(Set.of(permission), roleRepository.lastSaved.getPermissions());
    }

    private static final class FakePermissionRepository implements PermissionRepository {
        private final HashMap<String, Permission> permissionsBySlug = new HashMap<>();
        private int findBySlugCalls;

        @Override
        public Optional<Permission> findBySlug(String slug) {
            findBySlugCalls++;
            return Optional.ofNullable(permissionsBySlug.get(slug));
        }
    }

    private static final class FakeRoleRepository implements RoleRepository {
        private boolean existsByNameResult;
        private int saveCalls;
        private Role lastSaved;

        @Override
        public boolean existsByName(String name) {
            return existsByNameResult;
        }

        @Override
        public Role save(Role role) {
            saveCalls++;
            lastSaved = role;
            return role;
        }
    }
}
