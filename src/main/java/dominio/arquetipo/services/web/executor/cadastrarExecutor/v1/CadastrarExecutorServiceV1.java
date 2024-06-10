package dominio.arquetipo.services.web.executor.cadastrarExecutor.v1;

import cloudsupport.services.BaseService;
import cloudsupport.services.BusinessException;
import cloudsupport.services.Uid;
import cloudsupport.services.UidGenerator;
import dominio.arquetipo.persistence.entities.Executor;
import dominio.arquetipo.persistence.entities.TipoExecutor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CadastrarExecutorServiceV1 extends BaseService {

    @Transactional
    public Uid cadastrar(CadastrarExecutorParamsV1 params) {

        // Valida
        this.validar(params);

        if (params.getNome().equals("a"))
            throw new RuntimeException("xx");

        // Obtém o TipoExecutor
        TipoExecutor tipoExecutor = TipoExecutor.getEnum(params.getTipoExecutorId())
                .orElseThrow(() -> new BusinessException("O tipo de executor é inválido"));

        // Cadastra
        Executor e = new Executor();
        e.setUid(UidGenerator.nextLong());
        e.setNome(params.getNome());
        e.setTipoExecutor(tipoExecutor);
        e.persist(); // Active Record

        return new Uid(e.getUid());
    }

    private void validar(CadastrarExecutorParamsV1 params) {

        // Valida duplicidade de nome
        List<Long> uid = em().createQuery("SELECT uid FROM Executor WHERE nome = :nome") // JPQL
                .setParameter("nome", params.getNome())
                .getResultList();
        if (uid != null && !uid.isEmpty())
            throw new BusinessException("Executor já cadastrado, UID " + uid.get(0));
    }

}
