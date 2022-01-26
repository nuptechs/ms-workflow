# Como executar essa aplicação

`./gradlew bootRun` (MacOS, Linux)\
`gradlew bootRun` (Windows)

# Outras tarefas

## Forçar download das dependências

`./gradlew build --refresh-dependencies` (MacOS, Linux)\
`gradlew build --refresh-dependencies` (Windows)

## Listar possíveis tarefas do Gradle

`./gradlew tasks` (MacOS, Linux)\
`gradlew tasks` (Windows)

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