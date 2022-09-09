package com.empresa.arquetipo.business.features.ws.ordemServico.pesquisarOrdensServico.v3;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PesquisarOrdensServicoRetornoV3 {
    private Long total;
    private Integer de;
    private Integer qtd;
    private List<PesquisarOrdensServicoOSV3> lista;
}
