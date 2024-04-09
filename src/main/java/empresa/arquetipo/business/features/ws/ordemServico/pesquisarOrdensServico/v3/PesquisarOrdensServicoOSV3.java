package empresa.arquetipo.business.features.ws.ordemServico.pesquisarOrdensServico.v3;

import lombok.Getter;
import lombok.Setter;

import java.time.OffsetDateTime;

@Getter
@Setter
public class PesquisarOrdensServicoOSV3 {
    private String                  protocolo;
    private String                  descricao;

    private OffsetDateTime          dataAbertura;
    private OffsetDateTime          dataEncaminhamento; // data de encaminhamento para o executor atual
    private OffsetDateTime          dataExecucao;
    private OffsetDateTime          dataCancelamento;
    private OffsetDateTime          dataAteste;
    private OffsetDateTime          dataGlosa;

    private String                  observacaoEncaminhamento;
    private String                  observacaoGlosa;
    private String                  observacaoAteste;

    private Long                    executorUid;
    private String                  executorNome;

    private Integer                 motivoCancelamentoId;
    private String                  motivoCancelamentoDescricao;

    private Integer                 situacaoId;
    private String                  situacaoDescricao;
}
