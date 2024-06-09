package dominio.arquetipo.services.web.ordemServico.cancelarOrdemServico.v1;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CancelarOrdemServicoParamsV1 {

    @NotEmpty(message = "Informe o protocolo")
    private String protocolo;

    @NotNull(message = "Informe o motivo do cancelamento")
    private Integer motivoCancelamentoId;
}
