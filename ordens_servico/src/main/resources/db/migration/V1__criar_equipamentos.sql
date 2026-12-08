CREATE TABLE equipamentos (
    id BIGSERIAL PRIMARY KEY,
    nome VARCHAR(255) NOT NULL,
    localizacao VARCHAR(255) NOT NULL,
    ativo BOOLEAN NOT NULL
);
