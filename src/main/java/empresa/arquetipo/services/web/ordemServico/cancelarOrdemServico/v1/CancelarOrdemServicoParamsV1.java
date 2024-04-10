package empresa.arquetipo.services.web.ordemServico.cancelarOrdemServico.v1;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CancelarOrdemServicoParamsV1 {
    private String protocolo;
    private Integer motivoCancelamentoId;
}
