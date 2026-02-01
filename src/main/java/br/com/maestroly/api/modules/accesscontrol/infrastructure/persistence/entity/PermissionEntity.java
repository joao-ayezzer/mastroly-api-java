package br.com.maestroly.api.modules.accesscontrol.infrastructure.persistence.entity;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "permissions")
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class PermissionEntity {

    @Id
    @EqualsAndHashCode.Include
    private String slug;

    @Column(nullable = false)
    private String description;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "module_slug", nullable = false)
    private ModuleEntity module;

}