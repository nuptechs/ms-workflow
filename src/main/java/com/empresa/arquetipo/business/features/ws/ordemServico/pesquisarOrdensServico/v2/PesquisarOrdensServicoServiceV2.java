package com.empresa.arquetipo.business.features.ws.ordemServico.pesquisarOrdensServico.v2;

import com.cloudsupport.business.BaseService;
import com.empresa.arquetipo.persistence.entity.OrdemServico;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * Versão 2 criada para exemplificar consulta utilizando Java 7.
 */
@Service
public class PesquisarOrdensServicoServiceV2 extends BaseService {

    public PesquisarOrdensServicoRetornoV2 pesquisar() {
        List<OrdemServico> oss = findAll(OrdemServico.class);
        List<PesquisarOrdensServicoOSV2> dtos = new ArrayList<>();

        for (int i = 0; i < oss.size(); i++) {
            OrdemServico os = oss.get(i);
            PesquisarOrdensServicoOSV2 dto = toDTO(os);
            dtos.add(dto);
        }

        PesquisarOrdensServicoRetornoV2 retorno = new PesquisarOrdensServicoRetornoV2(dtos);
        return retorno;
    }

    private PesquisarOrdensServicoOSV2 toDTO(OrdemServico os) {
        PesquisarOrdensServicoOSV2 dto = new PesquisarOrdensServicoOSV2();
        dto.setDataAbertura(os.getDataAbertura());
        dto.setDataAteste(os.getDataAteste());
        dto.setDataCancelamento(os.getDataCancelamento());
        dto.setDataEncaminhamento(os.getDataEncaminhamento());
        dto.setDataExecucao(os.getDataExecucao());
        dto.setDescricao(os.getDescricao());
        dto.setProtocolo(os.getProtocolo());
        dto.setObservacaoEncaminhamento(os.getObservacaoEncaminhamento());
        dto.setObservacaoGlosa(os.getObservacaoGlosa());
        return dto;
    }
}
