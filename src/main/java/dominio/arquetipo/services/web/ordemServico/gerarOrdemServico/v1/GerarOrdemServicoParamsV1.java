package dominio.arquetipo.services.web.ordemServico.gerarOrdemServico.v1;

import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class GerarOrdemServicoParamsV1 {

    @NotEmpty(message = "Informe a descrição do pedido")
    private String descricao;

    // Opcional
    private String email;
}
