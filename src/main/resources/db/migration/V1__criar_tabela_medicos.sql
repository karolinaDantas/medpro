CREATE TABLE medicos (
    id BIGINT NOT NULL AUTO_INCREMENT,
    nome VARCHAR(150) NOT NULL,
    email VARCHAR(150) NOT NULL,
    telefone VARCHAR(20),
    crm VARCHAR(30) NOT NULL,
    especialidade VARCHAR(50) NOT NULL,

    logradouro VARCHAR(150),
    bairro VARCHAR(100),
    cep VARCHAR(10),
    cidade VARCHAR(100),
    uf CHAR(2),
    numero VARCHAR(20),
    complemento VARCHAR(100),

    PRIMARY KEY (id),
    CONSTRAINT uk_medicos_email UNIQUE (email),
    CONSTRAINT uk_medicos_crm UNIQUE (crm)
);