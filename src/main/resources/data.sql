-- Carga inicial para fins de teste
-- O Spring Boot processa esse arquivo apenas para bancos embarcados e em memória
-- https://docs.spring.io/spring-boot/docs/current/reference/html/howto.html#howto.data-initialization.using-basic-sql-scripts

-- TABELAS PARA ENGINE DE JOBS

CREATE TABLE JobInstance (
    uid BIGINT PRIMARY KEY,
    jobName VARCHAR(255),
    jobParams VARCHAR(255),
    concurrency INT
);

CREATE TABLE JobExecution (
    uid BIGINT PRIMARY KEY,
    jobInstance_uid BIGINT,
    executionStatus VARCHAR(255),
    startDate TIMESTAMP,
    lastRepeatDate TIMESTAMP,
    stopRequestDate TIMESTAMP,
    terminationDate TIMESTAMP,
    repeatCount BIGINT,
    exitStatus VARCHAR(255),
    exitMessage VARCHAR(255),
    errorDetails CLOB,
    FOREIGN KEY (jobInstance_uid) REFERENCES JobInstance(uid)
);

CREATE TABLE JobParam (
    jobInstance_uid BIGINT,
    key VARCHAR(255),
    value VARCHAR(255),
    FOREIGN KEY (jobInstance_uid) REFERENCES JobInstance(uid)
);

CREATE TABLE JobConfigurations (
    jobName VARCHAR(255) PRIMARY KEY,
    configurations VARCHAR(255),
    lastUpdate TIMESTAMP
);

-- EXECUTORES

INSERT INTO Executor (id, uid, nome, tipoExecutor_id)
VALUES (1, 621965493555648, 'José Antonio', 1);

INSERT INTO Executor (id, uid, nome, tipoExecutor_id)
VALUES (2, 621965602972096, 'Maria da Silva', 1);

INSERT INTO Executor (id, uid, nome, tipoExecutor_id, dataInativacao)
VALUES (3, 621965656940992, 'Paulos Santos', 1, DATEADD('SECOND', -40068, CURRENT_TIMESTAMP()));

INSERT INTO Executor (id, uid, nome, tipoExecutor_id)
VALUES (4, 621965728231872, 'Serviços Gerais Ltda', 2);

INSERT INTO Executor (id, uid, nome, tipoExecutor_id)
VALUES (5, 621965756424640, 'Consultoria do Brasil Ltda', 2);

-- ORDENS DE SERVICO

INSERT INTO OrdemServico (protocolo, descricao, email, dataAbertura, situacaoOrdemServico_id)
VALUES ('OS242A466BCEFA0',
        'Realizar a manutenção preventiva e corretiva do equipamento eletrônico',
        'nome.cliente@endereco.com',
        CURRENT_TIMESTAMP(), -- dataAbertura
        1); -- aberta

INSERT INTO OrdemServico (protocolo, descricao, email, dataAbertura, situacaoOrdemServico_id,
                          dataEncaminhamento, executor_id)
VALUES ('OS241A46E05EE40',
        'Realizar a manutenção do jardim, incluindo corte de grama, poda de árvores e arbustos',
        'meuemail@endereco.com',
        DATEADD('SECOND', -2938, CURRENT_TIMESTAMP()), -- dataAbertura
        2, -- andamento
        DATEADD('SECOND', -(2938-812), CURRENT_TIMESTAMP()), -- dataEncaminhamento
        2); -- executor

INSERT INTO OrdemServico (protocolo, descricao, email, dataAbertura, situacaoOrdemServico_id,
                          dataCancelamento, motivoCancelamento_id)
VALUES ('OS239F47179DA50',
        'Configurar a rede de computadores conforme as necessidades do cliente',
        'pessoaresponsavel@endereco.com',
        DATEADD('SECOND', -8694, CURRENT_TIMESTAMP()), -- dataAbertura
        4, -- cancelada
        DATEADD('SECOND', -(8693-2934), CURRENT_TIMESTAMP()), -- dataCancelamento
        2); -- motivoCancelamento

INSERT INTO OrdemServico (protocolo, descricao, email, dataAbertura, situacaoOrdemServico_id,
                          dataEncaminhamento, executor_id, dataExecucao, dataGlosa, observacaoGlosa)
VALUES ('OS239E55009CFA0',
        'Substituir fechadura danificada na entrada secundária',
        'emailorigem@endereco.com',
        DATEADD('SECOND', -16555, CURRENT_TIMESTAMP()), -- dataAbertura
        6, -- glosada
        DATEADD('SECOND', -(16555-2333), CURRENT_TIMESTAMP()), -- dataEncaminhamento
        5,
        DATEADD('SECOND', -(16555-7011), CURRENT_TIMESTAMP()), -- dataExecucao
        DATEADD('SECOND', -(16555-10448), CURRENT_TIMESTAMP()), -- dataGlosa
        'A fechadura continua com problema'); -- observacaoGlosa

INSERT INTO OrdemServico (protocolo, descricao, email, dataAbertura, situacaoOrdemServico_id,
                          dataEncaminhamento, executor_id, dataExecucao, dataAteste)
VALUES ('OS236D49930CE20',
        'Trocar lâmpadas queimadas nos escritórios do prédio',
        'solicitante@endereco.com',
        DATEADD('SECOND', -27693, CURRENT_TIMESTAMP()), -- dataAbertura
        5, -- atestada
        DATEADD('SECOND', -(27693-12012), CURRENT_TIMESTAMP()), -- dataEncaminhamento
        1, -- executor
        DATEADD('SECOND', -(27693-22765), CURRENT_TIMESTAMP()), -- dataExecucao
        DATEADD('SECOND', -(27693-24509), CURRENT_TIMESTAMP())); -- dataAteste

INSERT INTO OrdemServico (protocolo, descricao, email, dataAbertura, situacaoOrdemServico_id,
                          dataEncaminhamento, executor_id, dataExecucao)
VALUES ('OS236A50334CE10',
        'Realizar backup dos dados do servidor principal',
        'meucontato@endereco.com',
        DATEADD('SECOND', -41821, CURRENT_TIMESTAMP()), -- dataAbertura
        3, -- executada
        DATEADD('SECOND', -(41821-22765), CURRENT_TIMESTAMP()), -- dataEncaminhamento
        1, -- executor
        DATEADD('SECOND', -(41821-37448), CURRENT_TIMESTAMP())); -- dataExecucao

INSERT INTO OrdemServico (protocolo, descricao, email, dataAbertura, situacaoOrdemServico_id)
VALUES ('OS235C62134CD90',
        'Revisar sistema de segurança e câmeras de vigilância',
        'empresa.nome@endereco.com',
        DATEADD('SECOND', -89109, CURRENT_TIMESTAMP()), -- dataAbertura
        1); -- aberta

INSERT INTO OrdemServico (protocolo, descricao, email, dataAbertura, situacaoOrdemServico_id)
VALUES ('OS235B78801CC80',
        'Pintar paredes do escritório principal',
        'contato_comercial@endereco.com',
        DATEADD('SECOND', -124492, CURRENT_TIMESTAMP()), -- dataAbertura
        1); -- aberta

INSERT INTO OrdemServico (protocolo, descricao, email, dataAbertura, situacaoOrdemServico_id)
VALUES ('OS235A80017CB50',
        'Reparar vazamento na tubulação de água da cozinha',
        'requisitante.nome@endereco.com',
        DATEADD('SECOND', -214855, CURRENT_TIMESTAMP()), -- dataAbertura
        1); -- aberta

INSERT INTO OrdemServico (protocolo, descricao, email, dataAbertura, situacaoOrdemServico_id)
VALUES ('OS235A46C5B4B40',
        'Atualizar o cadastro do cliente',
        'usuario@endereco.com',
        DATEADD('SECOND', -434892, CURRENT_TIMESTAMP()), -- dataAbertura
        1); -- aberta