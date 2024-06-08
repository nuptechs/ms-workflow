package dominio.arquetipo.services.web.executor.pesquisarExecutores.v4;

import cloudsupport.persistence.PageableQuery;
import cloudsupport.services.BaseService;
import cloudsupport.services.BusinessException;
import dominio.arquetipo.persistence.entities.Executor;
import jakarta.persistence.criteria.Predicate;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

/**
 * Versão 4 - Exemplo de consulta paginada utilizando PageableQuery do Cloudsupport.
 */
@Service
public class PesquisarExecutoresServiceV4 extends BaseService {

    public PesquisarExecutoresRetornoV4 pesquisar(PesquisarExecutoresParamsV4 params) {

        // Valida os parâmetros
        validar(params);

        // Faz a pesquisa paginada
        PageableQuery.Result<PesquisarExecutoresExecutorV4> result;
        result = PageableQuery.<Executor, PesquisarExecutoresExecutorV4>builder()
                .clazz(Executor.class)
                .entityManager(em())
                .first(params.getDe())
                .limit(params.getQtd())
                .order(params.getOrdem())
                //.fetch("empresa") // Exemplo de fetch
                .predicate((criteria, from) -> { // WHERE clause

                    List<Predicate> predicates = new ArrayList<>();

                    // Filtro de tipo executor
                    if (params.getTipoExecutorId() != null) {
                        predicates.add(cb().equal(
                                from.get("tipoExecutor"),
                                params.getTipoExecutorId()));
                    }
                    // Filtro de nome
                    if (StringUtils.isNotEmpty(params.getNome())) {
                        predicates.add(cb().like(
                                from.get("nome"),
                                "%"+params.getNome()+"%"));
                    }
                    if (!predicates.isEmpty()) {
                        criteria.where(predicates.toArray(new Predicate[]{}));
                    }

                })
                .converter(toDTO())
                .build()
                .query();

        return new PesquisarExecutoresRetornoV4(
                result.getTotal(),
                params.getDe(),
                params.getQtd(),
                result.getList());
    }

    // Pode ser suprimido, em função do @Valid
    private void validar(PesquisarExecutoresParamsV4 params) {
        if (params.getQtd() == null || params.getQtd() > 100 || params.getQtd() <= 0)
            throw new BusinessException("Tamanho inválido da página (informe entre 0 e 100).");

        if (params.getDe() == null || params.getDe() < 0)
            throw new BusinessException("Início inválido da página (informe >= 0).");

        if (StringUtils.isEmpty(params.getOrdem()))
            throw new BusinessException("Informe a ordenação.");
    }

    private Function<Executor, PesquisarExecutoresExecutorV4> toDTO() {
        return executor -> {
            PesquisarExecutoresExecutorV4 dto = new PesquisarExecutoresExecutorV4();
            dto.setUid(executor.getUid());
            dto.setNome(executor.getNome());
            dto.setDataInativacao(executor.getDataInativacao());
            dto.setTipoExecutorId(executor.getTipoExecutor().getId());
            dto.setTipoExecutorDescricao(executor.getTipoExecutor().getDescricao());
            return dto;
        };
    }
}
