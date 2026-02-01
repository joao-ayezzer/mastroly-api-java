package br.com.maestroly.api.modules.accesscontrol.application.usecase;

import br.com.maestroly.api.modules.accesscontrol.domain.model.Module;
import br.com.maestroly.api.modules.accesscontrol.domain.repository.ModuleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ListModulesUseCase {

    private final ModuleRepository repository;

    public List<Module> execute(boolean includePermissions) {
        return includePermissions ? repository.findAllWithPermissions() : repository.findAll();

    }

}
