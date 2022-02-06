package com.empresa.arquetipoService.business.features.ws.atendimento.ordemServico.pesquisarOrdensServico.v2;

import com.cloudsupport.business.BaseFeatureService;
import com.cloudsupport.business.BusinessException;
import com.cloudsupport.business.ws.Order;
import com.empresa.arquetipoService.persistence.entity.OrdemServico;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * Vanilla pageable querying
 */
@Service
public class PesquisarOrdensServicoServiceV2 extends BaseFeatureService {

    @Transactional
    public RetornoV2 pesquisar(Long executorUid, Integer de, Integer ate, String ordem) {

        // Valida tamanho da página
        if (ate - de > 100)
            throw new BusinessException("O tamanho da página está grande (limite a 100).");

        // Passo 1/3 - Pesquisa o total
        long total = pesquisarTotal(executorUid);

        // Passo 2/3 - Pesquisa filtrando a página, SEM fetch, com projeção dos IDs
        List<Long> ids = pesquisarPagina(executorUid, de, ate, ordem);

        // Passo 3/3 - Pesquisa os IDs, COM fetch
        List<RetornoOrdemServicoV2> lista = pesquisarPagina(ids, ordem, null);

        return new RetornoV2(total, de, ate, lista);
    }

    private long pesquisarTotal(Long executorUid) {
        CriteriaBuilder cb = cb();
        CriteriaQuery<Long> criteria = cb.createQuery(Long.class);    // Resulting class
        Root<OrdemServico> from = criteria.from(OrdemServico.class);  // FROM clause
        criteria.select(cb.count(from));                              // SELECT clause
        if (executorUid != null) {                                    // WHERE clause
            criteria.where(cb.equal(from.get("executor").get("uid"), executorUid));
        }
        return em().createQuery(criteria).getSingleResult();
    }

    private List<Long> pesquisarPagina(Long executorUid, Integer de, Integer ate, String ordem) {
        Order order = new Order(ordem);

        CriteriaBuilder cb = cb();
        CriteriaQuery<Long> criteria = cb.createQuery(Long.class);    // Resulting class
        Root<OrdemServico> from = criteria.from(OrdemServico.class);  // FROM clause
        criteria.select(from.get("id"));                              // SELECT clause
        if (executorUid != null) {                                    // WHERE clause
            criteria.where(cb.equal(from.get("executor").get("uid"), executorUid));
        }
        criteria.orderBy(order.isOrderAsc() ?                         // ORDER BY clause
                cb.asc(from.get(order.getOrderBy())) :
                cb.desc(from.get(order.getOrderBy())));

        return em().createQuery(criteria)
                .setMaxResults(ate - de + 1)                          // LIMIT clause
                .setFirstResult(de)
                .getResultList();
    }

    private List<RetornoOrdemServicoV2> pesquisarPagina(List<Long> ids, String ordem, String fetch) {
        if (ids.isEmpty())
            return new ArrayList<>();

        Order order = new Order(ordem);

        CriteriaBuilder cb = cb();
        CriteriaQuery<OrdemServico> criteria = cb.createQuery(OrdemServico.class); // Resulting class
        Root<OrdemServico> from = criteria.from(OrdemServico.class);               // FROM clause
        criteria.select(from);                                                     // SELECT clause
        criteria.where(from.get("id").in(ids));                                    // WHERE clause
        criteria.orderBy(order.isOrderAsc() ?                                      // ORDER BY clause
                cb.asc(from.get(order.getOrderBy())) :
                cb.desc(from.get(order.getOrderBy())));

        setFetchJoin(from, fetch);                                                 // FETCH
        return em().createQuery(criteria).getResultList()
                .stream()
                .map(toDto())
                .collect(Collectors.toList());
    }

    private Function<OrdemServico, RetornoOrdemServicoV2> toDto() {
        return o -> {
            RetornoOrdemServicoV2 dto = new RetornoOrdemServicoV2();
            BeanUtils.copyProperties(o,dto);
            dto.setSituacaoOrdemServicoId(o.getSituacaoOrdemServico().getId());
            dto.setSituacaoOrdemServicoDescricao(o.getSituacaoOrdemServico().getDescricao());

            if (o.getMotivoCancelamento() != null) {
                dto.setMotivoCancelamentoId(o.getMotivoCancelamento().getId());
                dto.setMotivoCancelamentoDescricao(o.getMotivoCancelamento().getDescricao());
            }

            if (o.getExecutor() != null) {
                dto.setExecutorUid(o.getExecutor().getUid());
                dto.setExecutorNome(o.getExecutor().getNome());
            }

            return  dto;
        };
    }
}
