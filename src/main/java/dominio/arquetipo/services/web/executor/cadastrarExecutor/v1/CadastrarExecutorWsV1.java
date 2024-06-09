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

                    "As validações estáticas e básicas de parâmetros de _endpoint_ (ex: obrigatoriedade, tipo, máscara) " +
                    "foram implementadas declarativamente via Jakarta Validation, com uso do `@Valid`. Neste caso, os erros " +
                    "de validação são retornados no atributo `errors` do JSON de retorno, com código HTTP 400, na forma " +
                    "de uma lista `{field, message}`. A interface gráfica pode posicionar os erros nos respectivos campos de " +
                    "formulário ou apenas exibir a lista de mensagens.\n\n" +

                    "Outras validações são implementadas programaticamente na classe de serviço, que podem incluir validações " +
                    "parâmetros de _endpoint_ (ex: o valor do parâmetro não faz parte do domínio possível) ou outras regras " +
                    "de negócio mais avançadas. As de classes de serviço emitem erro de violação de regra via BusinessException. " +
                    "Nesses casos, os erros são retornados no atributo `message` do JSON de retorno, com código HTTP 422.\n\n" +

                    "O Swagger não documenta automaticamente as anotações do Jakarta Validation, tão somente a " +
                    "obrigatoriedade de campos (ex: @NotNull, @NotEmpty, @NotBlank).\n\n" +

                    "Regras para o cadastro de executor [exemplo de lista de tópicos em CommonMark):\n\n" +

                    "- Não é permitido cadastrar dois executores com o mesmo nome.\n" +
                    "- O nome do executor deve identificar a pessoa (se tipo 'Empregado') " +
                    "  ou a razão social (se 'Terceirizado').\n\n")
    @HasAuthority("atend:executor:manter")
    public Uid cadastrar(@Valid @RequestBody CadastrarExecutorParamsV1 params) {
        return serviceV1.cadastrar(params);
    }
}
