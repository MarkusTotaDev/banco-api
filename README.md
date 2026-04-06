# 🏦 Banco API — REST API de Gerenciamento de Contas Bancárias

API RESTful desenvolvida em **Java com Spring Boot** para gerenciamento completo de contas bancárias, incluindo operações de depósito e saque.

---

## 🚀 Tecnologias Utilizadas

| Tecnologia | Versão | Função |
|---|--------|---|
| Java | 21      | Linguagem principal |
| Spring Boot | 3.2.0  | Framework web |
| Spring Data JPA | 3.2.0  | Persistência de dados |
| Hibernate | -      | ORM |
| Banco H2 | -      | Banco em memória (dev) |
| Maven | 3+     | Gerenciador de dependências |

---

## 📁 Estrutura do Projeto

```
banco-api/
├── src/main/java/com/banco/bancoapi/
│   ├── BancoApiApplication.java       # Classe principal
│   ├── config/
│   │   └── DataLoader.java            # Dados iniciais de exemplo
│   ├── controller/
│   │   └── ContaBancariaController.java  # Endpoints REST
│   ├── dto/
│   │   └── ContaBancariaRequest.java  # Objeto de entrada
│   ├── model/
│   │   └── ContaBancaria.java         # Entidade JPA
│   ├── repository/
│   │   └── ContaBancariaRepository.java  # Acesso ao banco
│   └── service/
│       └── ContaBancariaService.java  # Regras de negócio
├── src/main/resources/
│   └── application.properties         # Configurações
└── pom.xml                            # Dependências Maven
```

---

## ▶️ Como Rodar o Projeto

### Pré-requisitos
- Java 21+
- Maven 3+

### Passos

```bash
# 1. Clone o repositório
git clone https://github.com/MarkusTotaDev/banco-api.git

# 2. Entre na pasta
cd banco-api

# 3. Execute com Maven
mvn spring-boot:run
```

A API estará disponível em: `http://localhost:8080`

---

## 📌 Endpoints da API

### Contas Bancárias

| Método | Endpoint | Descrição |
|---|---|---|
| `POST` | `/api/contas` | Criar nova conta |
| `GET` | `/api/contas` | Listar todas as contas |
| `GET` | `/api/contas/ativas` | Listar contas ativas |
| `GET` | `/api/contas/{id}` | Buscar conta por ID |
| `GET` | `/api/contas/cpf/{cpf}` | Buscar conta por CPF |
| `PUT` | `/api/contas/{id}` | Atualizar dados da conta |
| `DELETE` | `/api/contas/{id}` | Desativar conta |
| `PATCH` | `/api/contas/{id}/depositar?valor=100` | Depositar valor |
| `PATCH` | `/api/contas/{id}/sacar?valor=50` | Sacar valor |

---

## 📝 Exemplos de Uso

### Criar uma conta
```http
POST /api/contas
Content-Type: application/json

{
  "nomeTitular": "João Silva",
  "cpf": "12345678901",
  "saldo": 1000.00,
  "tipoConta": "CORRENTE"
}
```

### Resposta (201 Created)
```json
{
  "id": 1,
  "nomeTitular": "João Silva",
  "cpf": "12345678901",
  "numeroConta": "4523891",
  "saldo": 1000.00,
  "tipoConta": "CORRENTE",
  "ativa": true,
  "dataCriacao": "2024-01-15T10:30:00"
}
```

### Fazer um depósito
```http
PATCH /api/contas/1/depositar?valor=500.00
```

### Fazer um saque
```http
PATCH /api/contas/1/sacar?valor=200.00
```

---

## 🗄️ Console do Banco H2

Após rodar a aplicação, acesse o banco de dados pelo navegador:

- URL: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:bancodb`
- Usuário: `sa`
- Senha: *(vazio)*

---

## 💡 Funcionalidades

- ✅ CRUD completo de contas bancárias
- ✅ Validação de dados de entrada
- ✅ Verificação de CPF duplicado
- ✅ Operações de depósito e saque com validação de saldo
- ✅ Soft delete (desativação sem excluir do banco)
- ✅ Dados de exemplo carregados automaticamente
- ✅ Tratamento de erros com mensagens claras

---

## 👨‍💻 Autor

Desenvolvido por **[Marcos Vinícius Pontes Tota]** — [LinkedIn](https://www.linkedin.com/in/marcos-vinicius-pontes-tota-851893377/) | [GitHub](https://github.com/MarkusTotaDev)
