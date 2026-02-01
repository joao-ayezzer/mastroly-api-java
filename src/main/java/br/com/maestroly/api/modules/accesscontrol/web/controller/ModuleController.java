package br.com.maestroly.api.modules.accesscontrol.web.controller;

import br.com.maestroly.api.modules.accesscontrol.web.dto.ModuleResponse;
import br.com.maestroly.api.modules.accesscontrol.application.usecase.ListModulesUseCase;
import br.com.maestroly.api.modules.accesscontrol.web.mapper.ModuleResponseMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/modules")
@RequiredArgsConstructor
public class ModuleController {

    private final ListModulesUseCase listModulesUseCase;
    private final ModuleResponseMapper mapper;

    @GetMapping
    public ResponseEntity<List<ModuleResponse>> list(
            @RequestParam(name = "include", required = false) String include
    ) {
        boolean includePermissions = "permissions".equalsIgnoreCase(include);
        var modules = listModulesUseCase.execute(includePermissions);

        return ResponseEntity.ok(mapper.toResponseList(modules));
    }
}
