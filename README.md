# Arquétipo Cloudsupport

Este projeto demonstra um exemplo de _backend_ desenvolvido utilizando a arquitetura `Cloudsupport`.

Consulte a documentação <https://bernardo-dias.gitlab.io>, capítulo Microsserviços.

## Como executar a aplicação

Via IntelliJ:

- Na aba `Project - Packages`, clique com botão direito na classe `Application`
- Escolha `Run` ou `Debug`.

Via Maven:

```bash
./mvnw spring-boot:run
```

## Como utilizar a aplicação

A documentação dos _endpoints_ REST está disponível na URL do Swagger:

- <http://localhost:8080/swagger-ui>

Para inspecionar o banco de dados:

- Acesse <http://localhost:8080/h2-console>

- Informe *JDBC URL*, *Username* e *Password* conforme arquivo `application-local.properties`.

> Esta aplicação de exemplo utiliza um banco de dados local em memória (H2)