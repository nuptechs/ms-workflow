package com.empresa.arquetipoService.business.ws.features.atendimento.executor.pesquisarExecutores.v1;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
public class PesquisarExecutoresV1OutDTO {
    private List<PesquisarExecutoresV1OutExecutorDTO> lista;
}
