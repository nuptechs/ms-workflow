package dominio.arquetipo.services.web.ordemServico.pesquisarOrdensServico.v2;


import io.swagger.v3.oas.annotations.Parameter;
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
    @Parameter(description = "Pesquisa pelo descrição (qualquer trecho)")
    private String descricao;

    // Paginacao
    @Parameter(description = "Índice do primeiro item da página, começando em 0")
    @PositiveOrZero
    private Integer de = 0;

    @Parameter(description = "Tamanho da página, de 1 a 100 (padrão 5)")
    @Range(min = 1, max = 100)
    private Integer qtd = 5;

    // Ordenacao
    @Parameter(description = "" +
            "Ordem, no formato '+campo|-campo' (padrão '+dataAbertura'), " +
            "possíveis valores: 'protocolo', 'descricao', 'dataAbertura', 'dataExecucao'")
    private String ordem = "+nome";
}
