CREATE DATABASE IF NOT EXISTS circulo_mobile;
USE circulo_mobile;

CREATE TABLE IF NOT EXISTS publicacao (
    id              BIGINT AUTO_INCREMENT PRIMARY KEY,
    titulo          VARCHAR(100)  NOT NULL,
    autora          VARCHAR(80),
    anonima         BOOLEAN       NOT NULL DEFAULT FALSE,
    categoria       VARCHAR(30)   NOT NULL,
    status          VARCHAR(20)   NOT NULL,
    conteudo        VARCHAR(2000) NOT NULL,
    data_publicacao DATETIME      NOT NULL,
    tags            VARCHAR(150)
);

INSERT INTO publicacao (titulo, autora, anonima, categoria, status, conteudo, tags, data_publicacao) VALUES
('Minha rotina de autocuidado', 'Ana', FALSE, 'AUTOCUIDADO', 'PUBLICADA',
 'Reservo quinze minutos por dia só para mim e isso mudou minha semana.',
 'autocuidado, rotina', '2026-11-20 09:15:00'),
('Primeiros meses da maternidade', NULL, TRUE, 'MATERNIDADE', 'PUBLICADA',
 'Os primeiros meses foram difíceis, e ter com quem conversar fez toda a diferença.',
 'maternidade, rede de apoio', '2026-11-24 21:05:00');