package com.empresa.arquetipo.business.features.ws.apoio.pesquisarMotivosCancelamento.v1;

import com.cloudsupport.business.ws.BaseWs;
import com.cloudsupport.business.ws.EnumItem;
import com.cloudsupport.business.ws.Ws;
import com.empresa.arquetipo.persistence.entity.MotivoCancelamento;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Ws
public class PesquisarMotivosCancelamentoWsV1 extends BaseWs {

    @GetMapping
    @Operation(summary = "Lista os Motivos de Cancelamento de OS")
    public List<EnumItem> pesquisar() {
        return Arrays.stream(MotivoCancelamento.values())
                .map(i -> new EnumItem(i.getId(), i.getDescricao()))
                .collect(Collectors.toList());
    }
}
