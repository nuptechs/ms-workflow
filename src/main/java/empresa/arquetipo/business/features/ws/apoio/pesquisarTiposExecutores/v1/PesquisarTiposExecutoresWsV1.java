package empresa.arquetipo.business.features.ws.apoio.pesquisarTiposExecutores.v1;

import cloudsupport.business.ws.BaseWs;
import cloudsupport.business.ws.Ws;
import empresa.arquetipo.persistence.entity.TipoExecutor;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Ws
public class PesquisarTiposExecutoresWsV1 extends BaseWs {

    @GetMapping
    @Operation(summary = "Lista os tipos de executores")
    public List<Map> pesquisar() {
        return Stream.of(TipoExecutor.values())
                    .map(i -> Map.of(
                            "id", i.getId(),
                            "descricao", i.getDescricao()))
                    .collect(Collectors.toList());
    }
}
