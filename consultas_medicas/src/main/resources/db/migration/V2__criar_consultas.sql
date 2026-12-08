CREATE TABLE consultas (
    id BIGSERIAL PRIMARY KEY,
    paciente VARCHAR(255) NOT NULL,
    email_paciente VARCHAR(255) NOT NULL,
    data_hora_inicio TIMESTAMP NOT NULL,
    data_hora_fim TIMESTAMP NOT NULL,
    motivo VARCHAR(255) NOT NULL,
    status VARCHAR(30) NOT NULL,
    medico_id BIGINT NOT NULL REFERENCES medicos(id)
);
