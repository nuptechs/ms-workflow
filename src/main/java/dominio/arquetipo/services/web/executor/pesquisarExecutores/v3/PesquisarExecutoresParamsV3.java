package dominio.arquetipo.services.web.executor.pesquisarExecutores.v3;


import io.swagger.v3.oas.annotations.Parameter;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.validator.constraints.Range;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PesquisarExecutoresParamsV3 {

    // Filtros

    @Parameter(description = "Pesquisa pelo tipo do executor")
    private Integer tipoExecutorId;

    @Parameter(description = "Pesquisa pelo nome (qualquer trecho)")
    private String nome;

    // Paginacao

    @Parameter(description = "Índice do primeiro item da página, começando em 0")
    @PositiveOrZero(message = "Parâmetro 'de' deve ser positivo")
    private Integer de = 0;

    @Parameter(description = "Tamanho da página, de 1 a 100 (padrão 5)")
    @Range(min = 1, max = 100, message = "Parâmetro 'qtd' deve estar entre 1 e 100")
    private Integer qtd = 5;

    // Ordenacao

    @Parameter(description = "Ordem, no formato '+campo|-campo' (padrão '+nome'), possíveis valores: 'uid', 'nome', 'dataInativacao'")
    @NotEmpty(message = "Informe a ordenação")
    private String ordem = "+nome";
}
