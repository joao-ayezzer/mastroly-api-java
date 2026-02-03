package br.com.maestroly.api.modules.accesscontrol.domain.repository;

import br.com.maestroly.api.modules.accesscontrol.domain.model.Role;


public interface RoleRepository {
    boolean existsByName(String name);
    Role save(Role role);
}
