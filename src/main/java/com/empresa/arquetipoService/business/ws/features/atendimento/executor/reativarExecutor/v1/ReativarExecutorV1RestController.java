package com.empresa.arquetipoService.business.ws.features.atendimento.executor.reativarExecutor.v1;

import com.cloudsupport.business.ws.BaseRestController;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.inject.Inject;

@RestController
@RequestMapping("/v1/atendimento/reativarExecutor")
@Tag(name = "Atendimento - Executor")
public class ReativarExecutorV1RestController extends BaseRestController {

    @Inject
    private ReativarExecutorV1Service service;

    @Operation(summary = "Reativa um Executor, o que permite que ele possa ser vinculado a Ordens de Serviço.")
    @PostMapping
    public void reativar(@RequestParam Long uid) {
        service.reativar(uid);
    }
}
