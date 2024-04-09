package empresa.arquetipo.business.features.ws.executor.pesquisarExecutores.v1;

import cloudsupport.business.BaseService;
import empresa.arquetipo.persistence.entity.Executor;
import org.springframework.stereotype.Service;

import java.util.stream.Collectors;

/**
 * Versão 1 - Exemplo de consulta simples, não paginada, via findAll().
 */
@Service
public class PesquisarExecutoresServiceV1 extends BaseService {

    public PesquisarExecutoresRetornoV1 pesquisar() {
        return new PesquisarExecutoresRetornoV1(
                findAll(Executor.class)
                        .stream()
                        .map(executor -> new PesquisarExecutoresExecutorV1(
                                executor.getUid(),
                                executor.getNome(),
                                executor.getDataInativacao(),
                                executor.getTipoExecutor().getId(),
                                executor.getTipoExecutor().getDescricao()
                        ))
                        .collect(Collectors.toList()));
    }
}
