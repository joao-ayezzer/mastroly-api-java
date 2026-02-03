package br.com.maestroly.api.modules.accesscontrol.web.controller;

import br.com.maestroly.api.modules.accesscontrol.application.usecase.CreateRoleUseCase;
import br.com.maestroly.api.modules.accesscontrol.web.dto.RoleCreateRequest;
import br.com.maestroly.api.modules.accesscontrol.web.mapper.RoleRequestMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/roles")
@RequiredArgsConstructor
public class RoleController {

    private final CreateRoleUseCase createRoleUseCase;
    private final RoleRequestMapper requestMapper;

    @PostMapping
    public ResponseEntity<Void> create(@Valid @RequestBody RoleCreateRequest request) {
        var command = requestMapper.toCreateCommand(request);
        var created = createRoleUseCase.execute(command);

        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{name}")
                .buildAndExpand(created.getName())
                .toUri();

        return ResponseEntity.created(location).build();
    }
}
