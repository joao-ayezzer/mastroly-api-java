package br.com.maestroly.api.modules.accesscontrol.infrastructure.persistence.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "modules")
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class ModuleEntity {

    @Id
    @EqualsAndHashCode.Include
    private String slug;

    @Column(nullable = false)
    private String description;

    @OneToMany(mappedBy = "module", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private Set<PermissionEntity> permissions;

}