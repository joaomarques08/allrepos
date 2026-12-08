CREATE TABLE quartos (
    id BIGSERIAL PRIMARY KEY,
    numero VARCHAR(255) NOT NULL,
    categoria VARCHAR(255) NOT NULL,
    capacidade INTEGER NOT NULL CHECK (capacidade > 0),
    ativo BOOLEAN NOT NULL
);
