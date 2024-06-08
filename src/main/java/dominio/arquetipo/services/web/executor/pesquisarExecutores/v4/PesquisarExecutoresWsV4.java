package dominio.arquetipo.services.web.executor.pesquisarExecutores.v4;

import cloudsupport.services.web.BaseWs;
import cloudsupport.services.web.Ws;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.inject.Inject;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.web.bind.annotation.GetMapping;

@Ws
public class PesquisarExecutoresWsV4 extends BaseWs {

    @Inject
    private PesquisarExecutoresServiceV4 serviceV4;

    @GetMapping
    @Operation(summary = "Realiza pesquisa paginada de Executores (exemplo PageableQuery)",
            description = "<p>Parâmetros de filtragem (opcionais):</p>" +
                    "<ul>" +
                    "<li>tipoExecutorId: ID do Tipo de Executor</li>" +
                    "<li>nome: Trecho do nome do Executor (será feito like %nome%)</li>" +
                    "</ul>" +
                    "<p>Paginação e ordenação:</p>" +
                    "<ul>" +
                    "<li>de: Início da página (começa em 0, padrão 0)</li>" +
                    "<li>qtd: Tamanho da página (até 100, padrão 5)</li>" +
                    "<li>ordem: Ordenação, no formato +campo|-campo (padrão '+nome')</li>" +
                    "</ul>" +
                    "<p>Valores do campo de ordenação:</p>" +
                    "<ul>" +
                    "<li>uid</li>" +
                    "<li>nome</li>" +
                    "<li>dataInativacao</li>" +
                    "</ul>")
    public PesquisarExecutoresRetornoV4 pesquisar(@ParameterObject PesquisarExecutoresParamsV4 params) {
        return serviceV4.pesquisar(params);
    }
}
