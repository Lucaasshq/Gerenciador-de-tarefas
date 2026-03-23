INSERT INTO responsavel (nome, data_nascimento, data_cadastro) VALUES ('Lucas Henrique', '2004-01-26','2016-05-02' );
INSERT INTO responsavel (nome, data_nascimento, data_cadastro) VALUES ('Bruno', '2002-05-24','2011-01-02' );
INSERT INTO responsavel (nome, data_nascimento, data_cadastro) VALUES ('Eduardo', '2005-04-12','2018-02-15' );
INSERT INTO responsavel (nome, data_nascimento, data_cadastro) VALUES ('Pedro', '2005-06-15','2018-09-16' );
INSERT INTO responsavel (nome, data_nascimento, data_cadastro) VALUES ('Wagner', '1999-08-13','2021-07-18' );
INSERT INTO responsavel (nome, data_nascimento, data_cadastro) VALUES ('Vinicius', '1999-05-18','2021-02-17' );
INSERT INTO responsavel (nome, data_nascimento, data_cadastro) VALUES ('Vinicius', '2001-05-18','2022-03-19' );

INSERT INTO tarefa (titulo, descricao, responsavel_id, prioridade, status) VALUES
    ('Workshop Spring', 'Ensinar o básico de Spring', 1, 'ALTA', 'EM_ANDAMENTO');
INSERT INTO tarefa (titulo, descricao, responsavel_id, prioridade, status) VALUES
                                                                               ('Configurar Banco', 'Instalar e configurar o PostgreSQL', 1, 'ALTA', 'CONCLUIDA'),
                                                                               ('Criar Entidades', 'Mapear classes JPA para o projeto', 2, 'MEDIA', 'EM_ANDAMENTO'),
                                                                               ('Testes Unitários', 'Escrever testes para o service de tarefas', 3, 'BAIXA', 'EM_ANDAMENTO'),
                                                                               ('Reunião de Alinhamento', 'Discutir prazos com a equipe de dev', 4, 'MEDIA', 'CANCELADA'),
                                                                               ('Deploy Produção', 'Subir a primeira versão para a nuvem', 5, 'ALTA', 'EM_ANDAMENTO');