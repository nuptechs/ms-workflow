package dominio.arquetipo.services.web.ordemServico.executarOrdemServico.v1;

import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ExecutarOrdemServicoParamsV1 {
    @NotEmpty
    private String protocolo;
}
