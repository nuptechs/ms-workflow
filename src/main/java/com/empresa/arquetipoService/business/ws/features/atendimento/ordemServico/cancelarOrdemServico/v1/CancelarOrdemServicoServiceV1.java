package com.empresa.arquetipoService.business.ws.features.atendimento.ordemServico.cancelarOrdemServico.v1;

import com.cloudsupport.business.BaseFeatureService;
import com.cloudsupport.business.BusinessException;
import com.empresa.arquetipoService.persistence.entity.Executor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;

@Service
public class CancelarOrdemServicoServiceV1 extends BaseFeatureService {

    @Transactional
    public void cancelar(Long uid) {


    }
}
