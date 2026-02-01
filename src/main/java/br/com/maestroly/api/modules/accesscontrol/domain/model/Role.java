package br.com.maestroly.api.modules.accesscontrol.domain.model;

import lombok.*;

import java.util.Set;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Role {

    private String name;
    private String description;

    private Set<Permission> permissions;
}
