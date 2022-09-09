package com.empresa.arquetipo.business.features.ws.ordemServico.pesquisarOrdensServico.v1;

import com.cloudsupport.business.BaseService;
import com.empresa.arquetipo.persistence.entity.OrdemServico;
import org.springframework.stereotype.Service;

import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class PesquisarOrdensServicoServiceV1 extends BaseService {

    public PesquisarOrdensServicoRetornoV1 pesquisar() {
        return new PesquisarOrdensServicoRetornoV1(
                findAll(OrdemServico.class)
                        .stream()
                        .map(toDTO())
                        .collect(Collectors.toList()));
    }

    private Function<OrdemServico, PesquisarOrdensServicoOSV1> toDTO() {
        return os -> {
            PesquisarOrdensServicoOSV1 dto = new PesquisarOrdensServicoOSV1();
            dto.setProtocolo(os.getProtocolo());
            dto.setDescricao(os.getDescricao());
            dto.setDataAbertura(os.getDataAbertura());
            dto.setDataAteste(os.getDataAteste());
            dto.setDataCancelamento(os.getDataCancelamento());
            dto.setDataEncaminhamento(os.getDataEncaminhamento());
            dto.setDataExecucao(os.getDataExecucao());
            dto.setDataGlosa(os.getDataGlosa());
            dto.setObservacaoEncaminhamento(os.getObservacaoEncaminhamento());
            dto.setObservacaoAteste(os.getObservacaoAteste());
            dto.setObservacaoGlosa(os.getObservacaoGlosa());
            return dto;
        };
    }
}
