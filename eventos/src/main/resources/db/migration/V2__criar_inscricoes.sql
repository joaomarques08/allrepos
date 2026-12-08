CREATE TABLE inscricoes (
    id BIGSERIAL PRIMARY KEY,
    participante VARCHAR(255) NOT NULL,
    email_participante VARCHAR(255) NOT NULL,
    quantidade INTEGER NOT NULL CHECK (quantidade > 0),
    status VARCHAR(30) NOT NULL,
    evento_id BIGINT NOT NULL REFERENCES eventos(id)
);
