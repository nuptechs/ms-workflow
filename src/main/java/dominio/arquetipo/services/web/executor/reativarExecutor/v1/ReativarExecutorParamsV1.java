package dominio.arquetipo.services.web.executor.reativarExecutor.v1;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ReativarExecutorParamsV1 {
    @NotNull
    @Schema(description = "UID do executor")
    private Long uid;
}
