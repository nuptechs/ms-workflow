package dominio.arquetipo.services.web.ordemServico.cancelarOrdemServico.v1;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CancelarOrdemServicoParamsV1 {
    @NotEmpty
    private String protocolo;
    @NotNull
    private Integer motivoCancelamentoId;
}
