package br.com.maestroly.api.modules.accesscontrol.infrastructure.persistence.adpter;

import br.com.maestroly.api.modules.accesscontrol.domain.model.Role;
import br.com.maestroly.api.modules.accesscontrol.domain.repository.RoleRepository;
import br.com.maestroly.api.modules.accesscontrol.infrastructure.mapper.RolePersistenceMapper;
import br.com.maestroly.api.modules.accesscontrol.infrastructure.persistence.jpa.RoleJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;


@Repository
@RequiredArgsConstructor
public class RoleJpaAdapter implements RoleRepository {
    private final RoleJpaRepository jpaRepository;
    private final RolePersistenceMapper mapper;


    @Override
    public boolean existsByName(String name) {
        return jpaRepository.existsByName(name);
    }

    @Override
    public Role save(Role role) {
        var entity = mapper.toEntity(role);
        return mapper.toDomain(jpaRepository.save(entity));
    }
}
