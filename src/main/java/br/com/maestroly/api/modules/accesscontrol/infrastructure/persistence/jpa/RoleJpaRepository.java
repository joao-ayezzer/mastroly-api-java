package br.com.maestroly.api.modules.accesscontrol.infrastructure.persistence.jpa;


import br.com.maestroly.api.modules.accesscontrol.infrastructure.persistence.entity.RoleEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoleJpaRepository extends JpaRepository<RoleEntity, String> {
    boolean existsByName(String name);
    Optional<RoleEntity> findByName(String name);
}
