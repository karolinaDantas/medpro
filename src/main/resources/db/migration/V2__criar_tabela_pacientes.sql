CREATE TABLE pacientes (
    id BIGINT NOT NULL AUTO_INCREMENT,
    nome VARCHAR(150) NOT NULL,
    email VARCHAR(150) NOT NULL,
    telefone VARCHAR(20),
    cpf VARCHAR(14) NOT NULL,
    data_nascimento DATE,

    logradouro VARCHAR(150),
    bairro VARCHAR(100),
    cep VARCHAR(10),
    cidade VARCHAR(100),
    uf VARCHAR(2),
    numero VARCHAR(20),
    complemento VARCHAR(100),

    PRIMARY KEY (id),
    CONSTRAINT uk_pacientes_email UNIQUE (email),
    CONSTRAINT uk_pacientes_cpf UNIQUE (cpf)
);