# 🧪 Guia de Testes da API FórumHub

Este documento contém exemplos de como testar a API FórumHub usando Postman ou Insomnia.

## 📋 Pré-requisitos

- MySQL rodando e banco `forumhub` criado
- Aplicação Spring Boot iniciada (por padrão em `http://localhost:8080`)
- Postman ou Insomnia instalado

## 🚀 Como Configurar Seu Banco de Dados

Antes de testar, crie alguns dados iniciais no banco:

```sql
-- Criar usuários
INSERT INTO usuarios (email, nome, senha, data_criacao) VALUES
('ana@email.com', 'Ana Silva', 'senha123', NOW()),
('bruno@email.com', 'Bruno Santos', 'senha123', NOW()),
('carlos@email.com', 'Carlos Oliveira', 'senha123', NOW());

-- Criar cursos
INSERT INTO cursos (nome, descricao, ativo) VALUES
('Spring Boot 3', 'Desenvolvimento de APIs com Spring Boot 3', true),
('Java Avançado', 'Conceitos avançados de Java', true),
('Banco de Dados', 'Design e otimização de bancos de dados', true);
```

---

## 📝 Exemplos de Requisições

### 1️⃣ CRIAR um novo tópico (POST)

**Endpoint:** `POST http://localhost:8080/api/topicos`

**Headers:**
```
Content-Type: application/json
```

**Body (JSON):**
```json
{
  "titulo": "Dúvida sobre Spring Security",
  "mensagem": "Como implementar autenticação JWT em Spring Boot?",
  "autorId": 1,
  "cursoId": 1
}
```

**Resposta Esperada (201 Created):**
```json
{
  "id": 1,
  "titulo": "Dúvida sobre Spring Security",
  "mensagem": "Como implementar autenticação JWT em Spring Boot?",
  "dataCriacao": "2024-03-04T10:30:00",
  "dataAtualizacao": null,
  "status": "ABERTO",
  "autorNome": "Ana Silva",
  "cursoNome": "Spring Boot 3"
}
```

---

### 2️⃣ LISTAR todos os tópicos (GET)

**Endpoint:** `GET http://localhost:8080/api/topicos`

**Parâmetros Opcionais:**
- `page=0` - Número da página (padrão: 0)
- `size=10` - Quantidade de itens por página (padrão: 10)
- `nomeCurso=Spring Boot 3` - Filtrar por nome do curso
- `ano=2024` - Filtrar por ano

**Exemplos de URLs:**

```
# Lista padrão (10 primeiros, ordenados por data)
GET http://localhost:8080/api/topicos

# Com paginação
GET http://localhost:8080/api/topicos?page=0&size=5

# Filtrar por curso
GET http://localhost:8080/api/topicos?nomeCurso=Spring Boot 3

# Filtrar por ano
GET http://localhost:8080/api/topicos?ano=2024

# Combinar filtros
GET http://localhost:8080/api/topicos?nomeCurso=Spring Boot 3&ano=2024
```

**Resposta Esperada (200 OK):**
```json
{
  "content": [
    {
      "id": 1,
      "titulo": "Dúvida sobre Spring Security",
      "mensagem": "Como implementar autenticação JWT em Spring Boot?",
      "dataCriacao": "2024-03-04T10:30:00",
      "dataAtualizacao": null,
      "status": "ABERTO",
      "autorNome": "Ana Silva",
      "cursoNome": "Spring Boot 3"
    }
  ],
  "pageable": {
    "size": 10,
    "number": 0,
    "sort": {
      "empty": false,
      "sorted": true,
      "unsorted": false
    }
  },
  "totalElements": 1,
  "totalPages": 1,
  "last": true,
  "first": true,
  "numberOfElements": 1,
  "empty": false
}
```

---

### 3️⃣ OBTER um tópico específico (GET)

**Endpoint:** `GET http://localhost:8080/api/topicos/{id}`

**Exemplo:**
```
GET http://localhost:8080/api/topicos/1
```

**Resposta Esperada (200 OK):**
```json
{
  "id": 1,
  "titulo": "Dúvida sobre Spring Security",
  "mensagem": "Como implementar autenticação JWT em Spring Boot?",
  "dataCriacao": "2024-03-04T10:30:00",
  "dataAtualizacao": null,
  "status": "ABERTO",
  "autorNome": "Ana Silva",
  "cursoNome": "Spring Boot 3"
}
```

**Resposta quando não encontrado (404 Not Found):**
```json
{
  "mensagem": "Tópico com ID 999 não encontrado",
  "status": "ERRO"
}
```

---

### 4️⃣ ATUALIZAR um tópico (PUT)

**Endpoint:** `PUT http://localhost:8080/api/topicos/{id}`

**Exemplo:**
```
PUT http://localhost:8080/api/topicos/1
```

**Headers:**
```
Content-Type: application/json
```

**Body (JSON):**
```json
{
  "titulo": "Dúvida sobre Spring Security - RESOLVIDO",
  "mensagem": "Como implementar autenticação JWT em Spring Boot? Já encontrei a solução!"
}
```

**Resposta Esperada (200 OK):**
```json
{
  "id": 1,
  "titulo": "Dúvida sobre Spring Security - RESOLVIDO",
  "mensagem": "Como implementar autenticação JWT em Spring Boot? Já encontrei a solução!",
  "dataCriacao": "2024-03-04T10:30:00",
  "dataAtualizacao": "2024-03-04T11:45:30",
  "status": "ABERTO",
  "autorNome": "Ana Silva",
  "cursoNome": "Spring Boot 3"
}
```

---

### 5️⃣ DELETAR um tópico (DELETE)

**Endpoint:** `DELETE http://localhost:8080/api/topicos/{id}`

**Exemplo:**
```
DELETE http://localhost:8080/api/topicos/1
```

**Resposta Esperada (204 No Content):**
O servidor retorna vazio com status 204.

**Resposta quando não encontrado (404 Not Found):**
```json
{
  "mensagem": "Tópico com ID 999 não encontrado",
  "status": "ERRO"
}
```

---

## ⚠️ Tratamento de Erros

### Validação - Campo Obrigatório Faltando (400 Bad Request)

**Requisição:**
```json
{
  "titulo": "Teste",
  "autorId": 1,
  "cursoId": 1
  // falta "mensagem"
}
```

**Resposta:**
```json
{
  "mensagem": "Erro de validação",
  "status": "ERRO",
  "campos": {
    "mensagem": "Mensagem é obrigatória"
  }
}
```

### Tópico Duplicado (409 Conflict)

**Requisição:**
```json
{
  "titulo": "Dúvida sobre Spring Security",
  "mensagem": "Como implementar autenticação JWT em Spring Boot?",
  "autorId": 2,
  "cursoId": 2
}
```

**Resposta (quando já existe tópico com mesmo título e mensagem):**
```json
{
  "mensagem": "Já existe um tópico com o mesmo título e mensagem",
  "status": "ERRO"
}
```

### Usuário ou Curso não Encontrado (400 Bad Request)

**Requisição:**
```json
{
  "titulo": "Teste",
  "mensagem": "Mensagem de teste aqui",
  "autorId": 999,
  "cursoId": 1
}
```

**Resposta:**
```json
{
  "mensagem": "Usuário com ID 999 não encontrado",
  "status": "ERRO"
}
```

---

## 📦 Importação em Postman/Insomnia

### Para Postman:
1. Abra Postman
2. Clique em "Import"
3. Cole as requisições acima na aba "Raw Text" ou crie manualmente

### Para Insomnia:
1. Abra Insomnia
2. Crie um novo projeto
3. Crie requisições manualmente usando os exemplos acima

---

## 🛠️ Dicas Úteis

1. **Testar validação de tamanho:**
   - Título mínimo: 5 caracteres
   - Título máximo: 100 caracteres
   - Mensagem mínima: 10 caracteres
   - Mensagem máxima: 500 caracteres

2. **Usar variáveis em Postman:**
   - Crie uma variável `baseUrl` = `http://localhost:8080`
   - Use `{{baseUrl}}/api/topicos` nas requisições

3. **Verificar logs da aplicação:**
   - Abra o console onde a aplicação está rodando
   - Procure por mensagens de erro ou validação

4. **Testar com dados inválidos:**
   - IDs negativos
   - Strings vazias
   - Caracteres especiais
   - Tamanhos fora do permitido

---

## 📚 Recursos Adicionais

- [Documentação Postman](https://learning.postman.com/)
- [Guia Insomnia](https://docs.insomnia.rest/)
- [REST API Best Practices](https://restfulapi.net/)

Bom teste! 🎉
