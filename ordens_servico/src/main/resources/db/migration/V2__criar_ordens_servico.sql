CREATE TABLE ordens_servico (
    id BIGSERIAL PRIMARY KEY,
    responsavel VARCHAR(255) NOT NULL,
    descricao VARCHAR(255) NOT NULL,
    data_abertura TIMESTAMP NOT NULL,
    status VARCHAR(30) NOT NULL,
    equipamento_id BIGINT NOT NULL REFERENCES equipamentos(id)
);
