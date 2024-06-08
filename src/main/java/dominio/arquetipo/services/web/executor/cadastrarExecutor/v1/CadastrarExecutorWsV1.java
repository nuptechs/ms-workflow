package dominio.arquetipo.services.web.executor.cadastrarExecutor.v1;

import cloudsupport.security.HasAuthority;
import cloudsupport.services.Uid;
import cloudsupport.services.web.BaseWs;
import cloudsupport.services.web.Ws;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Ws
public class CadastrarExecutorWsV1 extends BaseWs {

    @Inject
    private CadastrarExecutorServiceV1 serviceV1;

    @PostMapping
    @Operation(summary = "Cadastra um Executor e retorna seu UID.",
            description = "" +
                    "Este _endpoint_ exemplifica documentação com CommonMark (formatação simples).\n\n" +

                    "A validação básica de parâmetros neste _endpoint_ (ex: obrigatoriedade) foi implementada " +
                    "programaticamente na classe de serviço, sem uso do `@Valid`. Neste caso, os erros de " +
                    "validação são emitidos como BusinessException (código HTTP 422).\n\n" +

                    "Caso seja utilizada a validação declarativa, via `@Valid`, os erros de validação serão " +
                    "emitidos no atributo `errors` do JSON de retorno, código HTTP 400, na forma de uma lista " +
                    "`{field, message}`. O _frontend_ precisará fazer o devido tratamento deste atributo para " +
                    "que a exibição dos erros seja legível e amigável para o usuário.\n\n" +

                    "O Swagger não documenta automaticamente as regras de validação, tão somente a " +
                    "obrigatoriedade de campos com validação declarativa.\n\n" +

                    "Regras:\n\n" +

                    "- Não é permitido cadastrar dois Executores com o mesmo nome.\n\n")
    @HasAuthority("atend:executor:manter")
    public Uid cadastrar(@Valid @RequestBody CadastrarExecutorParamsV1 params) {
        return serviceV1.cadastrar(params);
    }
}
