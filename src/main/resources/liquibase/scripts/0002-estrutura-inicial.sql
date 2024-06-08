CREATE TABLE SituacaoOrdemServico (
    id INT PRIMARY KEY,
    descricao VARCHAR(255)
);

CREATE TABLE TipoExecutor (
    id INT PRIMARY KEY,
    descricao VARCHAR(255)
);

CREATE TABLE MotivoCancelamento (
    id INT PRIMARY KEY,
    descricao VARCHAR(255)
);

CREATE TABLE Executor (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    createdBy VARCHAR(255),
    createdDate TIMESTAMP,
    lastModifiedBy VARCHAR(255),
    lastModifiedDate TIMESTAMP,
    uid BIGINT UNIQUE,
    nome VARCHAR(255),
    dataInativacao TIMESTAMP,
    tipoExecutor_id INT,
    FOREIGN KEY (tipoExecutor_id) REFERENCES TipoExecutor(id)
);

CREATE TABLE OrdemServico (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    createdBy VARCHAR(255),
    createdDate TIMESTAMP,
    lastModifiedBy VARCHAR(255),
    lastModifiedDate TIMESTAMP,
    protocolo VARCHAR(255) UNIQUE,
    descricao VARCHAR(255),
    email VARCHAR(255),
    dataAbertura TIMESTAMP,
    dataEncaminhamento TIMESTAMP,
    dataExecucao TIMESTAMP,
    dataCancelamento TIMESTAMP,
    dataAteste TIMESTAMP,
    dataGlosa TIMESTAMP,
    observacaoEncaminhamento VARCHAR(255),
    observacaoGlosa VARCHAR(255),
    observacaoAteste VARCHAR(255),
    executor_id BIGINT,
    motivoCancelamento_id INT,
    situacaoOrdemServico_id INT,
    FOREIGN KEY (executor_id) REFERENCES Executor(id),
    FOREIGN KEY (motivoCancelamento_id) REFERENCES MotivoCancelamento(id),
    FOREIGN KEY (situacaoOrdemServico_id) REFERENCES SituacaoOrdemServico(id)
);

INSERT INTO SituacaoOrdemServico (id, descricao) VALUES (1, 'Aberta');
INSERT INTO SituacaoOrdemServico (id, descricao) VALUES (2, 'Em Andamento');
INSERT INTO SituacaoOrdemServico (id, descricao) VALUES (3, 'Executada');
INSERT INTO SituacaoOrdemServico (id, descricao) VALUES (4, 'Cancelada');
INSERT INTO SituacaoOrdemServico (id, descricao) VALUES (5, 'Atestada');
INSERT INTO SituacaoOrdemServico (id, descricao) VALUES (6, 'Glosada');

INSERT INTO TipoExecutor (id, descricao) VALUES (1, 'Empregado');
INSERT INTO TipoExecutor (id, descricao) VALUES (2, 'Terceirizado');

INSERT INTO MotivoCancelamento (id, descricao) VALUES (1, 'Duplicidade');
INSERT INTO MotivoCancelamento (id, descricao) VALUES (2, 'Desistência do cliente');
INSERT INTO MotivoCancelamento (id, descricao) VALUES (3, 'Indisponibilidade de recursos');
INSERT INTO MotivoCancelamento (id, descricao) VALUES (4, 'Alteração de requisitos');
