package dominio.arquetipo.services.web.ordemServico.encaminharOrdemServico.v1;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EncaminharOrdemServicoParamsV1 {
    @NotEmpty
    private String protocolo;
    @NotNull
    private Long executorUid;
    private String observacao;
}
