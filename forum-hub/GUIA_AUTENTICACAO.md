# 🔐 Guia de Autenticação e Autorização - FórumHub

## 📋 Resumo da Autenticação

A API FórumHub implementa autenticação via **Spring Security** com tokens **JWT** (JSON Web Tokens). Todos os endpoints, exceto login e registro, requerem um token válido.

---

## 🔑 Fluxo de Autenticação

```
1. Usuário registra uma conta (POST /usuarios)
   ↓
2. Usuário faz login (POST /login)
   ↓
3. Servidor retorna um token JWT
   ↓
4. Usuário inclui o token em cada requisição (header Authorization)
   ↓
5. Servidor valida o token e processa a requisição
```

---

## 📝 Endpoints Públicos (Sem Token)

### 1. Registrar Novo Usuário

**Endpoint:** `POST http://localhost:8080/usuarios`

**Headers:**
```
Content-Type: application/json
```

**Body:**
```json
{
  "email": "novo@email.com",
  "nome": "Novo Usuário",
  "senha": "senha123"
}
```

**Validações:**
- Email: Deve ser válido e único
- Nome: 3-100 caracteres
- Senha: Mínimo 6 caracteres

**Resposta Esperada (201 Created):**
```json
{
  "id": 1,
  "email": "novo@email.com",
  "nome": "Novo Usuário",
  "mensagem": "Usuário criado com sucesso"
}
```

**Resposta - Email Duplicado (409 Conflict):**
```json
{
  "mensagem": "Email já cadastrado",
  "status": "ERRO"
}
```

---

### 2. Fazer Login

**Endpoint:** `POST http://localhost:8080/login`

**Headers:**
```
Content-Type: application/json
```

**Body:**
```json
{
  "email": "novo@email.com",
  "senha": "senha123"
}
```

**Resposta Esperada (200 OK):**
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "tipo": "Bearer"
}
```

**Resposta - Credenciais Inválidas (401 Unauthorized):**
```json
{
  "mensagem": "Email ou senha inválidos",
  "status": "ERRO"
}
```

---

## 🔒 Endpoints Protegidos (Requer Token)

Todos os endpoints de tópicos requerem autenticação. Inclua o token no header `Authorization`:

```
Authorization: Bearer <seu_token_jwt>
```

### Com Token Válido

```
GET http://localhost:8080/api/topicos
Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...
```

**Resposta (200 OK):** Lista de tópicos retornada normalmente

### Sem Token

```
GET http://localhost:8080/api/topicos
```

**Resposta (401 Unauthorized):**
```json
{
  "mensagem": "Token JWT inválido ou expirado",
  "status": "ERRO"
}
```

### Com Token Expirado

**Resposta (401 Unauthorized):**
```json
{
  "mensagem": "Token JWT inválido ou expirado",
  "status": "ERRO"
}
```

---

## 🧪 Exemplo Completo de Teste

### Passo 1: Registrar Usuário

```bash
curl -X POST http://localhost:8080/usuarios \
  -H "Content-Type: application/json" \
  -d '{
    "email": "joao@example.com",
    "nome": "João Silva",
    "senha": "senha123"
  }'
```

**Resposta:**
```json
{
  "id": 1,
  "email": "joao@example.com",
  "nome": "João Silva",
  "mensagem": "Usuário criado com sucesso"
}
```

### Passo 2: Fazer Login

```bash
curl -X POST http://localhost:8080/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "joao@example.com",
    "senha": "senha123"
  }'
```

**Resposta:**
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJGw7NydW1IdWIiLCJzdWIiOiJqb2FvQGV4YW1wbGUuY29tIiwiaWQiOjEsIm5vbWUiOiJKb8OjbyBTaWx2YSIsInBlcmZpbCI6IlVTVUFSSU8iLCJleHAiOjE3MDkwNjY0MDB9.signature",
  "tipo": "Bearer"
}
```

### Passo 3: Usar o Token em Requisições Subsequentes

```bash
curl -X POST http://localhost:8080/api/topicos \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9..." \
  -d '{
    "titulo": "Meu Novo Tópico",
    "mensagem": "Descrição do meu tópico aqui",
    "autorId": 1,
    "cursoId": 1
  }'
```

---

## 📊 Estrutura do Token JWT

O token contém as seguintes informações:

```
Header:
{
  "alg": "HS256",
  "typ": "JWT"
}

Payload:
{
  "iss": "FórumHub",           // Emissor
  "sub": "email@example.com",  // Assunto (email)
  "id": 1,                     // ID do usuário
  "nome": "Nome do Usuário",   // Nome completo
  "perfil": "USUARIO",         // Perfil/role
  "exp": 1709066400           // Expiração (timestamp)
}

Signature: HMAC256(header.payload, secret_key)
```

---

## ⏱️ Expiração do Token

- **Tempo de Expiração:** 24 horas (86400000 ms)
- **Quando Expira:** O token expirar a cada 24 horas
- **Ação Necessária:** Fazer login novamente para obter um novo token

---

## 👥 Perfis/Roles

A API suporta 3 perfis diferentes:

| Perfil | Descrição |
|--------|-----------|
| **USUARIO** | Usuário comum (padrão) |
| **ADMIN** | Administrador com permissões totais |
| **MODERADOR** | Moderador com permissões limitadas |

*Nota: Atualmente, todos os usuários registrados começam como USUARIO*

---

## 🔧 Configuração JWT

As configurações estão em `application.properties`:

```properties
# JWT Configuration
jwt.secret=sua-chave-secreta-muito-segura-com-muitos-caracteres-aleatorios-12345678901234567890
jwt.expiration=86400000
```

**⚠️ IMPORTANTE:** Em produção, use uma chave secreta forte e armazene em variáveis de ambiente!

---

## 🐛 Troubleshooting

### Erro: "Token JWT inválido ou expirado"

**Causas:**
1. Token não foi incluído no header
2. Formato do header está incorreto (deve ser `Bearer <token>`)
3. Token expirou
4. Token foi alterado

**Solução:** Faça login novamente para obter um novo token

### Erro: "Email ou senha inválidos"

**Causas:**
1. Email ou senha incorretos
2. Usuário não existe

**Solução:** Verifique as credenciais ou registre um novo usuário

### Erro: "Email já cadastrado"

**Causas:**
1. Este email já foi registrado

**Solução:** Use um email diferente ou faça login se já tem conta

### Password Encoding

A senha é criptografada com BCrypt antes de ser salva no banco de dados. Isso garante segurança mesmo que o banco seja comprometido.

---

## 💡 Boas Práticas

1. **Nunca compartilhe seu token** - É como uma senha
2. **Use HTTPS em produção** - Protege o token em trânsito
3. **Armazene o token com segurança** - No localStorage/sessionStorage do navegador (com cuidado)
4. **Renove tokens periodicamente** - Implemente refresh tokens em produção
5. **Torne a chave secreta forte** - Use caracteres aleatórios e compridos

---

## 📚 Recursos Adicionais

- [JWT.io - Explicação Visual de JWT](https://jwt.io/)
- [Spring Security Documentation](https://spring.io/projects/spring-security)
- [Auth0 JWT Library](https://github.com/auth0/java-jwt)
- [OWASP Authentication Best Practices](https://cheatsheetseries.owasp.org/cheatsheets/Authentication_Cheat_Sheet.html)

---

Pronto para autenticar suas requisições! 🔐
