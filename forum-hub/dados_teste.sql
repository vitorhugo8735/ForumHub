-- =====================================================
-- SCRIPT DE DADOS DE TESTE - FORUM HUB
-- =====================================================
-- Este script adiciona dados de teste para facilitar testes da API
-- Execute após a aplicação criar as tabelas via Flyway

-- =====================================================
-- 1. CRIAR USUÁRIOS DE TESTE
-- =====================================================
-- NOTA: As senhas abaixo estão como texto plano, mas serão criptografadas
-- via BCrypt quando você usar o endpoint POST /usuarios
-- Use o endpoint de registro: POST /usuarios para criar usuários

-- Exemplos de usuários para testar:
-- Email: admin@forumhub.com | Senha: admin123
-- Email: usuario@forumhub.com | Senha: senha123
-- Email: moderador@forumhub.com | Senha: mod123

-- =====================================================
-- 2. CRIAR CURSOS
-- =====================================================
INSERT INTO cursos (nome, descricao, ativo) VALUES
('Spring Boot 3', 'Desenvolvimento de APIs REST com Spring Boot 3', true),
('Java Avançado', 'Conceitos avançados de Java e JVM', true),
('Banco de Dados', 'Design e otimização de bancos de dados relacionais', true),
('Docker e Kubernetes', 'Containerização e orquestração de aplicações', true),
('React', 'Desenvolvimento frontend com React', true),
('Python', 'Programação Python para iniciantes e avançados', true);

-- =====================================================
-- INSTRUÇÕES DE USO
-- =====================================================
-- 
-- PASSO 1: Criar usuários via API
-- Use Postman/Insomnia para executar:
-- 
-- POST http://localhost:8080/usuarios
-- Body:
-- {
--   "email": "admin@forumhub.com",
--   "nome": "Administrador",
--   "senha": "admin123"
-- }
--
-- Repita para outros usuários...
--
-- PASSO 2: Fazer login para obter token
-- POST http://localhost:8080/login
-- Body:
-- {
--   "email": "admin@forumhub.com",
--   "senha": "admin123"
-- }
--
-- PASSO 3: Usar o token retornado nas requisições
-- Authorization: Bearer <token>
--
-- PASSO 4: Criar tópicos de teste
-- POST http://localhost:8080/api/topicos
-- Authorization: Bearer <token>
-- Body:
-- {
--   "titulo": "Dúvida sobre Spring Boot",
--   "mensagem": "Como implementar validações customizadas?",
--   "autorId": 1,
--   "cursoId": 1
-- }
--
-- =====================================================

-- =====================================================
-- CONSULTAS ÚTEIS PARA VERIFICAÇÃO
-- =====================================================

-- Ver todos os usuários
-- SELECT id, email, nome, perfil, data_criacao FROM usuarios;

-- Ver todos os cursos
-- SELECT * FROM cursos;

-- Ver todos os tópicos
-- SELECT t.id, t.titulo, t.status, u.nome as autor, c.nome as curso, t.data_criacao
-- FROM topicos t
-- JOIN usuarios u ON t.usuario_id = u.id
-- JOIN cursos c ON t.curso_id = c.id
-- ORDER BY t.data_criacao DESC;

-- Ver tópicos por curso
-- SELECT t.*, u.nome as autor 
-- FROM topicos t 
-- JOIN usuarios u ON t.usuario_id = u.id
-- JOIN cursos c ON t.curso_id = c.id
-- WHERE c.nome = 'Spring Boot 3';

-- =====================================================
-- LIMPEZA (USE COM CUIDADO!)
-- =====================================================
-- Para resetar os dados de teste:

-- DELETE FROM topicos;
-- DELETE FROM usuarios;
-- DELETE FROM cursos;

-- Para resetar auto_increment:
-- ALTER TABLE topicos AUTO_INCREMENT = 1;
-- ALTER TABLE usuarios AUTO_INCREMENT = 1;
-- ALTER TABLE cursos AUTO_INCREMENT = 1;

-- =====================================================
