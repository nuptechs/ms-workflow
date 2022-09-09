package com.empresa.arquetipo.business.features.ws.ordemServico.pesquisarOrdensServico.v1;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PesquisarOrdensServicoRetornoV1 {
    private List<PesquisarOrdensServicoOSV1> lista;
}
