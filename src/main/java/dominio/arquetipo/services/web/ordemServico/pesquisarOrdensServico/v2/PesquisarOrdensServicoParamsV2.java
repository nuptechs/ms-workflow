package dominio.arquetipo.services.web.ordemServico.pesquisarOrdensServico.v2;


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
public class PesquisarOrdensServicoParamsV2 {

    // Filtros

    @Parameter(description = "Pesquisa pela situação")
    private Integer situacaoId;

    @Parameter(description = "Pesquisa pela descrição da OS (qualquer trecho)")
    private String descricao;

    // Paginacao

    @Parameter(description = "Índice do primeiro item da página, começando em 0")
    @PositiveOrZero(message = "Parâmetro 'de' deve ser positivo")
    private Integer de = 0;

    @Parameter(description = "Tamanho da página, de 1 a 100 (padrão 5)")
    @Range(min = 1, max = 100, message = "Parâmetro 'qtd' deve estar entre 1 e 100")
    private Integer qtd = 5;

    // Ordenacao

    @Parameter(description = "" +
            "Ordem, no formato '+campo|-campo' (padrão '+dataAbertura'), " +
            "possíveis valores: 'protocolo', 'descricao', 'dataAbertura', 'dataExecucao'")
    @NotEmpty(message = "Informe a ordenação")
    private String ordem = "+nome";
}
