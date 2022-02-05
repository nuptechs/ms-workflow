package com.empresa.arquetipoService.business.common.atendimento;

import com.cloudsupport.business.BaseFeatureComponent;
import com.empresa.arquetipoService.persistence.entity.SituacaoOrdemServico;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class FluxoOrdemServicoComponent extends BaseFeatureComponent {

    private static final Map<SituacaoOrdemServico, List<SituacaoOrdemServico>> fluxo;

    static {
        fluxo = new HashMap<>();

        fluxo.put(SituacaoOrdemServico.ABERTA,
                Arrays.asList(
                        SituacaoOrdemServico.EM_ANDAMENTO,
                        SituacaoOrdemServico.CANCELADA));

        fluxo.put(SituacaoOrdemServico.EM_ANDAMENTO,
                Arrays.asList(
                        SituacaoOrdemServico.EM_ANDAMENTO, // reencaminhamento
                        SituacaoOrdemServico.CANCELADA,
                        SituacaoOrdemServico.EXECUTADA));

        fluxo.put(SituacaoOrdemServico.EXECUTADA,
                Arrays.asList(
                        SituacaoOrdemServico.CANCELADA,
                        SituacaoOrdemServico.ATESTADA,
                        SituacaoOrdemServico.GLOSADA));

        fluxo.put(SituacaoOrdemServico.CANCELADA,
                Arrays.asList(
                        SituacaoOrdemServico.EM_ANDAMENTO)); // Reaberta

        fluxo.put(SituacaoOrdemServico.ATESTADA,
                Arrays.asList()); // Situacao final

        fluxo.put(SituacaoOrdemServico.GLOSADA,
                Arrays.asList()); // Situacao final

    }

    public Map<SituacaoOrdemServico, List<SituacaoOrdemServico>> getFluxo() {
        return fluxo;
    }

    public List<SituacaoOrdemServico> getDestinos(SituacaoOrdemServico origem) {
        List<SituacaoOrdemServico> destinos = fluxo.get(origem);
        if (destinos == null)
            throw new RuntimeException("Situação não mapeada");
        return destinos;
    }
}
