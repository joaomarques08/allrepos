CREATE TABLE movimentacoes (
    id BIGSERIAL PRIMARY KEY,
    tipo VARCHAR(30) NOT NULL,
    quantidade INTEGER NOT NULL CHECK (quantidade > 0),
    data_movimentacao TIMESTAMP NOT NULL,
    motivo VARCHAR(255) NOT NULL,
    status VARCHAR(30) NOT NULL,
    produto_id BIGINT NOT NULL REFERENCES produtos(id)
);
