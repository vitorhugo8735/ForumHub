<div align="center">

# 🎓 FórumHub API

### API REST para Gerenciamento de Fórum de Discussões

---

[📖 Sobre](#-sobre-o-projeto) •
[✨ Funcionalidades](#-funcionalidades) •
[🚀 Tecnologias](#-tecnologias) •
[📋 Pré-requisitos](#-pré-requisitos) •
[⚙️ Instalação](#️-instalação) •
[🔐 Autenticação](#-autenticação) •
[📡 Endpoints](#-endpoints-da-api) •
[🧪 Testes](#-como-testar) •
[📂 Estrutura](#-estrutura-do-projeto) •
[🔧 Configuração](#-configuração-avançada) •
[⚠️ Problemas](#️-solução-de-problemas) •
[📚 Documentação](#-documentação-adicional) •
[🎯 Roadmap](#-roadmap) •
[🤝 Contribuir](#-como-contribuir) •
[🙏 Agradecimentos](#-agradecimentos)

---

</div>

## 📖 Sobre o Projeto

**FórumHub** é uma API REST desenvolvida como parte do desafio do programa **Oracle Next Education (ONE)** em parceria com a **Alura**. O projeto simula o backend de um fórum de discussões, similar aos fóruns de cursos online, permitindo que usuários criem tópicos de dúvidas, visualizem discussões existentes, atualizem e removam conteúdo.

Este projeto foi construído seguindo as **melhores práticas de desenvolvimento** com Spring Boot, implementando:

- 🔒 **Autenticação e Autorização** com Spring Security e JWT
- 🗄️ **Persistência de Dados** com JPA/Hibernate e MySQL
- 📊 **Migrations de Banco** automatizadas com Flyway
- ✅ **Validações de Negócio** robustas
- 🎯 **API RESTful** seguindo convenções HTTP
- 📄 **Paginação e Filtros** avançados
- 🛡️ **Tratamento de Exceções** centralizado
- 🔐 **Criptografia de Senhas** com BCrypt

### 🎯 Desafio Proposto

O desafio consiste em criar uma API REST com as seguintes funcionalidades:

1. **CRUD Completo** de tópicos de discussão
2. **Autenticação de Usuários** com tokens JWT
3. **Validações de Negócio** (evitar duplicação, campos obrigatórios)
4. **Relacionamentos** entre entidades (Usuário, Tópico, Curso)
5. **Segurança** em todos os endpoints (exceto login/registro)
6. **Boas Práticas** de desenvolvimento e arquitetura

---

## ✨ Funcionalidades

### 🔓 Funcionalidades Públicas (Sem Autenticação)

- ✅ Registro de novos usuários
- ✅ Login e geração de token JWT

### 🔒 Funcionalidades Protegidas (Requer Autenticação)

- ✅ **Criar** novos tópicos de discussão
- ✅ **Listar** todos os tópicos (com paginação)
- ✅ **Filtrar** tópicos por curso ou ano
- ✅ **Visualizar** detalhes de um tópico específico
- ✅ **Atualizar** informações de tópicos
- ✅ **Deletar** tópicos

### 🛡️ Segurança e Validações

- ✅ Autenticação via JWT (JSON Web Token)
- ✅ Criptografia de senhas com BCrypt
- ✅ Validação de campos obrigatórios
- ✅ Prevenção de tópicos duplicados
- ✅ Validação de tamanho de campos
- ✅ Tratamento centralizado de erros
- ✅ Perfis de usuário (USUARIO, ADMIN, MODERADOR)

---

---

## 🚀 Tecnologias

Este projeto foi desenvolvido com as seguintes tecnologias e ferramentas:

### Backend
- **[Java 17+](https://www.oracle.com/java/)** - Linguagem de programação
- **[Spring Boot 4.0.3](https://spring.io/projects/spring-boot)** - Framework principal
- **[Spring Security](https://spring.io/projects/spring-security)** - Autenticação e autorização
- **[Spring Data JPA](https://spring.io/projects/spring-data-jpa)** - Persistência de dados
- **[Hibernate](https://hibernate.org/)** - ORM (Object-Relational Mapping)

### Segurança
- **[JWT (JSON Web Token)](https://jwt.io/)** - Tokens de autenticação
- **[Auth0 Java-JWT 4.4.0](https://github.com/auth0/java-jwt)** - Biblioteca JWT
- **BCrypt** - Criptografia de senhas

### Banco de Dados
- **[MySQL 8.0+](https://www.mysql.com/)** - Sistema de gerenciamento de banco de dados
- **[Flyway](https://flywaydb.org/)** - Controle de versão e migrations do banco

### Ferramentas e Bibliotecas
- **[Maven](https://maven.apache.org/)** - Gerenciamento de dependências
- **[Lombok](https://projectlombok.org/)** - Redução de código boilerplate
- **[Bean Validation](https://beanvalidation.org/)** - Validação de dados
- **[Postman](https://www.postman.com/)** - Testes de API (collection incluída)

### Padrões e Arquitetura
- 🏗️ **Arquitetura em Camadas** (Controller → Service → Repository)
- 🎯 **DTOs** (Data Transfer Objects) para entrada/saída
- 🛡️ **Exception Handling** centralizado
- 📦 **Design Patterns**: Builder, Repository, Service Layer
- ✅ **RESTful API** seguindo convenções HTTP

---

## 📋 Pré-requisitos

Antes de começar, você vai precisar ter instalado em sua máquina:

```bash
☕ Java JDK 17 ou superior
🗄️ MySQL 8.0 ou superior
🔧 Maven 3.6 ou superior (ou use o Maven Wrapper incluído)
📝 Git (para clonar o repositório)
```

**Recomendado:**
- IDE: IntelliJ IDEA, Eclipse ou VS Code com Extension Pack for Java
- Cliente REST: Postman ou Insomnia
- Cliente MySQL: MySQL Workbench ou DBeaver

---

## ⚙️ Instalação

### 1️⃣ Clone o Repositório

```bash
git clone https://github.com/seu-usuario/forum-hub-api.git
cd forum-hub-api
```

### 2️⃣ Configure o Banco de Dados

Crie o banco de dados no MySQL:

```sql
CREATE DATABASE forumhub CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

### 3️⃣ Configure as Variáveis de Ambiente

Edite o arquivo `src/main/resources/application.properties`:

```properties
# Database
spring.datasource.url=jdbc:mysql://localhost:3306/forumhub?useSSL=false&serverTimezone=UTC
spring.datasource.username=seu_usuario
spring.datasource.password=sua_senha

# JWT (⚠️ IMPORTANTE: Troque em produção!)
jwt.secret=sua-chave-secreta-super-segura-com-no-minimo-256-bits
jwt.expiration=86400000
```

**⚠️ Segurança:** Em produção, use variáveis de ambiente ao invés de hardcode:

```properties
spring.datasource.username=${DB_USERNAME}
spring.datasource.password=${DB_PASSWORD}
jwt.secret=${JWT_SECRET}
```

### 4️⃣ Instale as Dependências

Com Maven:
```bash
mvn clean install
```

Ou com Maven Wrapper (incluído no projeto):
```bash
./mvnw clean install  # Linux/Mac
mvnw.cmd clean install  # Windows
```

### 5️⃣ Execute as Migrations

O Flyway executará automaticamente as migrations na primeira inicialização. Os arquivos SQL estão em:
```
src/main/resources/db/migration/
├── V1__criar_tabelas_iniciais.sql
└── V2__adicionar_perfil_usuarios.sql
```

### 6️⃣ Inicie a Aplicação

```bash
mvn spring-boot:run
```

Ou:
```bash
./mvnw spring-boot:run  # Linux/Mac
mvnw.cmd spring-boot:run  # Windows
```

A aplicação estará disponível em: **http://localhost:8080**

### 7️⃣ (Opcional) Insira Dados de Teste

Execute o script SQL incluído:

```bash
mysql -u root -p forumhub < dados_teste.sql
```

Ou importe manualmente via MySQL Workbench.

---

## 🔐 Autenticação

A API usa **JWT (JSON Web Tokens)** para autenticação. Veja o fluxo completo:

### 📝 Passo 1: Registrar um Usuário

**Endpoint:** `POST /usuarios`

```json
{
  "email": "usuario@example.com",
  "nome": "João Silva",
  "senha": "senha123"
}
```

**Resposta (201 Created):**
```json
{
  "id": 1,
  "email": "usuario@example.com",
  "nome": "João Silva",
  "mensagem": "Usuário criado com sucesso"
}
```

### 🔑 Passo 2: Fazer Login

**Endpoint:** `POST /login`

```json
{
  "email": "usuario@example.com",
  "senha": "senha123"
}
```

**Resposta (200 OK):**
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "tipo": "Bearer"
}
```

### 🔓 Passo 3: Usar o Token

Inclua o token no header `Authorization` de todas as requisições protegidas:

```
Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...
```

**Exemplo com cURL:**
```bash
curl -X GET http://localhost:8080/api/topicos \
  -H "Authorization: Bearer SEU_TOKEN_AQUI"
```

**⏱️ Expiração:** O token expira em **24 horas** (configurável em `application.properties`)

---
## 📡 Endpoints da API

### 🔓 Endpoints Públicos (Sem Autenticação)

| Método | Endpoint | Descrição | Status |
|--------|----------|-----------|--------|
| **POST** | `/usuarios` | Registrar novo usuário | 201 Created |
| **POST** | `/login` | Autenticar e obter token JWT | 200 OK |

### 🔒 Endpoints Protegidos (Requer Token JWT)

**Base URL:** `http://localhost:8080/api/topicos`

| Método | Endpoint | Descrição | Status |
|--------|----------|-----------|--------|
| **POST** | `/api/topicos` | Criar novo tópico | 201 Created |
| **GET** | `/api/topicos` | Listar todos os tópicos (paginado) | 200 OK |
| **GET** | `/api/topicos?nomeCurso=Spring` | Filtrar por curso | 200 OK |
| **GET** | `/api/topicos?ano=2024` | Filtrar por ano | 200 OK |
| **GET** | `/api/topicos/{id}` | Obter tópico específico | 200 OK |
| **PUT** | `/api/topicos/{id}` | Atualizar tópico | 200 OK |
| **DELETE** | `/api/topicos/{id}` | Deletar tópico | 204 No Content |

**⚠️ Importante:** Incluir header `Authorization: Bearer <token>` em todas as requisições protegidas.

### 📝 Exemplos de Requisições

<details>
<summary><b>📌 POST /usuarios - Registrar Usuário</b></summary>

**Request:**
```json
{
  "email": "usuario@example.com",
  "nome": "João Silva",
  "senha": "senha123"
}
```

**Response (201 Created):**
```json
{
  "id": 1,
  "email": "usuario@example.com",
  "nome": "João Silva",
  "mensagem": "Usuário criado com sucesso"
}
```
</details>

<details>
<summary><b>🔑 POST /login - Autenticar</b></summary>

**Request:**
```json
{
  "email": "usuario@example.com",
  "senha": "senha123"
}
```

**Response (200 OK):**
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJGw7NydW1IdWIiLCJzdWIiOiJ1c3VhcmlvQGV4YW1wbGUuY29tIiwiaWQiOjEsIm5vbWUiOiJKb8OjbyBTaWx2YSIsInBlcmZpbCI6IlVTVUFSSU8iLCJleHAiOjE3MDkwNjY0MDB9.abcdefgh123456",
  "tipo": "Bearer"
}
```
</details>

<details>
<summary><b>➕ POST /api/topicos - Criar Tópico</b></summary>

**Headers:**
```
Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...
Content-Type: application/json
```

**Request:**
```json
{
  "titulo": "Dúvida sobre Spring Security",
  "mensagem": "Como implementar autenticação JWT em Spring Boot?",
  "autorId": 1,
  "cursoId": 1
}
```

**Response (201 Created):**
```json
{
  "id": 1,
  "titulo": "Dúvida sobre Spring Security",
  "mensagem": "Como implementar autenticação JWT em Spring Boot?",
  "dataCriacao": "2024-03-04T10:30:00",
  "dataAtualizacao": null,
  "status": "ABERTO",
  "autorNome": "João Silva",
  "cursoNome": "Spring Boot 3"
}
```
</details>

<details>
<summary><b>📋 GET /api/topicos - Listar Tópicos</b></summary>

**Headers:**
```
Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...
```

**Query Parameters (opcionais):**
- `page` - Número da página (padrão: 0)
- `size` - Itens por página (padrão: 10)
- `sort` - Ordenação (padrão: dataCriacao,asc)
- `nomeCurso` - Filtrar por nome do curso
- `ano` - Filtrar por ano

**Response (200 OK):**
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
      "autorNome": "João Silva",
      "cursoNome": "Spring Boot 3"
    }
  ],
  "pageable": {
    "pageNumber": 0,
    "pageSize": 10,
    "sort": {
      "sorted": true,
      "unsorted": false
    }
  },
  "totalElements": 1,
  "totalPages": 1,
  "last": true,
  "first": true
}
```
</details>

---

## 🧪 Como Testar

### Opção 1: Postman (Recomendado) ⭐

1. **Importe a Collection:**
   - Abra o Postman
   - Clique em `File > Import`
   - Selecione `ForumHub_API_Com_Autenticacao.postman_collection.json`

2. **Configure a Variável de Ambiente:**
   - Crie uma variável `token` para armazenar o JWT
   - Após fazer login, copie o token retornado

3. **Execute as Requisições:**
   - Comece por "Registrar Usuário" e "Fazer Login"
   - Use o token nas requisições de tópicos

**📘 Guia completo:** Consulte [GUIA_POSTMAN.md](GUIA_POSTMAN.md)

### Opção 2: cURL

```bash
# 1. Registrar usuário
curl -X POST http://localhost:8080/usuarios \
  -H "Content-Type: application/json" \
  -d '{"email":"teste@email.com","nome":"Teste","senha":"senha123"}'

# 2. Fazer login (copie o token da resposta)
curl -X POST http://localhost:8080/login \
  -H "Content-Type: application/json" \
  -d '{"email":"teste@email.com","senha":"senha123"}'

# 3. Criar tópico (substitua TOKEN pelo valor obtido)
curl -X POST http://localhost:8080/api/topicos \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer TOKEN" \
  -d '{"titulo":"Teste","mensagem":"Mensagem de teste aqui","autorId":1,"cursoId":1}'

# 4. Listar tópicos
curl -X GET http://localhost:8080/api/topicos \
  -H "Authorization: Bearer TOKEN"
```

### Opção 3: Insomnia

Siga os exemplos em [GUIA_TESTES_API.md](GUIA_TESTES_API.md) ou [GUIA_AUTENTICACAO.md](GUIA_AUTENTICACAO.md)

---

## 📂 Estrutura do Projeto

```
forum-hub-api/
├── src/
│   ├── main/
│   │   ├── java/com/example/demo/
│   │   │   ├── controllers/          # Camada de apresentação (REST)
│   │   │   │   ├── AutenticacaoController.java
│   │   │   │   ├── TopicoController.java
│   │   │   │   └── UsuarioController.java
│   │   │   ├── services/             # Camada de negócio
│   │   │   │   ├── AutenticacaoService.java
│   │   │   │   ├── TokenService.java
│   │   │   │   ├── TopicoService.java
│   │   │   │   └── UsuarioService.java
│   │   │   ├── repositories/         # Camada de dados (DAO)
│   │   │   │   ├── CursoRepository.java
│   │   │   │   ├── TopicoRepository.java
│   │   │   │   └── UsuarioRepository.java
│   │   │   ├── models/               # Entidades JPA
│   │   │   │   ├── Curso.java
│   │   │   │   ├── Perfil.java
│   │   │   │   ├── StatusTopico.java
│   │   │   │   ├── Topico.java
│   │   │   │   └── Usuario.java
│   │   │   ├── dtos/                 # Data Transfer Objects
│   │   │   │   ├── AtualizarTopicoDTO.java
│   │   │   │   ├── CriarTopicoDTO.java
│   │   │   │   ├── LoginDTO.java
│   │   │   │   ├── RegistroUsuarioDTO.java
│   │   │   │   ├── TokenDTO.java
│   │   │   │   └── TopicoResponseDTO.java
│   │   │   ├── exceptions/           # Exceções customizadas
│   │   │   │   ├── RecursoNaoEncontradoException.java
│   │   │   │   └── ToplicoDuplicadoException.java
│   │   │   ├── handler/              # Tratamento global de exceções
│   │   │   │   └── GlobalExceptionHandler.java
│   │   │   ├── infra/                # Configurações e segurança
│   │   │   │   ├── SecurityConfiguration.java
│   │   │   │   └── SecurityFilter.java
│   │   │   └── DemoApplication.java  # Classe principal
│   │   └── resources/
│   │       ├── application.properties
│   │       └── db/migration/         # SQL Migrations (Flyway)
│   │           ├── V1__criar_tabelas_iniciais.sql
│   │           └── V2__adicionar_perfil_usuarios.sql
│   └── test/
│       └── java/com/example/demo/
│           └── DemoApplicationTests.java
├── docs/                              # Documentação adicional
│   ├── GUIA_AUTENTICACAO.md
│   ├── GUIA_POSTMAN.md
│   ├── GUIA_TESTES_API.md
│   └── INICIACAO_RAPIDA.md
├── dados_teste.sql                    # Script com dados para teste
├── ForumHub_API_Com_Autenticacao.postman_collection.json
├── pom.xml                            # Dependências Maven
├── mvnw / mvnw.cmd                    # Maven Wrapper
└── README.md                          # Este arquivo
```

---

## 🔧 Configuração Avançada

### Personalizar Porta do Servidor

```properties
server.port=8081
```

### Habilitar Logs SQL Detalhados

```properties
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
logging.level.org.hibernate.SQL=DEBUG
logging.level.org.hibernate.type.descriptor.sql.BasicBinder=TRACE
```

### Ajustar Paginação Padrão

```properties
spring.data.web.pageable.default-page-size=20
spring.data.web.pageable.max-page-size=100
```

### Configurar Timezone

```properties
spring.jpa.properties.hibernate.jdbc.time_zone=America/Sao_Paulo
```

### Tempo de Expiração do Token JWT

```properties
# 86400000 ms = 24 horas (padrão)
jwt.expiration=86400000
```

---

## ⚠️ Solução de Problemas

<details>
<summary><b>🔴 Erro: "Usuário ou senha inválidos"</b></summary>

**Causa:** Credenciais incorretas ou usuário não registrado.

**Solução:**
- Verifique se o usuário foi registrado antes de tentar login
- Confirme que email e senha estão corretos
- Tente registrar um novo usuário via `POST /usuarios`
</details>

<details>
<summary><b>🔴 Erro: "403 Forbidden"</b></summary>

**Causa:** Token JWT ausente, inválido ou expirado.

**Solução:**
- Verifique se está enviando o header `Authorization: Bearer <token>`
- Faça login novamente se o token expirou (validade padrão: 24h)
- Certifique-se de copiar o token completo sem espaços extras
</details>

<details>
<summary><b>🔴 Erro: "Tópico duplicado"</b></summary>

**Causa:** Já existe um tópico com mesmo título E mensagem.

**Solução:**
- Altere o título ou a mensagem do tópico
- Esta validação previne conteúdo duplicado no fórum
</details>

<details>
<summary><b>🔴 Erro: "Autor não encontrado" ou "Curso não encontrado"</b></summary>

**Causa:** IDs de autor ou curso não existem no banco de dados.

**Solução:**
- Verifique se o `autorId` e `cursoId` são válidos
- Execute o script `dados_teste.sql` para popular o banco com dados de teste:
  ```bash
  mysql -u root -p forumhub < dados_teste.sql
  ```
</details>

<details>
<summary><b>🔴 Erro: "Connection Refused" ou "Erro ao conectar ao banco"</b></summary>

**Causa:** MySQL não está rodando ou credenciais inválidas.

**Solução:**
1. Verifique se o MySQL está ativo:
   ```bash
   sudo systemctl status mysql  # Linux
   # ou
   brew services list  # macOS com Homebrew
   ```
2. Confirme as credenciais em [application.properties](src/main/resources/application.properties)
3. Certifique-se de que o banco `forumhub` foi criado:
   ```sql
   CREATE DATABASE forumhub;
   ```
</details>

<details>
<summary><b>🔴 Erro: "Port 8080 already in use"</b></summary>

**Causa:** Outra aplicação está usando a porta 8080.

**Solução:**
- Altere a porta em [application.properties](src/main/resources/application.properties):
  ```properties
  server.port=8081
  ```
- Ou encerre a aplicação que está usando a porta 8080
</details>

<details>
<summary><b>🔴 Erro: "Table doesn't exist"</b></summary>

**Causa:** Migrations do Flyway não foram executadas.

**Solução:**
- Flyway executa migrations automaticamente ao iniciar a aplicação
- Se o problema persistir, recrie o banco de dados:
  ```sql
  DROP DATABASE forumhub;
  CREATE DATABASE forumhub;
  ```
- Execute manualmente as migrations (se necessário):
  ```bash
  mvn flyway:migrate
  ```
</details>

---

## 📚 Documentação Adicional

| Documento | Descrição |
|-----------|-----------|
| [📖 GUIA_AUTENTICACAO.md](GUIA_AUTENTICACAO.md) | Guia completo de autenticação JWT com exemplos detalhados |
| [🧪 GUIA_TESTES_API.md](GUIA_TESTES_API.md) | Testes detalhados de cada endpoint da API |
| [📮 GUIA_POSTMAN.md](GUIA_POSTMAN.md) | Tutorial completo: como usar Postman com a API |
| [🚀 INICIACAO_RAPIDA.md](INICIACAO_RAPIDA.md) | Guia rápido para começar a usar imediatamente |
| [💾 dados_teste.sql](dados_teste.sql) | Script SQL para popular banco com dados de teste |
| [📦 ForumHub_API_Com_Autenticacao.postman_collection.json](ForumHub_API_Com_Autenticacao.postman_collection.json) | Collection Postman pronta para importar |

### 📖 Referências Externas

- [Spring Boot Documentation](https://spring.io/projects/spring-boot) - Documentação oficial do Spring Boot
- [Spring Security Documentation](https://spring.io/projects/spring-security) - Guia completo de Spring Security
- [Spring Data JPA](https://spring.io/projects/spring-data-jpa) - Documentação do Spring Data JPA
- [JWT.io](https://jwt.io/) - Aprenda sobre JSON Web Tokens
- [MySQL Documentation](https://dev.mysql.com/doc/) - Documentação oficial do MySQL

---

## 🎯 Roadmap

### Em Desenvolvimento 🚧
- [ ] Documentação Swagger/OpenAPI
- [ ] Testes unitários e de integração

### Próximas Funcionalidades 🔮
- [ ] Sistema de respostas para tópicos
- [ ] Notificações por email
- [ ] Painel administrativo
- [ ] Sistema de votação (likes/dislikes)
- [ ] Busca por texto completo (Full-Text Search)
- [ ] Rate limiting para endpoints
- [ ] Upload de imagens/arquivos
- [ ] Sistema de badges/conquistas
- [ ] Perfis de usuário personalizáveis

---

## 🤝 Como Contribuir

Contribuições são muito bem-vindas! Se você quer ajudar a melhorar este projeto:

### 1️⃣ Fork o Projeto
```bash
# Clique no botão "Fork" no GitHub
```

### 2️⃣ Crie sua Branch de Feature
```bash
git checkout -b feature/MinhaNovaFeature
```

### 3️⃣ Commit suas Mudanças
```bash
git add .
git commit -m 'feat: Adiciona MinhaNovaFeature'
```

### 4️⃣ Push para a Branch
```bash
git push origin feature/MinhaNovaFeature
```

### 5️⃣ Abra um Pull Request
Vá até seu fork no GitHub e clique em "New Pull Request"

---

### 📋 Padrões de Commit

Seguimos o padrão [Conventional Commits](https://www.conventionalcommits.org/pt-br/):

| Tipo | Descrição | Exemplo |
|------|-----------|---------|
| `feat:` | Nova funcionalidade | `feat: adiciona endpoint de comentários` |
| `fix:` | Correção de bug | `fix: corrige validação de email` |
| `docs:` | Alterações na documentação | `docs: atualiza README com novos endpoints` |
| `style:` | Formatação, ponto e vírgula, etc | `style: formata código com Prettier` |
| `refactor:` | Refatoração de código | `refactor: reorganiza estrutura de pastas` |
| `test:` | Adição ou correção de testes | `test: adiciona testes para TopicoService` |
| `chore:` | Tarefas de build, configs, etc | `chore: atualiza dependências do Maven` |

---

## 🙏 Agradecimentos

<table>
  <tr>
    <td align="center">
      <a href="https://www.oracle.com/br/education/oracle-next-education/">
        <img src="https://www.oracle.com/asset/web/favicons/favicon-192.png" width="80px;" alt="Oracle"/><br>
        <sub><b>Oracle Next Education</b></sub>
      </a>
    </td>
    <td align="center">
      <a href="https://www.alura.com.br/">
        <img src="https://www.alura.com.br/assets/img/alura-logo.svg" width="80px;" alt="Alura"/><br>
        <sub><b>Alura</b></sub>
      </a>
    </td>
  </tr>
</table>

Projeto desenvolvido durante o programa **Oracle Next Education (ONE)** em parceria com a **Alura**.

Agradecimentos especiais:
- 🎓 **ONE/Alura** - Pela oportunidade de aprendizado e desafio incrível
- 💻 **Comunidade Java/Spring** - Pelas bibliotecas e frameworks poderosos
- 📚 **Stack Overflow** - Pelas soluções e inspiração
- ☕ **Café** - Por tornar este projeto possível 😄

---
