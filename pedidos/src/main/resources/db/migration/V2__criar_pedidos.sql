CREATE TABLE pedidos (
    id BIGSERIAL PRIMARY KEY,
    cliente VARCHAR(255) NOT NULL,
    email_cliente VARCHAR(255) NOT NULL,
    quantidade INTEGER NOT NULL CHECK (quantidade > 0),
    data_pedido TIMESTAMP NOT NULL,
    status VARCHAR(30) NOT NULL,
    produto_id BIGINT NOT NULL REFERENCES produtos(id)
);
