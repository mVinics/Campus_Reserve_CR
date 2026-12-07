CREATE TABLE reserva (
    id BIGSERIAL PRIMARY KEY,
    usuario_id BIGINT NOT NULL,
    sala_id BIGINT NOT NULL,
    inicio TIMESTAMP NOT NULL,
    fim TIMESTAMP NOT NULL,
    quantidade_participantes INTEGER NOT NULL,
    justificativa VARCHAR(500),
    status VARCHAR(30) NOT NULL,

    CONSTRAINT fk_reserva_usuario
     FOREIGN KEY (usuario_id)
         REFERENCES usuario(id),

    CONSTRAINT fk_reserva_sala
     FOREIGN KEY (sala_id)
         REFERENCES sala(id),

    CONSTRAINT ck_reserva_periodo
     CHECK (fim > inicio),

    CONSTRAINT ck_reserva_quantidade_participantes
     CHECK (quantidade_participantes > 0)
);