package dominio.arquetipo.services.web.executor.cadastrarExecutor.v1;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CadastrarExecutorParamsV1 {

    @NotEmpty(message = "Informe o nome do executor")
    private String nome;

    @NotNull(message = "Informe o tipo do executor")
    private Integer tipoExecutorId;
}
