INSERT INTO usuario (nome, email, senha, perfil, ativo)
VALUES
    ('Administrador', 'admin@campus.com', 'admin', 'ADMIN', TRUE);

INSERT INTO sala (nome, descricao, capacidade, tipo, status)
VALUES
    ('Sala 101', 'Sala de aula convencional', 40, 'SALA', 'DISPONIVEL'),
    ('Laboratório 01', 'Laboratório de informática', 30, 'LABORATORIO', 'DISPONIVEL');

INSERT INTO recurso (nome, descricao, quantidade, sala_id)
VALUES
    ('Projetor', 'Projetor multimídia', 1, 1),
    ('Quadro branco', 'Quadro branco', 1, 1),
    ('Computador', 'Computador para uso acadêmico', 30, 2),
    ('Projetor', 'Projetor multimídia', 1, 2);