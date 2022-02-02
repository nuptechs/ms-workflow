package com.empresa.arquetipoService.business.ws.features.atendimento.ordemServico.glosarOrdemServico.v1;

import com.cloudsupport.business.BaseFeatureService;
import com.cloudsupport.business.BusinessException;
import com.empresa.arquetipoService.persistence.entity.OrdemServico;
import com.empresa.arquetipoService.persistence.entity.SituacaoOrdemServico;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Service
public class GlosarOrdemServicoServiceV1 extends BaseFeatureService {

    @Transactional
    public void glosar(String protocolo, ParamsV1 params) {

        // Consulta
        OrdemServico os = findByAttr(OrdemServico.class, "protocolo", protocolo)
                .orElseThrow(() -> new BusinessException("Ordem de Serviço não encontrada."));

        // Altera
        if (os.getDataGlosa() == null) { // Evita dupla glosa
            os.setSituacaoOrdemServico(SituacaoOrdemServico.GLOSADA);
            os.setDataGlosa(OffsetDateTime.now());
            os.setObservacaoGlosa(params.getObservacao());
            os.merge();
        }
    }
}
