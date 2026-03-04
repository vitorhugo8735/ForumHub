-- Adicionar coluna perfil na tabela usuarios
ALTER TABLE usuarios ADD COLUMN perfil VARCHAR(20) NOT NULL DEFAULT 'USUARIO';
