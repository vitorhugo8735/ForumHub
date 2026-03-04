# 🚀 FórumHub API - Guia de Importação Postman

## 📥 Como Importar a Collection no Postman

### Passo 1: Abrir Postman
- Baixe e instale o [Postman](https://www.postman.com/downloads/)
- Abra a aplicação

### Passo 2: Importar a Collection
1. Clique em **"File"** no menu superior
2. Selecione **"Import"**
3. Escolha uma das opções:
   - **Opção A (Arquivo Local):**
     - Clique em "Upload Files"
     - Navegue até a pasta do projeto
     - Selecione o arquivo `ForumHub_API.postman_collection.json`
     - Clique em "Open"
     - Clique em "Import"
   
   - **Opção B (URL):**
     - Clique na aba "Link"
     - Cole o caminho do arquivo (se estiver em um repositório)
     - Clique em "Continue"

### Passo 3: Usar a Collection
- A collection aparecerá na barra lateral esquerda
- Expanda a pasta "Tópicos" para ver todas as requisições
- Clique em qualquer requisição para visualizar os detalhes
- Clique em **"Send"** para executar a requisição

---

## 📊 Estrutura da Collection

```
FórumHub API
├── Tópicos
│   ├── Criar Tópico (POST)
│   ├── Listar Todos os Tópicos (GET)
│   ├── Listar Tópicos por Curso (GET)
│   ├── Listar Tópicos por Ano (GET)
│   ├── Obter Tópico por ID (GET)
│   ├── Atualizar Tópico (PUT)
│   └── Deletar Tópico (DELETE)
└── Testes de Erro
    ├── Tópico Duplicado
    ├── Campo Obrigatório Faltando
    ├── Usuário Não Encontrado
    ├── Tópico Não Encontrado (GET)
    └── Tópico Não Encontrado (PUT)
```

---

## ⚙️ Configuração Inicial

### Pré-requisitos
1. **Banco de Dados MySQL:**
   ```sql
   CREATE DATABASE forumhub;
   ```

2. **Dados de Teste:**
   ```sql
   INSERT INTO usuarios (email, nome, senha, data_criacao) VALUES
   ('ana@email.com', 'Ana Silva', 'senha123', NOW()),
   ('bruno@email.com', 'Bruno Santos', 'senha123', NOW());

   INSERT INTO cursos (nome, descricao, ativo) VALUES
   ('Spring Boot 3', 'Desenvolvimento de APIs com Spring Boot 3', true),
   ('Java Avançado', 'Conceitos avançados de Java', true);
   ```

3. **Aplicação Spring Boot:**
   - Certifique-se de que está rodando em `http://localhost:8080`
   - Se usar porta diferente, ajuste as requisições

---

## 🔧 Personalizando a Collection

### Criar uma Variável de Ambiente
1. Clique em **"Environments"** (na barra lateral)
2. Clique em **"Create New"**
3. Nomeie como "FórumHub Dev"
4. Adicione variáveis úteis:

```
VARIABLE: baseUrl
INITIAL VALUE: http://localhost:8080
CURRENT VALUE: http://localhost:8080

VARIABLE: autorizacao
INITIAL VALUE: Bearer seu_token_aqui
CURRENT VALUE: Bearer seu_token_aqui
```

5. Clique em "Save"

### Usar Variáveis nas Requisições
- Nas URLs, use `{{baseUrl}}/api/topicos`
- Nos headers, use `{{autorizacao}}`

---

## 📝 Exemplos de Uso

### Criar um Tópico
1. Na collection, clique em "Criar Tópico"
2. Modifique o body se necessário:
   ```json
   {
     "titulo": "Minha Dúvida Sobre Spring",
     "mensagem": "Como fazer validação com Spring Boot?",
     "autorId": 1,
     "cursoId": 1
   }
   ```
3. Clique em "Send"
4. Observe a resposta (após "Crear exitosamente", a resposta será o JSON completo)

### Listar Tópicos com Filtros
1. Clique em "Listar Todos os Tópicos"
2. Adicione parâmetros na aba "Params":
   - `nomeCurso`: Spring Boot 3
   - `ano`: 2024
3. Clique em "Send"

### Testar Erros
1. Expanda "Testes de Erro"
2. Execute cada requisição para ver diferentes cenários de erro
3. Analise as mensagens retornadas

---

## 🐛 Troubleshooting

### Erro: "Connection refused"
- **Solução:** Certifique-se de que a aplicação Spring Boot está rodando
- Verifique se está na porta 8080
- Se for porta diferente, atualize o `baseUrl`

### Erro: "404 Not Found"
- **Solução:** O tópico pode não existir
- Crie um novo tópico primeiro
- Use o ID retornado nas operações posteriores

### Erro: "409 Conflict"
- **Solução:** Já existe tópico com mesmo título e mensagem
- Modifique o título ou mensagem
- Ou delete o tópico duplicado

### Erro de Validação (400 Bad Request)
- **Solução:** Verifique os limites de caracteres:
  - Título: 5-100 caracteres
  - Mensagem: 10-500 caracteres
- Verifique se todos os campos obrigatórios foram preenchidos

---

## 💡 Dicas Úteis

1. **Usar o "Test" Tab:**
   - Automatize validações com scripts
   - Exemplo: `pm.response.to.have.status(201);`

2. **Usar o "Pre-request Script":**
   - Configure dados antes da requisição
   - Gere timestamps ou IDs dinâmicos

3. **Usar Collections em Equipe:**
   - Exporte a collection (`File > Export`)
   - Compartilhe com o time
   - Todos usarão as mesmas requisições

4. **Mock Server:**
   - Crie um mock antes de implementar a API
   - Teste o frontend antes do backend estar pronto

---

## 📚 Recursos Adicionais

- [Documentação Oficial do Postman](https://learning.postman.com/)
- [Postman Testing Guide](https://learning.postman.com/docs/writing-scripts/test-scripts/)
- [REST API Best Practices](https://restfulapi.net/)

---

## ✅ Checklist de Testes

- [ ] Criar tópico com dados válidos
- [ ] Listar todos os tópicos
- [ ] Filtrar por curso
- [ ] Filtrar por ano
- [ ] Obter tópico específico
- [ ] Atualizar tópico
- [ ] Deletar tópico
- [ ] Tentar criar tópico duplicado (deve dar erro)
- [ ] Tentar criar com campos faltando (deve dar erro)
- [ ] Tentar obter tópico inexistente (deve dar erro)

---

Bom teste! 🎉
