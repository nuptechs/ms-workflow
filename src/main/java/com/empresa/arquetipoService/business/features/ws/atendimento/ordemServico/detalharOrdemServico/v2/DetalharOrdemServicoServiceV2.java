package com.empresa.arquetipoService.business.features.ws.atendimento.ordemServico.detalharOrdemServico.v2;

import com.cloudsupport.business.BaseFeatureService;
import com.cloudsupport.business.BusinessException;
import com.empresa.arquetipoService.persistence.entity.OrdemServico;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.function.Function;

@Service
public class DetalharOrdemServicoServiceV2 extends BaseFeatureService {

    @Transactional
    public RetornoV2 pesquisar(String protocolo) {
        return findByAttr(OrdemServico.class, "protocolo", protocolo)
                .map(toDto())
                .orElseThrow(() -> new BusinessException("Ordem de Serviço não encontrada."));
    }

    private Function<OrdemServico, RetornoV2> toDto() {
        return o -> {
            RetornoV2 dto = new RetornoV2();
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
