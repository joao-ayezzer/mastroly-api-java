package br.com.maestroly.api.modules.accesscontrol.infrastructure.persistence.adpter;

import br.com.maestroly.api.modules.accesscontrol.domain.repository.ModuleRepository;
import br.com.maestroly.api.modules.accesscontrol.infrastructure.mapper.ModulePersistenceMapper;
import br.com.maestroly.api.modules.accesscontrol.infrastructure.persistence.jpa.ModuleJpaRepository;
import br.com.maestroly.api.modules.accesscontrol.domain.model.Module;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class ModuleJpaAdapter implements ModuleRepository {

    private final ModuleJpaRepository springDataRepository;
    private final ModulePersistenceMapper mapper;

    @Override
    public List<Module> findAllWithPermissions() {
        return springDataRepository.findAllWithPermissions()
                .stream()
                .map(mapper::toDomain)
                .toList();
    }

    @Override
    public Optional<Module> findBySlug(String slug) {
        return springDataRepository.findBySlug(slug)
                .map(mapper::toDomain);
    }

    @Override
    public List<Module> findAll() {
        return springDataRepository.findAll()
                .stream()
                .map(mapper::toDomainWithoutPermissions)
                .toList();
    }
}
