package dominio.arquetipo.services.web.executor.pesquisarExecutores.v3;

import cloudsupport.services.BaseService;
import cloudsupport.services.BusinessException;
import cloudsupport.services.web.Order;
import dominio.arquetipo.persistence.entities.Executor;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * Versão 3 - Exemplo de consulta paginada utilizando Criteria.
 */
@Service
public class PesquisarExecutoresServiceV3 extends BaseService {

    public PesquisarExecutoresRetornoV3 pesquisar(PesquisarExecutoresParamsV3 params) {

        // Valida os parâmetros
        validar(params);

        // Total de registros
        long total = pesquisarTotal(params);

        // Pesquisa os IDs da página (SEM fetch)
        List<Long> ids = pesquisarIdsPagina(params);

        // Pesquisa a página (COM fetch)
        List<Executor> pagina = pesquisarPagina(ids, params, null); // O fetch é informado aqui

        // Converte a página para DTO
        List<PesquisarExecutoresExecutorV3> lista = pagina
                .stream()
                .map(toDTO())
                .collect(Collectors.toList());

        // Retorna a página (lista de executores) e metadados da paginação
        return new PesquisarExecutoresRetornoV3(total, params.getDe(), params.getQtd(), lista);
    }

    // Pode ser suprimido, em função do @Valid
    private void validar(PesquisarExecutoresParamsV3 params) {
        if (params.getQtd() == null || params.getQtd() > 100 || params.getQtd() <= 0)
            throw new BusinessException("Tamanho inválido da página (informe entre 0 e 100).");

        if (params.getDe() == null || params.getDe() < 0)
            throw new BusinessException("Início inválido da página (informe >= 0).");

        if (StringUtils.isEmpty(params.getOrdem()))
            throw new BusinessException("Informe a ordenação.");
    }

    private long pesquisarTotal(PesquisarExecutoresParamsV3 params) {
        CriteriaBuilder builder = cb();
        CriteriaQuery<Long> criteria = builder.createQuery(Long.class); // Resulting class
        Root<Executor> from = criteria.from(Executor.class);            // FROM clause
        criteria.select(builder.count(from));                           // SELECT clause
        aplicarWhere(builder, criteria, from, params);                  // WHERE clause
        return em().createQuery(criteria).getSingleResult();
    }

    private List<Long> pesquisarIdsPagina(PesquisarExecutoresParamsV3 params) {
        Order order = new Order(params.getOrdem());

        CriteriaBuilder builder = cb();
        CriteriaQuery<Long> criteria = builder.createQuery(Long.class); // Resulting class
        Root<Executor> from = criteria.from(Executor.class);            // FROM clause
        criteria.select(from.get("id"));                                // SELECT clause
        aplicarWhere(builder, criteria, from, params);                  // WHERE clause
        criteria.orderBy(order.isOrderAsc() ?                           // ORDER BY clause
                builder.asc(from.get(order.getOrderBy())) :
                builder.desc(from.get(order.getOrderBy())));
        return em().createQuery(criteria)
                .setMaxResults(params.getQtd())                         // LIMIT clause
                .setFirstResult(params.getDe())                         // OFFSET clause
                .getResultList();
    }

    private List<Executor> pesquisarPagina(List<Long> ids, PesquisarExecutoresParamsV3 params, String fetch) {
        if (ids.isEmpty())
            return new ArrayList<>();
        Order order = new Order(params.getOrdem());

        CriteriaBuilder builder = cb();
        CriteriaQuery<Executor> criteria = builder.createQuery(Executor.class); // Resulting class
        Root<Executor> from = criteria.from(Executor.class);                    // FROM clause
        criteria.select(from);                                                  // SELECT clause
        criteria.where(from.get("id").in(ids));                                 // WHERE clause
        criteria.orderBy(order.isOrderAsc() ?                                   // ORDER BY clause
                builder.asc(from.get(order.getOrderBy())) :
                builder.desc(from.get(order.getOrderBy())));
        setFetchJoin(from, fetch);                                              // FETCH
        return em().createQuery(criteria).getResultList();
    }

    private void aplicarWhere(CriteriaBuilder builder, CriteriaQuery criteria,
                              Root<Executor> from, PesquisarExecutoresParamsV3 params) {
        List<Predicate> predicates = new ArrayList<>();

        // Filtro de tipo executor
        if (params.getTipoExecutorId() != null) {
            predicates.add(builder.equal(
                    from.get("tipoExecutor"), //.get("uid"),
                    params.getTipoExecutorId()));
        }

        // Filtro de nome
        if (StringUtils.isNotEmpty(params.getNome())) {
            predicates.add(builder.like(
                    from.get("nome"),
                    "%"+params.getNome()+"%"));
        }
        if (!predicates.isEmpty()) {
            criteria.where(predicates.toArray(new Predicate[]{}));
        }
    }

    private Function<Executor, PesquisarExecutoresExecutorV3> toDTO() {
        return executor -> {
            PesquisarExecutoresExecutorV3 dto = new PesquisarExecutoresExecutorV3();
            dto.setUid(executor.getUid());
            dto.setNome(executor.getNome());
            dto.setDataInativacao(executor.getDataInativacao());
            dto.setTipoExecutorId(executor.getTipoExecutor().getId());
            dto.setTipoExecutorDescricao(executor.getTipoExecutor().getDescricao());
            return dto;
        };
    }
}
