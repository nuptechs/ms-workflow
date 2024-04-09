package empresa.arquetipo.business.features.ws.ordemServico.glosarOrdemServico.v1;

import cloudsupport.business.BaseService;
import cloudsupport.business.BusinessException;
import empresa.arquetipo.business.common.ordemServico.FluxoOrdemServicoComponent;
import empresa.arquetipo.persistence.entity.OrdemServico;
import empresa.arquetipo.persistence.entity.SituacaoOrdemServico;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.inject.Inject;
import java.time.OffsetDateTime;
import java.util.Objects;

@Service
public class GlosarOrdemServicoServiceV1 extends BaseService {

    @Inject
    private FluxoOrdemServicoComponent fluxoComponent;

    @Transactional
    public void glosar(GlosarOrdemServicoParamsV1 params) {

        // Pesquisa a OS
        OrdemServico os = findByAttr(OrdemServico.class, "protocolo", params.getProtocolo())
                .orElseThrow(() -> new BusinessException("Ordem de Serviço não encontrada"));
        SituacaoOrdemServico atual = os.getSituacaoOrdemServico();

        // Evita erro se repetição do request (idempotência)
        if (os.getDataGlosa() != null && atual == SituacaoOrdemServico.GLOSADA
                && Objects.equals(os.getObservacaoGlosa(), params.getObservacao()))
            return;

        // Valida o fluxo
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
