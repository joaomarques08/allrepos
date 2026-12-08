CREATE TABLE livros (
    id BIGSERIAL PRIMARY KEY,
    titulo VARCHAR(255) NOT NULL,
    autor VARCHAR(255) NOT NULL,
    exemplares INTEGER NOT NULL CHECK (exemplares > 0),
    ativo BOOLEAN NOT NULL
);
