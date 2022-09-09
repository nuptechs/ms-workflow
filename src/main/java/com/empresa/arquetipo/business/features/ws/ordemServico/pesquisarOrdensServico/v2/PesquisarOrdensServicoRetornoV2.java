package com.empresa.arquetipo.business.features.ws.ordemServico.pesquisarOrdensServico.v2;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PesquisarOrdensServicoRetornoV2 {
    private List<PesquisarOrdensServicoOSV2> lista;
}
