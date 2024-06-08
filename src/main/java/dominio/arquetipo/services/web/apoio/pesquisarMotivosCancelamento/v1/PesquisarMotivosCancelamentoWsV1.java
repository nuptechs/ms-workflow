package dominio.arquetipo.services.web.apoio.pesquisarMotivosCancelamento.v1;

import cloudsupport.security.HasAuthority;
import cloudsupport.services.web.BaseWs;
import cloudsupport.services.web.Ws;
import dominio.arquetipo.persistence.entities.MotivoCancelamento;
import dominio.arquetipo.utils.EnumUtils;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Ws
public class PesquisarMotivosCancelamentoWsV1 extends BaseWs {

    @GetMapping
    @Operation(summary = "Lista os Motivos de Cancelamento de OS")
    @HasAuthority("atend")
    public List<EnumUtils.SimpleEntry> pesquisar() {
        return Arrays.stream(MotivoCancelamento.values())
                .map(i -> EnumUtils.of(i.getId(), i.getDescricao()))
                .collect(Collectors.toList());
    }
}
