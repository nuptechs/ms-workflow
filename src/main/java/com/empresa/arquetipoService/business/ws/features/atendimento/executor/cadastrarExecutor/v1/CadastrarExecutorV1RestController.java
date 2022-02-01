package com.empresa.arquetipoService.business.ws.features.atendimento.executor.cadastrarExecutor.v1;

import com.cloudsupport.business.ws.BaseRestController;
import com.cloudsupport.business.ws.UidDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import javax.inject.Inject;
import java.util.HashMap;

@RestController
@RequestMapping("/v1/atendimento/cadastrarExecutor")
@Tag(name = "Atendimento - Executor")
public class CadastrarExecutorV1RestController extends BaseRestController {

    @Inject
    private CadastrarExecutorV1Service service;

    @Operation(
            summary = "Cadastra um Executor e retorna seu UID.",
            description = "Não é permitido cadastrar dois Executores com o mesmo nome.")
    @PostMapping
    public UidDTO cadastrar(
            @RequestBody CadastrarExecutorV1InDTO input) {
        return service.cadastrar(input);
    }
}
