CREATE TABLE recurso (
    id BIGSERIAL PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    descricao VARCHAR(255),
    quantidade INTEGER NOT NULL DEFAULT 1,
    sala_id BIGINT NOT NULL,

    CONSTRAINT fk_recurso_sala
     FOREIGN KEY (sala_id)
         REFERENCES sala(id)
);