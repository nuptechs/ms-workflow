package com.empresa.arquetipo.business.features.ws.ordemServico.pesquisarOrdensServico.v3;

import com.cloudsupport.business.ws.BaseWs;
import com.cloudsupport.business.ws.Ws;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.GetMapping;

import javax.inject.Inject;

@Ws
public class PesquisarOrdensServicoWsV3 extends BaseWs {

    @Inject
    private PesquisarOrdensServicoServiceV3 serviceV3;

    @GetMapping
    @Operation(summary = "Realiza pesquisa paginada de OS",
            description = "<p>Parâmetros de filtragem (opcionais):</p>" +
                    "<ul>" +
                    "<li>situacaoId: ID da situação da OS</li>" +
                    "<li>descricao: Trecho da descrição da OS (será feito like %descricao%)</li>" +
                    "</ul>" +
                    "<p>Paginação e ordenação:</p>" +
                    "<ul>" +
                    "<li>de: Início da página (começa em 0, padrão 0)</li>" +
                    "<li>qtd: Tamanho da página (até 100, padrão 5)</li>" +
                    "<li>ordem: Ordenação, no formato +campo|-campo (padrão '+dataAbertura')</li>" +
                    "</ul>" +
                    "<p>Valores do campo de ordenação:</p>" +
                    "<ul>" +
                    "<li>protocolo</li>" +
                    "<li>descricao</li>" +
                    "<li>dataAbertura</li>" +
                    "<li>dataExecucao</li>" +
                    "</ul>")
    public PesquisarOrdensServicoRetornoV3 pesquisar3(PesquisarOrdensServicoParamsV3 params) {
        return serviceV3.pesquisar(params);
    }
}
