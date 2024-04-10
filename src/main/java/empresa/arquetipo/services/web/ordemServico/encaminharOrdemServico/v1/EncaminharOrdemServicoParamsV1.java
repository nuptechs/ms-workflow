package empresa.arquetipo.services.web.ordemServico.encaminharOrdemServico.v1;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EncaminharOrdemServicoParamsV1 {
    private String protocolo;
    private Long executorUid;
    private String observacao;
}
