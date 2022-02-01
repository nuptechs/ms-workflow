package com.empresa.arquetipoService.business.ws.features.atendimento.executor.inativarExecutor.v1;

import com.cloudsupport.business.ws.BaseRestController;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.inject.Inject;

@RestController
@RequestMapping("/v1/atendimento/inativarExecutor")
@Tag(name = "Atendimento - Executor")
public class InativarExecutorV1RestController extends BaseRestController {

    @Inject
    private InativarExecutorV1Service service;

    @Operation(summary = "Inativa um Executor, para que ele não seja vinculado a Ordens de Serviço.")
    @PostMapping
    public void inativar(@RequestParam Long uid) {
        service.inativar(uid);
    }
}
