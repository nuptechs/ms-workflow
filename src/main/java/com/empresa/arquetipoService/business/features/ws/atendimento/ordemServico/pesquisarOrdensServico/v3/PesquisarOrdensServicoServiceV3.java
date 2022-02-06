package com.empresa.arquetipoService.business.features.ws.atendimento.ordemServico.pesquisarOrdensServico.v3;

import com.cloudsupport.business.BaseFeatureService;
import com.cloudsupport.business.BusinessException;
import com.cloudsupport.persistence.PageableQuery;
import com.empresa.arquetipoService.persistence.entity.OrdemServico;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PesquisarOrdensServicoServiceV3 extends BaseFeatureService {

    @Transactional
    public RetornoV3 pesquisar(Long executorUid, Integer de, Integer ate, String ordem) {

        // Valida tamanho da página
        if (ate - de > 100)
            throw new BusinessException("O tamanho da página está grande (limite a 100).");

        // Faz a pesquisa paginada
        PageableQuery.Result<RetornoOrdemServicoV3> result;
        result = PageableQuery.<OrdemServico, RetornoOrdemServicoV3>builder()
                .clazz(OrdemServico.class)
                .entityManager(em())
                .first(de)
                .last(ate)
                .order(ordem)
                .fetch(null)
                .predicate((criteria, from) -> { // WHERE clause
                    if (executorUid != null) {
                        criteria.where(cb().equal(from.get("executor").get("uid"), executorUid));
                    }
                })
                .converter(RetornoOrdemServicoV3.fromEntity())
                .build()
                .query();

        return new RetornoV3(result.getTotal(), de, ate, result.getList());
    }
}
