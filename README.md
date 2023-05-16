# Como executar essa aplicação

## Via IntelliJ

1. Na aba `Project - Packages`, clique com botão direito na classe `Application` e escolha `Run` ou `Debug`.

## Via Maven

1. Execute na raiz do projeto:

    - `./mvnw spring-boot:run` (MacOS, Linux)
    - `mvnw spring-boot:run` (Windows)

## Via Docker

1. Gere a imagem, executando os comandos abaixo na raiz do projeto:

    - `./mvnw clean package` (ou `mvnw clean package` no Windows)
    - `docker build -t bernardo-dias/arquetipo-service:latest .`

1. Execute a imagem:

    - `docker run -d -p 8080:8080 --name arquetipo-service bernardo-dias/arquetipo-service:latest`

1. Outros comandos úteis:

    - `docker stats arquetipo-service` (obtém estatísticas do container)
    - `docker logs -f arquetipo-service` (exibe _stdout_ da aplicação)
    - `docker exec -it arquetipo-service /bin/bash` (acessa o container)
    - `docker stop arquetipo-service && docker rm arquetipo-service` (apaga o container)

# Outras tarefas

## Inspecionar módulos Java

`jdeps -s -R --class-path 'BOOT-INF/lib/*' --multi-release 17 target/arquetipo-service-0000.jar`

Quando via IDE, selecione a classe main (`Application`) e escolha "Run (as Java)" ou "Debug".

## Estender os comandos do Git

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
