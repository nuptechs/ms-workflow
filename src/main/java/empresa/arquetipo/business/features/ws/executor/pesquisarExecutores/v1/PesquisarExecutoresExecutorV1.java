package empresa.arquetipo.business.features.ws.executor.pesquisarExecutores.v1;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.OffsetDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class PesquisarExecutoresExecutorV1 {
    private Long uid;
    private String nome;
    private OffsetDateTime dataInativacao;
    private Integer tipoExecutorId;
    private String tipoExecutorDescricao;
}
