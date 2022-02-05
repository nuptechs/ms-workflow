package com.empresa.arquetipoService.business.features.ws.atendimento.ordemServico.pesquisarOrdensServico.v1;

import com.cloudsupport.business.BaseFeatureService;
import com.empresa.arquetipoService.persistence.entity.OrdemServico;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class PesquisarOrdensServicoServiceV1 extends BaseFeatureService {

    @Transactional
    public RetornoV1 pesquisar() {
        return new RetornoV1(
                findAll(OrdemServico.class)
                        .stream()
                        .map(toDto())
                        .collect(Collectors.toList())
        );
    }

    private Function<OrdemServico, RetornoOrdemServicoV1> toDto() {
        return o -> {
            RetornoOrdemServicoV1 dto = new RetornoOrdemServicoV1();
            BeanUtils.copyProperties(o,dto);
            dto.setSituacaoOrdemServicoDescricao(o.getSituacaoOrdemServico().getDescricao());

            if (o.getExecutor() != null)
                dto.setExecutorNome(o.getExecutor().getNome());

            return  dto;
        };
    }
}
