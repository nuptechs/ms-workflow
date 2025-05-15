# Arquétipo Cloudsupport

Este projeto demonstra um exemplo de _backend_ desenvolvido utilizando a arquitetura `Cloudsupport`.

Consulte a documentação <https://cloudsupport.dev>, capítulo Microsserviços.

## Pré-requisitos

1. Java 17 ou superior (para execução local)

1. Docker Engine (para publicação de imagem apenas)

   Recomenda-se a distribuição oficial com motor `dockerd` em vez de `containerd`.
   Kubernetes pode ser desativado.

1. Configurar o Git:

   O Git por padrão converte scripts shell (.sh) de LF para CRLF, o que inviabiliza sua execução.
   Configure o Git conforme:

   ```sh
   git config core.autocrlf false
   ```

## Executando localmente

Certifique-se nas configurações do IntelliJ que o "Maven home path" está selecionado como "Bundled".

Via IntelliJ:

- Na aba `Project - Packages`, clique com botão direito na classe `easynup.workflow.Application`
- Escolha `Run` ou `Debug`.

Via Maven:

```bash
./mvnw spring-boot:run
```

> Para executar via Docker, utilize os comandos `docker-start/stop.sh` constantes na pasta `docker`.

**Testando esta aplicação:**

A documentação OpenAPI dos _endpoints webservice_ está disponível nas URLs do Redoc e Swagger:

- <http://localhost:8282/redoc.html> (clean)
- <http://localhost:8282/swagger-ui>

Um _token_ JWT para teste, com todas as permissões, está disponível no arquivo
`test/resources/jwt/User1.md`.

Para inspecionar o banco de dados:

- Acesse <http://localhost:8282/h2-console>

- Informe *JDBC URL*, *Username* e *Password* conforme arquivo `application-local.properties`.

> Esta aplicação de exemplo utiliza um banco de dados local em memória (H2)

Para testar os _jobs_:

- Descomente as anotações de agendamento `@Scheduled` nas classes com sufixo `Schedule`, ou:

- Utilize a API Java disponível na classe `JobManager`, que pode ser injetada na class `main`, ou:

- Utilize a API _webservice_ disponível via Actuator, por exemplo:

    - Iniciar um Job: <http://localhost:8282/actuator/cloudsupportjobs/start?jobName=Exemplo4&concurrency=4>
    - Listar os Jobs em andamento: <http://localhost:8282/actuator/cloudsupportjobs/running>
    - Parar um Job: <http://localhost:8282/actuator/cloudsupportjobs/stop?instanceUid=Xxxx>
    - Consulte o manual do Cloudsupport para mais opções
  
## Gerando documentação OpenAPI estática

Execute:

```
mvn clean verify
```

- A aplicação será iniciada e encerrada para extração da OpenAPI.
- A OpenAPI estará em `target/openapi/openapi.json`.
- Markdown estará em `target/docs/markdown/*.md`.
- HTML estático estará em `target/site/index.html`.

## Publicando imagem Docker

O _script_ `docker-deploy.sh` faz o _build_ da imagem Docker, em arquitetura x86, e envia a imagem
para o _container registry_. O parâmetro único do _script_ é a URI completa da imagem, no
formato "registry/image:tag".

Exemplo:

```bash
./docker-deploy.sh registry.gitlab.com/bernardo-dias/registry/cloudsupport-archetype-backend:0001
```

Se a compilação for interrompida, por exemplo via Ctrl+C, pode ser necessário limpar os _caches_ caso 
ocorrerem erros aleatórios no próximo build:

```bash
docker builder prune -a -f
docker buildx prune -a -f
```

O _script_ `docker-deploy-ecr.sh` é semelhante ao primeiro, porém adaptado para _push_ para o Amazon ECR.

Exemplo:

```bash
./docker-deploy-ecr.sh 111222333444.dkr.ecr.us-east-1.amazonaws.com/cloudsupport-archetype-backend:0001 ACCESS_KEY "SECRET_KEY" PROFILE
```

> É necessário instalar o [AWS CLI 2](https://docs.aws.amazon.com/cli/latest/userguide/getting-started-install.html)
>
> Os parâmetros adicionais `ACCESS_KEY` e `SECRET_KEY` são as credenciais IAM.
> `PROFILE` é o nome do _profile_ local que será criado para armazenar as credenciais IAM.
>
> A região AWS (ex: us-east-1) considerada na autenticação AWS CLI será extraída da URI.