package br.com.maestroly.api.modules.accesscontrol.domain.repository;

import br.com.maestroly.api.modules.accesscontrol.domain.model.Permission;

import java.util.Optional;

public interface PermissionRepository {
    Optional<Permission> findBySlug(String slug);
}
