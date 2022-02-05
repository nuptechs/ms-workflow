package com.empresa.arquetipoService.business.features.ws.atendimento.ordemServico.pesquisarFluxoOrdemServico.v1;

import com.cloudsupport.business.BaseFeatureService;
import com.empresa.arquetipoService.business.common.atendimento.FluxoOrdemServicoComponent;
import com.empresa.arquetipoService.persistence.entity.SituacaoOrdemServico;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.inject.Inject;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class PesquisarFluxoOrdemServicoServiceV1 extends BaseFeatureService {

    @Inject
    private FluxoOrdemServicoComponent fluxo;

    @Transactional
    public RetornoV1 pesquisar() {
        Map<SituacaoOrdemServico, List<SituacaoOrdemServico>> map = fluxo.getFluxo();

        // Converte o fluxo para dto
        RetornoV1 dto = new RetornoV1();
        dto.setSituacoesOrigem(new ArrayList<>());

        for (SituacaoOrdemServico situacaoOrigem : map.keySet()) {
            RetornoSituacaoOrigemV1 origemDTO = new RetornoSituacaoOrigemV1();
            origemDTO.setSituacaoId(situacaoOrigem.getId());
            origemDTO.setSituacaoDescricao(situacaoOrigem.getDescricao());
            origemDTO.setSituacoesDestino(new ArrayList<>());
            dto.getSituacoesOrigem().add(origemDTO);

            List<SituacaoOrdemServico> situacoesDestino = map.get(situacaoOrigem);
            for (SituacaoOrdemServico situacaoDestino : situacoesDestino) {
                RetornoSituacaoDestinoV1 destinoDTO = new RetornoSituacaoDestinoV1();
                destinoDTO.setSituacaoId(situacaoDestino.getId());
                destinoDTO.setSituacaoDescricao(situacaoDestino.getDescricao());
                origemDTO.getSituacoesDestino().add(destinoDTO);
            }
        }

        return dto;
    }

}
