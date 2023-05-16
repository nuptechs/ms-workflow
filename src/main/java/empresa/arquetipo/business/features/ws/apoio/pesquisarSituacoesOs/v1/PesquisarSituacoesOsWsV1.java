package empresa.arquetipo.business.features.ws.apoio.pesquisarSituacoesOs.v1;

import cloudsupport.business.ws.BaseWs;
import cloudsupport.business.ws.EnumItem;
import cloudsupport.business.ws.Ws;
import empresa.arquetipo.persistence.entity.SituacaoOrdemServico;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Ws
public class PesquisarSituacoesOsWsV1 extends BaseWs {

    @GetMapping
    @Operation(summary = "Lista as Situações de OS")
    public List<EnumItem> pesquisar() {
        return Arrays.stream(SituacaoOrdemServico.values())
                .map(i -> new EnumItem(i.getId(), i.getDescricao()))
                .collect(Collectors.toList());
    }
}
