package com.empresa.arquetipoService.business.ws.features.atendimento.ordemServico.encaminharOrdemServico.v1;

import com.cloudsupport.business.BaseFeatureService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class EncaminharOrdemServicoServiceV1 extends BaseFeatureService {

    @Transactional
    public void encaminhar(Long osUid, Long executorUid) {

        
    }
}
