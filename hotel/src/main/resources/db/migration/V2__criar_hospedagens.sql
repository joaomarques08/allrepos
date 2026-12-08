CREATE TABLE hospedagens (
    id BIGSERIAL PRIMARY KEY,
    hospede VARCHAR(255) NOT NULL,
    email_hospede VARCHAR(255) NOT NULL,
    quantidade_hospedes INTEGER NOT NULL CHECK (quantidade_hospedes > 0),
    data_entrada DATE NOT NULL,
    data_saida DATE NOT NULL,
    status VARCHAR(30) NOT NULL,
    quarto_id BIGINT NOT NULL REFERENCES quartos(id)
);
