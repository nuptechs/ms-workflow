package com.empresa.arquetipo.business.features.ws.apoio.pesquisarTiposExecutores.v1;

import com.cloudsupport.business.ws.BaseWs;
import com.cloudsupport.business.ws.EnumItem;
import com.cloudsupport.business.ws.Ws;
import com.empresa.arquetipo.persistence.entity.TipoExecutor;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Ws
public class PesquisarTiposExecutoresWsV1 extends BaseWs {

    @GetMapping
    @Operation(summary = "Lista os tipos de executores")
    public List<EnumItem> pesquisar() {
        return Stream.of(TipoExecutor.values())
                    .map(i -> new EnumItem(i.getId(), i.getDescricao()))
                    .collect(Collectors.toList());
    }
}
