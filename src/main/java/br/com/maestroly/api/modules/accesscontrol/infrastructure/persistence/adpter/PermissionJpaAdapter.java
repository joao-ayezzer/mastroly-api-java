package br.com.maestroly.api.modules.accesscontrol.infrastructure.persistence.adpter;

import br.com.maestroly.api.modules.accesscontrol.domain.model.Permission;
import br.com.maestroly.api.modules.accesscontrol.domain.repository.PermissionRepository;
import br.com.maestroly.api.modules.accesscontrol.infrastructure.mapper.PermissionPersistenceMapper;
import br.com.maestroly.api.modules.accesscontrol.infrastructure.persistence.jpa.PermissionJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class PermissionJpaAdapter implements PermissionRepository {

    private final PermissionJpaRepository jpaRepository;
    private final PermissionPersistenceMapper mapper;

    @Override
    public Optional<Permission> findBySlug(String slug) {
        return jpaRepository.findBySlug(slug).map(mapper::toDomain);
    }
}
