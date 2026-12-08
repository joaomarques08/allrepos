CREATE TABLE matriculas (
    id BIGSERIAL PRIMARY KEY,
    aluno VARCHAR(255) NOT NULL,
    email_aluno VARCHAR(255) NOT NULL,
    data_matricula DATE NOT NULL,
    status VARCHAR(30) NOT NULL,
    curso_id BIGINT NOT NULL REFERENCES cursos(id)
);
