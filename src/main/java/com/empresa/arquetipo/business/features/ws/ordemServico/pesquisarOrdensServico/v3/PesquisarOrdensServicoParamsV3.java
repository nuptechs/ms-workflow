package com.empresa.arquetipo.business.features.ws.ordemServico.pesquisarOrdensServico.v3;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PesquisarOrdensServicoParamsV3 {
    // Filtros
    private Integer situacaoId;
    private String descricao;

    // Paginacao
    private Integer de = 0;
    private Integer qtd = 5;

    // Ordenacao
    private String ordem = "+dataAbertura";
}
