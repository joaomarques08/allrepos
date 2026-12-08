CREATE TABLE estadias (
    id BIGSERIAL PRIMARY KEY,
    placa VARCHAR(255) NOT NULL,
    responsavel VARCHAR(255) NOT NULL,
    data_hora_entrada TIMESTAMP NOT NULL,
    data_hora_saida TIMESTAMP NOT NULL,
    status VARCHAR(30) NOT NULL,
    vaga_id BIGINT NOT NULL REFERENCES vagas(id)
);
