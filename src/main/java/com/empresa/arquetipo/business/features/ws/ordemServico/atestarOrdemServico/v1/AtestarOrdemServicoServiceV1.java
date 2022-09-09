package com.empresa.arquetipo.business.features.ws.ordemServico.atestarOrdemServico.v1;

import com.cloudsupport.business.BaseService;
import com.cloudsupport.business.BusinessException;
import com.empresa.arquetipo.business.common.ordemServico.FluxoOrdemServicoComponent;
import com.empresa.arquetipo.persistence.entity.OrdemServico;
import com.empresa.arquetipo.persistence.entity.SituacaoOrdemServico;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.inject.Inject;
import java.time.OffsetDateTime;

@Service
public class AtestarOrdemServicoServiceV1 extends BaseService {

    @Inject
    private FluxoOrdemServicoComponent fluxoComponent;

    @Transactional
    public void atestar(AtestarOrdemServicoParamsV1 params) {

        // Pesquisa a OS
        OrdemServico os = findByAttr(OrdemServico.class, "protocolo", params.getProtocolo())
                .orElseThrow(() -> new BusinessException("Ordem de Serviço não encontrada"));

        // Valida o fluxo
        SituacaoOrdemServico atual = os.getSituacaoOrdemServico();
        if (!(fluxoComponent.getDestinos(atual).contains(SituacaoOrdemServico.ATESTADA))) {
            throw new BusinessException("Ordem de Serviço não pode ser atestada pois ela está "
                    + atual.getDescricao());
        }

        // Altera
        os.setDataAteste(OffsetDateTime.now());
        os.setSituacaoOrdemServico(SituacaoOrdemServico.ATESTADA);
        os.merge(); // Active Record
    }
}
