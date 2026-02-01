package br.com.maestroly.api.modules.accesscontrol.domain.repository;

import br.com.maestroly.api.modules.accesscontrol.domain.model.Role;

import java.util.List;
import java.util.Optional;

public interface RoleRepository {
    void save(Role role);
    List<Role> findAll();
    Optional<Role> findByName(String name);
}
