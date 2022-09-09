package com.empresa.arquetipo.business.features.ws.ordemServico.pesquisarOrdensServico.v2;

import lombok.Getter;
import lombok.Setter;

import java.time.OffsetDateTime;

@Getter
@Setter
public class PesquisarOrdensServicoOSV2 {
    private String                  protocolo;
    private String                  descricao;
    private OffsetDateTime          dataAbertura;
    private OffsetDateTime          dataEncaminhamento;
    private OffsetDateTime          dataExecucao;
    private OffsetDateTime          dataCancelamento;
    private OffsetDateTime          dataAteste;
    private OffsetDateTime          dataGlosa;
    private String                  observacaoCancelamento;
    private String                  observacaoEncaminhamento;
    private String                  observacaoGlosa;
}
