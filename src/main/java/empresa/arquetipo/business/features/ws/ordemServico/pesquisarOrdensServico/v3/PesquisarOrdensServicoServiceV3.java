package empresa.arquetipo.business.features.ws.ordemServico.pesquisarOrdensServico.v3;

import cloudsupport.business.BaseService;
import cloudsupport.business.BusinessException;
import cloudsupport.persistence.PageableQuery;
import empresa.arquetipo.persistence.entity.OrdemServico;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import javax.persistence.criteria.Predicate;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

/**
 * Versão 3 - Exemplo de consulta paginada utilizando PageableQuery do Cloudsupport.
 */
@Service
public class PesquisarOrdensServicoServiceV3 extends BaseService {

    public PesquisarOrdensServicoRetornoV3 pesquisar(PesquisarOrdensServicoParamsV3 params) {
        validar(params); // Valida os parâmetros

        // Faz a pesquisa paginada
        PageableQuery.Result<PesquisarOrdensServicoOSV3> result;
        result = PageableQuery.<OrdemServico, PesquisarOrdensServicoOSV3>builder()
                .clazz(OrdemServico.class)
                .entityManager(em())
                .first(params.getDe())
                .limit(params.getQtd())
                .order(params.getOrdem())
                .fetch("executor")
                .predicate((criteria, from) -> { // WHERE clause
                    List<Predicate> predicates = new ArrayList<>();
                    // Filtro de tipo executor
                    if (params.getSituacaoId() != null) {
                        predicates.add(cb().equal(
                                from.get("situacaoOrdemServico"), //.get("uid"),
                                params.getSituacaoId()));
                    }
                    // Filtro de nome
                    if (StringUtils.isNotEmpty(params.getDescricao())) {
                        predicates.add(cb().like(
                                cb().lower(from.get("descricao")),
                                "%"+params.getDescricao().toLowerCase()+"%"));
                    }
                    if (!predicates.isEmpty()) {
                        criteria.where(predicates.toArray(new Predicate[]{}));
                    }
                })
                .converter(toDTO())
                .build()
                .query();

        return new PesquisarOrdensServicoRetornoV3(
                result.getTotal(),
                params.getDe(),
                params.getQtd(),
                result.getList());
    }

    private void validar(PesquisarOrdensServicoParamsV3 params) {
        if (params.getQtd() == null || params.getQtd() > 100 || params.getQtd() <= 0)
            throw new BusinessException("Tamanho inválido da página (informe entre 0 e 100).");

        if (params.getDe() == null || params.getDe() < 0)
            throw new BusinessException("Início inválido da página (informe >= 0).");

        if (StringUtils.isEmpty(params.getOrdem()))
            throw new BusinessException("Informe a ordenação.");
    }

    private Function<OrdemServico, PesquisarOrdensServicoOSV3> toDTO() {
        return os -> {
            PesquisarOrdensServicoOSV3 dto = new PesquisarOrdensServicoOSV3();
            dto.setDescricao(os.getDescricao());
            dto.setProtocolo(os.getProtocolo());
            dto.setDataAbertura(os.getDataAbertura());
            dto.setDataAteste(os.getDataAteste());
            dto.setDataCancelamento(os.getDataCancelamento());
            dto.setDataEncaminhamento(os.getDataEncaminhamento());
            dto.setDataExecucao(os.getDataExecucao());
            dto.setDataGlosa(os.getDataGlosa());
            dto.setObservacaoEncaminhamento(os.getObservacaoEncaminhamento());
            dto.setObservacaoAteste(os.getObservacaoAteste());
            dto.setObservacaoGlosa(os.getObservacaoGlosa());

            if (os.getMotivoCancelamento() != null) {
                dto.setMotivoCancelamentoId(os.getMotivoCancelamento().getId());
                dto.setMotivoCancelamentoDescricao(os.getMotivoCancelamento().getDescricao());
            }
            if (os.getSituacaoOrdemServico() != null) {
                dto.setSituacaoId(os.getSituacaoOrdemServico().getId());
                dto.setSituacaoDescricao(os.getSituacaoOrdemServico().getDescricao());
            }
            if (os.getExecutor() != null) {
                dto.setExecutorUid(os.getExecutor().getUid());
                dto.setExecutorNome(os.getExecutor().getNome());
            }
            return dto;
        };
    }
}
