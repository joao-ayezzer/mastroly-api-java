package br.com.maestroly.api.modules.accesscontrol.domain.model;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Permission {

    @EqualsAndHashCode.Include
    private String slug;

    private String description;

}
