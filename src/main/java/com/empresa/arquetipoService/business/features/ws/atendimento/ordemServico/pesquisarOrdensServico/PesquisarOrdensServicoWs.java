package com.empresa.arquetipoService.business.features.ws.atendimento.ordemServico.pesquisarOrdensServico;

import com.cloudsupport.business.ws.ApiVersion;
import com.cloudsupport.business.ws.BaseWs;
import com.cloudsupport.business.ws.Ws;
import com.empresa.arquetipoService.business.features.ws.atendimento.ordemServico.pesquisarOrdensServico.v1.PesquisarOrdensServicoServiceV1;
import com.empresa.arquetipoService.business.features.ws.atendimento.ordemServico.pesquisarOrdensServico.v1.RetornoV1;
import com.empresa.arquetipoService.business.features.ws.atendimento.ordemServico.pesquisarOrdensServico.v2.PesquisarOrdensServicoServiceV2;
import com.empresa.arquetipoService.business.features.ws.atendimento.ordemServico.pesquisarOrdensServico.v2.RetornoV2;
import com.empresa.arquetipoService.business.features.ws.atendimento.ordemServico.pesquisarOrdensServico.v3.PesquisarOrdensServicoServiceV3;
import com.empresa.arquetipoService.business.features.ws.atendimento.ordemServico.pesquisarOrdensServico.v3.RetornoV3;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import javax.inject.Inject;

@Ws
public class PesquisarOrdensServicoWs extends BaseWs {

    @Inject
    private PesquisarOrdensServicoServiceV1 serviceV1;
    @Inject
    private PesquisarOrdensServicoServiceV2 serviceV2;
    @Inject
    private PesquisarOrdensServicoServiceV3 serviceV3;

    @GetMapping
    @ApiVersion(1)
    @Operation(summary = "Lista todas as Ordens de Serviço.")
    public RetornoV1 pesquisar1() {
        return serviceV1.pesquisar();
    }

    @GetMapping
    @ApiVersion(2)
    @Operation(summary = "Pesquisa paginada de Ordens de Serviço.")
    public RetornoV2 pesquisar2(
            // Apesar de os parâmetros serem agrupados em um DTO, o que reduz a assinatura
            // do método, perdemos a documentação Swagger (ela não reconhece o conteúdo do DTO)
            // bem como os valores default (o Swagger não detecta a inicialização do DTO e a
            // anotação @RequestParam do Spring não é suportada a nível de atributo de classe)
            // @Parameter(description = "Filtro de pesquisa")
            //        ParamsV2 filtro,

            @RequestParam(required = false)
            @Parameter(description = "Filtro UID do Executor")
                    Long executorUid,

            @RequestParam(required = false, defaultValue = "0")
            @Parameter(description = "Início da página (começa em 0)")
                    Integer de,

            @Parameter(description = "Fim da página (o tamanho da página não deve ultrapassar 100)")
            @RequestParam(required = false, defaultValue = "10")
                    Integer ate,

            @RequestParam(required = false, defaultValue = "+dataAbertura")
            @Parameter(description = "Ordenação, no formato +campo|-campo")
                    String ordem) {
        return serviceV2.pesquisar(executorUid, de, ate, ordem);
    }

    @GetMapping
    @ApiVersion(3)
    @Operation(summary = "Pesquisa paginada de Ordens de Serviço (segunda implementação).")
    public RetornoV3 pesquisar3(
            @RequestParam(required = false)
            @Parameter(description = "Filtro UID do Executor")
                    Long executorUid,

            @RequestParam(required = false, defaultValue = "0")
            @Parameter(description = "Início da página (começa em 0)")
                    Integer de,

            @Parameter(description = "Fim da página (o tamanho da página não deve ultrapassar 100)")
            @RequestParam(required = false, defaultValue = "10")
                    Integer ate,

            @RequestParam(required = false, defaultValue = "+dataAbertura")
            @Parameter(description = "Ordenação, no formato +campo|-campo")
                    String ordem) {
        return serviceV3.pesquisar(executorUid, de, ate, ordem);
    }
}
