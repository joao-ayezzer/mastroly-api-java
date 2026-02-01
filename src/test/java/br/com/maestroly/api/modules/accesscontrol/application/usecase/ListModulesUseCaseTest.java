package br.com.maestroly.api.modules.accesscontrol.application.usecase;

import br.com.maestroly.api.modules.accesscontrol.domain.model.Module;
import br.com.maestroly.api.modules.accesscontrol.domain.repository.ModuleRepository;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

class ListModulesUseCaseTest {

    @Test
    void execute_includePermissionsTrue_usesFindAllWithPermissions() {
        var repository = new FakeRepository();
        var useCase = new ListModulesUseCase(repository);

        var moduleA = Module.builder().slug("a").description("A").build();
        var moduleB = Module.builder().slug("b").description("B").build();
        var fromRepo = List.of(moduleA, moduleB);
        repository.findAllWithPermissionsResult = fromRepo;

        var result = useCase.execute(true);

        assertSame(fromRepo, result);
        assertEquals(1, repository.findAllWithPermissionsCalls);
        assertEquals(0, repository.findAllCalls);
    }

    @Test
    void execute_includePermissionsFalse_usesFindAll() {
        var repository = new FakeRepository();
        var useCase = new ListModulesUseCase(repository);

        var moduleA = Module.builder().slug("a").description("A").build();
        var moduleB = Module.builder().slug("b").description("B").build();
        var fromRepo = List.of(moduleA, moduleB);
        repository.findAllResult = fromRepo;

        var result = useCase.execute(false);

        assertSame(fromRepo, result);
        assertEquals(0, repository.findAllWithPermissionsCalls);
        assertEquals(1, repository.findAllCalls);
    }

    private static final class FakeRepository implements ModuleRepository {
        private int findAllWithPermissionsCalls;
        private int findAllCalls;
        private List<Module> findAllWithPermissionsResult = List.of();
        private List<Module> findAllResult = List.of();

        @Override
        public List<Module> findAllWithPermissions() {
            findAllWithPermissionsCalls++;
            return findAllWithPermissionsResult;
        }

        @Override
        public List<Module> findAll() {
            findAllCalls++;
            return findAllResult;
        }

        @Override
        public Optional<Module> findBySlug(String slug) {
            return Optional.empty();
        }
    }
}
