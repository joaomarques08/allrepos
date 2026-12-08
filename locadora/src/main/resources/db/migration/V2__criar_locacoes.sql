CREATE TABLE locacoes (
    id BIGSERIAL PRIMARY KEY,
    cliente VARCHAR(255) NOT NULL,
    email_cliente VARCHAR(255) NOT NULL,
    data_inicio DATE NOT NULL,
    data_fim DATE NOT NULL,
    status VARCHAR(30) NOT NULL,
    veiculo_id BIGINT NOT NULL REFERENCES veiculos(id)
);
