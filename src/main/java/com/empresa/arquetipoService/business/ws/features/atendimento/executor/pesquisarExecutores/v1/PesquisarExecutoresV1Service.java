package com.empresa.arquetipoService.business.ws.features.atendimento.executor.pesquisarExecutores.v1;

import com.cloudsupport.business.BaseFeatureService;
import com.empresa.arquetipoService.persistence.entity.Executor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PesquisarExecutoresV1Service extends BaseFeatureService {

    @Transactional
    public PesquisarExecutoresV1OutDTO pesquisar(String ordem) {

        // Ordenação
        String orderBy = ordem.substring(1);
        boolean orderAsc = "+".equals(ordem.charAt(0));

        // Consulta
        List<PesquisarExecutoresV1OutExecutorDTO> lista =
                findAll(Executor.class, orderBy, orderAsc)
                .stream()
                .map(e -> new PesquisarExecutoresV1OutExecutorDTO(e.getNome(), e.getDataInativacao()))
                .collect(Collectors.toList());

        return new PesquisarExecutoresV1OutDTO(lista);
    }
}
