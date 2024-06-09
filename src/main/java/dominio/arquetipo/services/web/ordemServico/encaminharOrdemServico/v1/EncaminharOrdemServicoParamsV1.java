package dominio.arquetipo.services.web.ordemServico.encaminharOrdemServico.v1;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EncaminharOrdemServicoParamsV1 {

    @NotEmpty(message = "Informe o protocolo")
    private String protocolo;

    @NotNull(message = "Informe o executor")
    private Long executorUid;

    private String observacao;
}
