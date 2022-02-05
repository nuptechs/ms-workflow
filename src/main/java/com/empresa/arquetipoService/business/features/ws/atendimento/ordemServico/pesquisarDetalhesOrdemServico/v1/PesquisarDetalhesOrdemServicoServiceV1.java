package com.empresa.arquetipoService.business.features.ws.atendimento.ordemServico.pesquisarDetalhesOrdemServico.v1;

import com.cloudsupport.business.BaseFeatureService;
import com.cloudsupport.business.BusinessException;
import com.empresa.arquetipoService.persistence.entity.OrdemServico;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.function.Function;

@Service
public class PesquisarDetalhesOrdemServicoServiceV1 extends BaseFeatureService {

    @Transactional
    public RetornoV1 pesquisar(String protocolo) {
        return findByAttr(OrdemServico.class, "protocolo", protocolo)
                .map(toDto())
                .orElseThrow(() -> new BusinessException("Ordem de Serviço não encontrada."));
    }

    private Function<OrdemServico, RetornoV1> toDto() {
        return o -> {
            RetornoV1 dto = new RetornoV1();
            BeanUtils.copyProperties(o,dto);

            dto.setSituacaoOrdemServicoId(o.getSituacaoOrdemServico().getId());
            dto.setSituacaoOrdemServicoDescricao(o.getSituacaoOrdemServico().getDescricao());

            if (o.getMotivoCancelamento() != null) {
                dto.setMotivoCancelamentoId(o.getMotivoCancelamento().getId());
                dto.setMotivoCancelamentoDescricao(o.getMotivoCancelamento().getDescricao());
            }

            if (o.getExecutor() != null) {
                dto.setExecutorUid(o.getExecutor().getUid());
                dto.setExecutorNome(o.getExecutor().getNome());
            }

            return  dto;
        };
    }
}
