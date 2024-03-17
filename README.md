# Arquétipo Cloudsupport

## Descrição do projeto

Este projeto demonstra um exemplo de _backend_ desenvolvido utilizando a arquitetura `Cloudsupport`.

Consulte a documentação 
em [https://bernardo-dias.gitlab.io](https://bernardo-dias.gitlab.io), capítulo Microsserviços.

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
`config.sh` (Windows)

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
