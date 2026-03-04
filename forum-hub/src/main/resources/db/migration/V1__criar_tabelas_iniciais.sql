-- Criar tabela de usuários
CREATE TABLE usuarios (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    email VARCHAR(100) NOT NULL UNIQUE,
    nome VARCHAR(100) NOT NULL,
    senha VARCHAR(255) NOT NULL,
    data_criacao DATETIME NOT NULL,
    INDEX idx_email (email)
);

-- Criar tabela de cursos
CREATE TABLE cursos (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL UNIQUE,
    descricao VARCHAR(255),
    ativo BOOLEAN NOT NULL DEFAULT true,
    INDEX idx_nome (nome)
);

-- Criar tabela de tópicos
CREATE TABLE topicos (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    titulo VARCHAR(100) NOT NULL,
    mensagem VARCHAR(500) NOT NULL,
    data_criacao DATETIME NOT NULL,
    data_atualizacao DATETIME,
    status VARCHAR(20) NOT NULL DEFAULT 'ABERTO',
    usuario_id BIGINT NOT NULL,
    curso_id BIGINT NOT NULL,
    FOREIGN KEY (usuario_id) REFERENCES usuarios(id) ON DELETE CASCADE,
    FOREIGN KEY (curso_id) REFERENCES cursos(id) ON DELETE CASCADE,
    UNIQUE KEY uq_titulo_mensagem (titulo, mensagem),
    INDEX idx_usuario (usuario_id),
    INDEX idx_curso (curso_id),
    INDEX idx_status (status),
    INDEX idx_data_criacao (data_criacao)
);
