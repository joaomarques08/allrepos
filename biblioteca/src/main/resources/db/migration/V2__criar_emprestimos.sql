CREATE TABLE emprestimos (
    id BIGSERIAL PRIMARY KEY,
    leitor VARCHAR(255) NOT NULL,
    email_leitor VARCHAR(255) NOT NULL,
    data_emprestimo DATE NOT NULL,
    data_prevista_devolucao DATE NOT NULL,
    status VARCHAR(30) NOT NULL,
    livro_id BIGINT NOT NULL REFERENCES livros(id)
);
