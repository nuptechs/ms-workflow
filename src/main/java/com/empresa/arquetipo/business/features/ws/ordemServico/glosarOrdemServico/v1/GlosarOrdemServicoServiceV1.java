package com.empresa.arquetipo.business.features.ws.ordemServico.glosarOrdemServico.v1;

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
public class GlosarOrdemServicoServiceV1 extends BaseService {

    @Inject
    private FluxoOrdemServicoComponent fluxoComponent;

    @Transactional
    public void glosar(GlosarOrdemServicoParamsV1 params) {

        // Pesquisa a OS
        OrdemServico os = findByAttr(OrdemServico.class, "protocolo", params.getProtocolo())
                .orElseThrow(() -> new BusinessException("Ordem de Serviço não encontrada"));

        // Valida se já está glosada (evita sobrescrita dos dados)
        if (os.getDataGlosa() != null)
            return;

        // Valida o fluxo
        SituacaoOrdemServico atual = os.getSituacaoOrdemServico();
        if (!(fluxoComponent.getDestinos(atual).contains(SituacaoOrdemServico.GLOSADA))) {
            throw new BusinessException("Ordem de Serviço não pode ser glosada pois ela está "
                    + atual.getDescricao());
        }
        
        // Altera
        os.setSituacaoOrdemServico(SituacaoOrdemServico.GLOSADA);
        os.setDataGlosa(OffsetDateTime.now());
        os.setObservacaoGlosa(params.getObservacao());
        os.merge();
    }
}
