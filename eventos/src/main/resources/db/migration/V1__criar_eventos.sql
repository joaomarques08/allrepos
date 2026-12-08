CREATE TABLE eventos (
    id BIGSERIAL PRIMARY KEY,
    nome VARCHAR(255) NOT NULL,
    data_evento TIMESTAMP NOT NULL,
    capacidade INTEGER NOT NULL CHECK (capacidade > 0),
    ativo BOOLEAN NOT NULL
);
