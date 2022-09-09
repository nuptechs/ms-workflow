package com.empresa.arquetipo.business.features.ws.executor.cadastrarExecutor.v1;

import com.cloudsupport.business.BaseService;
import com.cloudsupport.business.BusinessException;
import com.cloudsupport.business.UidGenerator;
import com.cloudsupport.business.ws.Uid;
import com.empresa.arquetipo.persistence.entity.Executor;
import com.empresa.arquetipo.persistence.entity.TipoExecutor;
import com.empresa.arquetipo.remote.notificacoes.enviarNotificacaoEmail.EnviarNotificacaoEmailParams;
import com.empresa.arquetipo.remote.notificacoes.enviarNotificacaoEmail.EnviarNotificacaoEmailRemote;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.inject.Inject;
import java.util.List;

@Service
public class CadastrarExecutorServiceV1 extends BaseService {

    @Inject
    private EnviarNotificacaoEmailRemote emailRemote;

    @Transactional
    public Uid cadastrar(CadastrarExecutorParamsV1 params) {

        // Faz as validações
        this.validar(params);

        // Obtém o TipoExecutor
        TipoExecutor tipoExecutor = TipoExecutor.getEnum(params.getTipoExecutorId())
                .orElseThrow(() -> new BusinessException("Tipo executor inválido"));

        // Cadastra
        Executor e = new Executor();
        e.setUid(UidGenerator.get().next());
        e.setNome(params.getNome());
        e.setTipoExecutor(tipoExecutor);
        e.persist(); // Active Record

        // Notifica
        emailRemote.enviar(new EnviarNotificacaoEmailParams(
                "admin@domain.com",
                "Executor cadastrado",
                "<p>Novo executor foi cadastrado: <b>" + params.getNome() + "</b></p>."));

        return new Uid(e.getUid());
    }

    private void validar(CadastrarExecutorParamsV1 params) {
        // Valida campos obrigatórios
        if (StringUtils.isEmpty(params.getNome())) {
            throw new BusinessException("Informe o nome do executor");
        }
        if (params.getTipoExecutorId() == null) {
            throw new BusinessException("Informe o tipo do executor");
        }

        // Valida duplicidade de nome
        List<Long> uid = em().createQuery("SELECT uid FROM Executor WHERE nome = :nome") // JPQL
                .setParameter("nome", params.getNome())
                .getResultList();
        if (uid != null && !uid.isEmpty())
            throw new BusinessException("Executor já cadastrado, UID " + uid.get(0));
    }

}
