CREATE TABLE produtos (
    id BIGSERIAL PRIMARY KEY,
    nome VARCHAR(255) NOT NULL,
    descricao VARCHAR(255) NOT NULL,
    estoque INTEGER NOT NULL CHECK (estoque >= 0),
    ativo BOOLEAN NOT NULL
);
