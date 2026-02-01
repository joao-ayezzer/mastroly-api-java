package br.com.maestroly.api.modules.accesscontrol.domain.repository;
import br.com.maestroly.api.modules.accesscontrol.domain.model.Module;

import java.util.List;
import java.util.Optional;

public interface ModuleRepository {

    List<Module> findAllWithPermissions();
    List<Module> findAll();
    Optional<Module> findBySlug(String slug);
}
