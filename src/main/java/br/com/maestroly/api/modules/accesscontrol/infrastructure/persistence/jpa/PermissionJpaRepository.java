package br.com.maestroly.api.modules.accesscontrol.infrastructure.persistence.jpa;

import br.com.maestroly.api.modules.accesscontrol.infrastructure.persistence.entity.PermissionEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;


public interface PermissionJpaRepository extends JpaRepository<PermissionEntity, String> {
    Optional<PermissionEntity> findBySlug(String slug);
}
