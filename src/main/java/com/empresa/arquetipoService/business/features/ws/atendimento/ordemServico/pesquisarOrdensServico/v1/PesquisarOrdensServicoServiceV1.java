package com.empresa.arquetipoService.business.features.ws.atendimento.ordemServico.pesquisarOrdensServico.v1;

import com.cloudsupport.business.BaseFeatureService;
import com.empresa.arquetipoService.persistence.entity.OrdemServico;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class PesquisarOrdensServicoServiceV1 extends BaseFeatureService {

    @Transactional
    public RetornoV1 pesquisar() {

        // Consulta
        List<RetornoOrdemServicoV1> lista =
                findAll(OrdemServico.class)
                        .stream()
                        .map(toDto())
                        .collect(Collectors.toList());

        return new RetornoV1(lista);
    }

    private Function<OrdemServico, RetornoOrdemServicoV1> toDto() {
        return o -> {
            RetornoOrdemServicoV1 dto = new RetornoOrdemServicoV1();
            BeanUtils.copyProperties(o,dto);
            dto.setSituacaoOrdemServicoDescricao(o.getSituacaoOrdemServico().getDescricao());

            if (o.getMotivoCancelamento() != null)
                dto.setMotivoCancelamentoDescricao(o.getMotivoCancelamento().getDescricao());

            if (o.getExecutor() != null)
                dto.setExecutorNome(o.getExecutor().getNome());

            return  dto;
        };
    }
}
