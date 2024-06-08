package dominio.arquetipo.services.web.executor.cadastrarExecutor.v1;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CadastrarExecutorParamsV1 {
    @Schema(description = "Nome do executor (obrigatório)")
    private String nome;
    @Schema(description = "ID do tipo do executor (obrigatório)")
    private Integer tipoExecutorId;
}
