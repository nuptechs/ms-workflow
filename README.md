# Arquétipo Cloudsupport

## Descrição do projeto

Este projeto demonstra um exemplo de *backend* desenvolvido utilizando a arquitetura `Cloudsupport`. 

Destaques:

- `Spring Boot`, como alicerce da arquitetura
- `Swagger`, para documentação dos endpoints webservice
- `Lombok`, que reduz código de classes POJO, DTOs e Entidades persistentes
- `Auditoria` básica, via `Spring JPA Auditing`
- `OAuth2/OIDC`, provido pela nova *stack* Spring Security
- `Active Record`, *pattern* oferecido pelo `Cloudsupport`, para acesso simplificado às operações de persistência
- `Package by Feature`, *pattern* oferecido pelo `Cloudsupport` para a camada de serviços, que permite um código com 
  melhor legibilidade, mais encapsulado, sem referências cíclicas e organizado por funcionalidades, tão próximas 
  possíveis de Funções Transacionais (FT) nos termos da APF (Análise de Pontos de Função)
- `Mapeamento automático de endpoints` webservice, oferecido por anotação do `Cloudsupport`, para alta produtividade e
  padronização, sem supressão de qualquer recurso do Spring MVC
- `Versionamento de API` webservice, via convenções do `Cloudsupport`
- `Rastreamento de falhas`, via tratamento padronizado pelo `Cloudsupport` de exceções não tratadas, com geração
  de código de rastreamento e não exposição de dados sensíveis para o *frontend*
- `Motor de jobs` *lightweight* oferecido pelo `Cloudsupport`, inspirado no Spring Batch e padrões Java, para implementação
  de rotinas *background*, com suporte a vários modelos de execução - Iterativo, Produtor-Consumidor finito e contínuo 
  (para filas de alta performance) -, persistência de status em banco dade dados, monitoramento, controle de interrupção 
  e de falhas, dentre outros recursos
- Geração aprimorada da documentação `OpenAPI/Swagger`, com reconhecimento automático das convenções da arquitetura,
  incluindo versionamento de API
- `Logging` enriquecido pelo `Cloudsupport` com dados de ambiente (`build-info.properties`) para incluir versão do 
  microsserviço nos logs
- Suporte a `HA (High Availability)` em ambiente Kuberentes provido por endpoints do `Cloudsupport`, via Actuator,
  que implementam *probes* para o ciclo de *rollout* do K8s
- `Observabilidade`, com exposição de métricas via `Prometheus`

A arquitetura `Cloudsupport` tem como premissas:

- Prover `durabilidade` e `segurança` nas aplicações desenvolvidas, através da adoção de tecnologias maduras e padrões de mercado.
- Prover `manutenibilidade` por meio da escolha de ferramentas para as quais se tem maior facilidade de obtenção de recursos de pessoal.
- Prover `alta produtividade`, através da disponibilização de biblioteca que proverá as configurações comuns às aplicações, 
  além da definição de padrões e do fornecimento de componentes que permitirão um código-fonte mais enxuto.
- Permitir `alta disponibilidade` com `zero downtime` durante a atualização de versões da aplicação.
- Permitir `escalabilidade` através da integração com Kubernetes e adoção de *patterns* relacionados à abordagem de desenvolvimento por microsserviços.
- `Reduzir custo` com licenças atráves da utilização tecnologias livres.

Consulte a documentação do `Clodusupport` em [https://bernardo-dias.gitlab.io](https://bernardo-dias.gitlab.io).

## Como executar essa aplicação

### Via IntelliJ

Na aba `Project - Packages`, clique com botão direito na classe `Application` e escolha `Run` ou `Debug`.

### Via Maven

Execute na raiz do projeto:

```bash
./mvnw spring-boot:run
```

### Via Docker

Gere a imagem, executando os comandos abaixo na raiz do projeto:

 ```bash
 ./mvnw clean package
 docker build -t bernardo-dias/arquetipo-service:latest .
 ```

Execute a imagem:

 ```bash
 docker run -d -p 8080:8080 --name arquetipo-service bernardo-dias/arquetipo-service:latest
 ```

Comandos úteis:

* `docker stats arquetipo-service` (obtém estatísticas do container)
* `docker logs -f arquetipo-service` (exibe _stdout_ da aplicação)
* `docker exec -it arquetipo-service /bin/bash` (acessa o container)
* `docker stop arquetipo-service && docker rm arquetipo-service` (apaga o container)

## Testando essa aplicação

### Banco de dados

Esta aplicação utiliza um banco de dados local em memória (H2) padrão do Spring Boot mantido 
automaticamente pelo Hibernate. Para inspecionar a estrutura e dados, acesse:

[http://localhost:8080/h2-console](http://localhost:8080/h2-console)

Informe *JDBC URL*, *Username* e *Password* conforme arquivo `application-local.properties`.

### Endpoints REST

A documentação dos endpoints REST está disponível na URL do Swagger:

[http://localhost:8080/swagger-ui](http://localhost:8080/swagger-ui)

## Outras tarefas

### Inspecionar módulos Java

`jdeps -s -R --class-path 'BOOT-INF/lib/*' --multi-release 17 target/arquetipo-service-0000.jar`

Quando via IDE, selecione a classe main (`Application`) e escolha "Run (as Java)" ou "Debug".

### Estender os comandos do Git

`./config` (MacOS, Linux)\
`config` (Windows)

Comandos adicionados:

- `git revert`: Volta o código-fonte para o _commit_ anterior.
- `git uncommit`: Cancela o último _commit_, porém mantém os arquivos alterados e 
  a _stage area_. Útil quando se deseja fazer novas alterações no código-fonte e 
  regerar o _commit_.
- `git unstage`: Cancela o último _commit_ e limpa a _stage area_, mantendo os 
  arquivos alterados. Útil quando se deseja especificar quais alterações entrarão 
  no _commit_.
- `git rlog`: Imprime o log seguindo o percurso raiz dos _merges_. Ou seja, quando 
  existe um _merge_, o `rlog` exibe apenas o _commit_ aplicado no _branch_, sem 
  exibir o histórico de _commits_ do _branch_ que foi reintegrado. Útil para
  visualizar as alterações no _branch_ principal (`stable`).
- `git prunetags`: Remove as tags locais que não existem no repositório remoto. 
