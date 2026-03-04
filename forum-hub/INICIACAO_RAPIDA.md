# 🚀 Guia de Inicialização Rápida - FórumHub com Autenticação

## 📋 Checklist Pré-Inicialização

Antes de iniciar a aplicação, certifique-se de que:

- [ ] MySQL está rodando
- [ ] Banco de dados `forumhub` foi criado
- [ ] Credenciais no `application.properties` estão corretas
- [ ] Java 17+ está instalado
- [ ] Maven está instalado

---

## 🔧 Passo a Passo para Iniciar

### 1. Criar o Banco de Dados

```sql
CREATE DATABASE forumhub CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

### 2. Configurar Credenciais

Edite `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/forumhub?useSSL=false&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=SUA_SENHA_AQUI

jwt.secret=sua-chave-secreta-muito-segura-com-muitos-caracteres-aleatorios-12345678901234567890
```

**⚠️ Importante:** Troque a chave secreta JWT em produção!

### 3. Instalar Dependências

```bash
cd "demo (1)/demo"
mvn clean install
```

### 4. Executar a Aplicação

```bash
mvn spring-boot:run
```

**Saída esperada:**
```
Started DemoApplication in X.XXX seconds
```

A aplicação estará em: `http://localhost:8080`

---

## 🧪 Testando a Autenticação (Primeira Vez)

### Opção A: Via Postman (Recomendado)

1. **Importar Collection:**
   - Abra Postman
   - `File > Import`
   - Selecione `ForumHub_API_Com_Autenticacao.postman_collection.json`

2. **Criar Variável de Ambiente:**
   - Clique em "Environments"
   - Crie novo ambiente chamado "FórumHub Local"
   - Adicione variável:
     - `token` = (deixe vazio por enquanto)
     - `baseUrl` = `http://localhost:8080`

3. **Executar Sequência:**
   - ✅ **1. Registrar Usuário** → Pasta "Autenticação"
   - ✅ **2. Fazer Login** → Copie o token retornado
   - ✅ **3. Cole o token** na variável `{{token}}`
   - ✅ **4. Criar Tópico** → Pasta "Tópicos (Autenticado)"

### Opção B: Via cURL (Terminal)

```bash
# Passo 1: Registrar usuário
curl -X POST http://localhost:8080/usuarios \
  -H "Content-Type: application/json" \
  -d '{
    "email": "teste@forumhub.com",
    "nome": "Usuário Teste",
    "senha": "senha123"
  }'

# Passo 2: Fazer login (copie o token da resposta)
curl -X POST http://localhost:8080/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "teste@forumhub.com",
    "senha": "senha123"
  }'

# Resposta:
# {
#   "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
#   "tipo": "Bearer"
# }

# Passo 3: Inserir cursos (execute o SQL)
# Veja dados_teste.sql

# Passo 4: Criar tópico (substitua <SEU_TOKEN>)
curl -X POST http://localhost:8080/api/topicos \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer <SEU_TOKEN>" \
  -d '{
    "titulo": "Dúvida sobre Spring Security",
    "mensagem": "Como implementar autenticação JWT em Spring Boot?",
    "autorId": 1,
    "cursoId": 1
  }'

# Passo 5: Listar tópicos
curl -X GET http://localhost:8080/api/topicos \
  -H "Authorization: Bearer <SEU_TOKEN>"
```

---

## 📊 Inserir Dados de Teste

Execute o script SQL para criar cursos:

```bash
mysql -u root -p forumhub < dados_teste.sql
```

Ou execute manualmente no MySQL:

```sql
USE forumhub;

INSERT INTO cursos (nome, descricao, ativo) VALUES
('Spring Boot 3', 'Desenvolvimento de APIs REST com Spring Boot 3', true),
('Java Avançado', 'Conceitos avançados de Java', true),
('Banco de Dados', 'Design e otimização de bancos de dados', true);
```

---

## ✅ Verificações de Funcionamento

### 1. Aplicação Iniciou Corretamente?

```bash
# Deve retornar 401 Unauthorized (porque precisa de token)
curl http://localhost:8080/api/topicos
```

**Resposta esperada:**
```json
{
  "mensagem": "Token JWT inválido ou expirado",
  "status": "ERRO"
}
```

✅ **Bom!** Significa que a segurança está funcionando.

### 2. Registro de Usuário Funciona?

```bash
curl -X POST http://localhost:8080/usuarios \
  -H "Content-Type: application/json" \
  -d '{
    "email": "novo@email.com",
    "nome": "Novo Usuario",
    "senha": "senha123"
  }'
```

**Resposta esperada:**
```json
{
  "id": 1,
  "email": "novo@email.com",
  "nome": "Novo Usuario",
  "mensagem": "Usuário criado com sucesso"
}
```

✅ **Sucesso!**

### 3. Login Funciona?

```bash
curl -X POST http://localhost:8080/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "novo@email.com",
    "senha": "senha123"
  }'
```

**Resposta esperada:**
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "tipo": "Bearer"
}
```

✅ **Perfeito!** Copie esse token para usar nas próximas requisições.

### 4. Endpoints Protegidos Funcionam?

```bash
# Substitua <TOKEN> pelo token obtido no login
curl -X GET http://localhost:8080/api/topicos \
  -H "Authorization: Bearer <TOKEN>"
```

**Resposta esperada:**
```json
{
  "content": [],
  "pageable": { ... },
  "totalElements": 0,
  ...
}
```

✅ **Funcionando!** Lista vazia é normal se ainda não criou tópicos.

---

## 🐛 Problemas Comuns

### ❌ "Connection refused"

**Problema:** MySQL não está rodando

**Solução:**
```bash
# Linux/Mac
sudo service mysql start

# Windows
net start mysql
```

### ❌ "Access denied for user"

**Problema:** Credenciais incorretas em `application.properties`

**Solução:** Verifique usuário e senha do MySQL

### ❌ "Table 'forumhub.usuarios' doesn't exist"

**Problema:** Flyway não executou as migrations

**Solução:**
1. Pare a aplicação
2. Verifique se os arquivos `.sql` estão em `src/main/resources/db/migration/`
3. Reinicie a aplicação

### ❌ "Token JWT inválido ou expirado"

**Problema:** Token expirou ou está incorreto

**Solução:**
1. Faça login novamente para obter novo token
2. Verifique se copiou o token completo
3. Certifique-se de incluir "Bearer " antes do token

### ❌ "Email já cadastrado"

**Problema:** Tentando registrar email duplicado

**Solução:** Use um email diferente ou faça login se já tem conta

---

## 🎯 Próximos Passos

Agora que a autenticação está funcionando:

1. ✅ **Criar vários usuários** para testar
2. ✅ **Inserir cursos** usando o SQL
3. ✅ **Criar tópicos** via API
4. ✅ **Testar filtros** (por curso, por ano)
5. ✅ **Testar atualização** de tópicos
6. ✅ **Testar deleção** de tópicos
7. ✅ **Testar validações** (campos vazios, tamanhos)
8. ✅ **Testar duplicação** (mesmo título + mensagem)

---

## 📚 Documentação de Referência

- [GUIA_AUTENTICACAO.md](GUIA_AUTENTICACAO.md) - Guia completo de autenticação
- [GUIA_TESTES_API.md](GUIA_TESTES_API.md) - Todos os exemplos de requisições
- [README.md](README.md) - Documentação completa do projeto

---

## 💡 Dicas de Produtividade

### No Postman:
1. **Use Variáveis:** Crie `{{token}}` e `{{baseUrl}}`
2. **Collection Runner:** Execute todas as requisições de uma vez
3. **Pre-request Scripts:** Automatize obtenção de tokens

### No VSCode/IntelliJ:
1. **REST Client Extension:** Teste APIs sem sair do editor
2. **Thunder Client:** Alternativa leve ao Postman

### Debugging:
1. **Ative logs SQL:** `spring.jpa.show-sql=true`
2. **Logs de segurança:** `logging.level.org.springframework.security=DEBUG`

---

**Pronto para desenvolver! 🚀**

Se tiver dúvidas, consulte os guias ou abra uma issue no repositório.
