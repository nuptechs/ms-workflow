package com.empresa.arquetipoService.business.features.ws.atendimento.ordemServico.atestarOrdemServico.v1;

import com.cloudsupport.business.BaseFeatureService;
import com.cloudsupport.business.BusinessException;
import com.empresa.arquetipoService.business.common.atendimento.FluxoOrdemServicoComponent;
import com.empresa.arquetipoService.persistence.entity.OrdemServico;
import com.empresa.arquetipoService.persistence.entity.SituacaoOrdemServico;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.inject.Inject;
import java.time.OffsetDateTime;

@Service
public class AtestarOrdemServicoServiceV1 extends BaseFeatureService {

    @Inject
    private FluxoOrdemServicoComponent fluxo;

    @Transactional
    public void atestar(String protocolo, ParamsV1 params) {

        // Consulta
        OrdemServico os = findByAttr(OrdemServico.class, "protocolo", protocolo)
                .orElseThrow(() -> new BusinessException("Ordem de Serviço não encontrada."));

        // Ja atestada (evita sobrescrita dos dados)
        if (os.getDataAteste() != null)
            return;

        // Valida
        SituacaoOrdemServico atual = os.getSituacaoOrdemServico();
        if (!fluxo.getDestinos(atual).contains(SituacaoOrdemServico.ATESTADA))
            throw new BusinessException("Ordem de Serviço não pode ser atestada pois ela está " + atual.getDescricao());

        // Altera
        os.setSituacaoOrdemServico(SituacaoOrdemServico.ATESTADA);
        os.setDataAteste(OffsetDateTime.now());
        os.setValorAprovado(params.getValorAprovado());
        os.merge();
    }
}
