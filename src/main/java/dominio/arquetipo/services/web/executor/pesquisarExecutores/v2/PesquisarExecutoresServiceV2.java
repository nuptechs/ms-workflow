package dominio.arquetipo.services.web.executor.pesquisarExecutores.v2;

import cloudsupport.services.BaseService;
import cloudsupport.services.BusinessException;
import cloudsupport.services.web.Order;
import dominio.arquetipo.persistence.entities.Executor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * Versão 2 - Exemplo de consulta paginada utilizando JPQL.
 */
@Service
public class PesquisarExecutoresServiceV2 extends BaseService {

    public PesquisarExecutoresRetornoV2 pesquisar(PesquisarExecutoresParamsV2 params) {
        validar(params); // Valida os parâmetros

        long total = pesquisarTotal(params); // Total de registros

        List<Long> ids = pesquisarIdsPagina(params); // Pesquisa os IDs da página (SEM fetch)

        List<Executor> pagina = pesquisarPagina(ids, params, "r.empresa"); // Pesquisa a página (COM fetch)

        List<PesquisarExecutoresExecutorV2> lista = pagina // Converte para DTO
                .stream()
                .map(toDTO())
                .collect(Collectors.toList());

        return new PesquisarExecutoresRetornoV2(total, params.getDe(), params.getQtd(), lista);
    }

    // Pode ser suprimido, em função do @Valid
    private void validar(PesquisarExecutoresParamsV2 params) {
        if (params.getQtd() == null || params.getQtd() > 100 || params.getQtd() <= 0)
            throw new BusinessException("Tamanho inválido da página (informe entre 0 e 100).");

        if (params.getDe() == null || params.getDe() < 0)
            throw new BusinessException("Início inválido da página (informe >= 0).");

        if (StringUtils.isEmpty(params.getOrdem()))
            throw new BusinessException("Informe a ordenação.");
    }

    private long pesquisarTotal(PesquisarExecutoresParamsV2 params) {
        Long total = em().createQuery(
                "SELECT count(1) FROM Executor " +
                        "WHERE  (:nome1 is null OR nome like :nome2) AND " +
                        "       (:tipoExecutorId1 is null OR tipoExecutor_id = :tipoExecutorId2) ",
                        Long.class)
                .setParameter("nome1", params.getNome())
                .setParameter("nome2", "%" + params.getNome() + "%")
                .setParameter("tipoExecutorId1", params.getTipoExecutorId())
                .setParameter("tipoExecutorId2", params.getTipoExecutorId())
                .getSingleResult();
        return total;
    }

    private List<Long> pesquisarIdsPagina(PesquisarExecutoresParamsV2 params) {
        Order order = new Order(params.getOrdem());

        List<Long> ids = em().createQuery(
                "SELECT id FROM Executor " +
                        "WHERE  (:nome1 is null OR nome like :nome2) AND " +
                        "       (:tipoExecutorId1 is null OR tipoExecutor_id = :tipoExecutorId2) " +
                        "ORDER BY " + order.getOrderBy() + (order.isOrderAsc() ? " ASC" : " DESC"),
                        Long.class)
                .setParameter("nome1", params.getNome())
                .setParameter("nome2", "%" + params.getNome() + "%")
                .setParameter("tipoExecutorId1", params.getTipoExecutorId())
                .setParameter("tipoExecutorId2", params.getTipoExecutorId())
                .setMaxResults(params.getQtd())
                .setFirstResult(params.getDe())
                .getResultList();
        return ids;
    }

    private List<Executor> pesquisarPagina(List<Long> ids, PesquisarExecutoresParamsV2 params, String fetch) {
        if (ids.isEmpty())
            return new ArrayList<>();
        Order order = new Order(params.getOrdem());

        List<Executor> pagina = em().createQuery(
                "SELECT r FROM Executor r " + // alias devido ao fetch
                        getFetchJoinClauses(fetch) +
                        "WHERE r.id in (:ids) " +
                        "ORDER BY r." + order.getOrderBy() + (order.isOrderAsc() ? " ASC" : " DESC"),
                        Executor.class)
                .setParameter("ids", ids)
                .getResultList();
        return pagina;
    }

    private Function<Executor, PesquisarExecutoresExecutorV2> toDTO() {
        return executor -> {
            PesquisarExecutoresExecutorV2 dto = new PesquisarExecutoresExecutorV2();
            dto.setUid(executor.getUid());
            dto.setNome(executor.getNome());
            dto.setDataInativacao(executor.getDataInativacao());
            dto.setTipoExecutorId(executor.getTipoExecutor().getId());
            dto.setTipoExecutorDescricao(executor.getTipoExecutor().getDescricao());
            return dto;
        };
    }
}
