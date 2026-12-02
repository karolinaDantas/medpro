CREATE TABLE usuarios (
    id BIGINT NOT NULL AUTO_INCREMENT,
    login VARCHAR(150) NOT NULL,
    senha VARCHAR(255) NOT NULL,
    perfil VARCHAR(20) NOT NULL,

    PRIMARY KEY (id),
    CONSTRAINT uk_usuarios_login UNIQUE (login)
);