package dominio.arquetipo.services.web.ordemServico.glosarOrdemServico.v1;

import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class GlosarOrdemServicoParamsV1 {

    @NotEmpty(message = "Informe o protocolo")
    private String protocolo;

    // Opcional
    private String observacao;
}
