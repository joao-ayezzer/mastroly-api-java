package br.com.maestroly.api.modules.accesscontrol.infrastructure.persistence.jpa;

import br.com.maestroly.api.modules.accesscontrol.infrastructure.persistence.entity.ModuleEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface ModuleJpaRepository extends JpaRepository<ModuleEntity, String> {

    @Query("SELECT DISTINCT m FROM ModuleEntity m LEFT JOIN FETCH m.permissions")
    List<ModuleEntity> findAllWithPermissions();

    Optional<ModuleEntity> findBySlug(String slug);
}
