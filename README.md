# DigitalWallet

## Sobre o projeto

O DigitalWallet é uma API REST que simula uma carteira digital, permitindo o gerenciamento de contas e a realização de operações financeiras.

O principal objetivo do projeto é aplicar os conceitos de Clean Architecture em um domínio financeiro, mantendo as regras de negócio separadas dos frameworks, mecanismos de persistência e serviços de infraestrutura.

## Funcionalidades

- Cadastro de usuários com criação automática de conta.
- Autenticação com JWT.
- Consulta dos dados do usuário autenticado.
- Consulta de saldo.
- Depósitos e saques.
- Transferências entre contas.
- Consulta de extrato financeiro.
- Validação de dados e regras de negócio.
- Controle de concorrência nas transferências.
- Tratamento centralizado de exceções.

## Tecnologias utilizadas

| Tecnologia | Finalidade |
|---|---|
| Java 21 | Linguagem de programação |
| Spring Boot | Desenvolvimento da aplicação |
| Spring Web MVC | API REST |
| Spring Security | Segurança da aplicação |
| JWT | Autenticação stateless |
| BCrypt | Hash de senhas |
| Spring Data JPA / Hibernate | Persistência de dados |
| PostgreSQL | Banco de dados relacional |
| Flyway | Versionamento do banco de dados |
| Bean Validation | Validação de dados |
| MapStruct | Mapeamento de objetos |
| Lombok | Redução de código repetitivo |
| Swagger / OpenAPI | Documentação da API |
| Docker Compose | Infraestrutura local |
| Maven | Gerenciamento de dependências |

## Arquitetura

O projeto utiliza Clean Architecture, com separação entre domínio, aplicação e infraestrutura.

```text
src/main/java/br/com/felipe/digitalwallet/
├── core/
│   ├── application/
│   │   ├── command/
│   │   ├── port/out/
│   │   ├── service/
│   │   └── usecase/
│   └── domain/
│       ├── entity/
│       ├── enums/
│       └── exception/
├── infrastructure/
│   ├── config/
│   ├── persistence/
│   │   ├── adapter/
│   │   ├── entity/
│   │   ├── mapper/
│   │   └── repository/
│   ├── presentation/
│   │   ├── controller/
│   │   ├── dto/
│   │   ├── exception/
│   │   └── mapper/
│   └── security/
└── DigitalWalletApplication.java
```

### Responsabilidades

| Componente | Responsabilidade |
|---|---|
| Domain | Entidades e regras de negócio |
| Application | Casos de uso e contratos de comunicação |
| Persistence | Implementação dos mecanismos de persistência |
| Presentation | Controllers, DTOs e exposição da API REST |
| Security | Hash de senhas e geração de tokens JWT |
| Config | Configuração e composição das dependências |

### Fluxo arquitetural

```mermaid
flowchart TD
    A[Controller REST] --> B[Use Case]
    B --> C[Application Service]
    C --> D[Domain]
    C --> E[Output Port]
    F[Infrastructure Adapter] -. Implementa .-> E
    F --> G[Spring Data JPA]
    G --> H[(PostgreSQL)]
```

## Diferenciais técnicos

### Clean Architecture

O domínio e os casos de uso são separados das implementações de infraestrutura.

Os contratos de persistência, hash de senhas e geração de tokens são definidos através de interfaces, permitindo que suas implementações sejam fornecidas por adapters.

### Separação entre domínio e persistência

As entidades de domínio são independentes das entidades JPA. O mapeamento entre essas representações ocorre na camada de infraestrutura.

### Gerenciamento de transações

As transações são configuradas na infraestrutura utilizando TransactionTemplate, evitando a dependência direta do Spring nos serviços de aplicação responsáveis pelas regras de negócio.

### Segurança

A autenticação utiliza JWT com algoritmo HS256 e sessões stateless.

As senhas são armazenadas utilizando BCrypt. As operações financeiras identificam o usuário através do token autenticado.

### Controle de concorrência

As transferências utilizam bloqueio pessimista das contas envolvidas.

As contas são bloqueadas em uma ordem consistente de identificadores, reduzindo o risco de deadlocks durante transferências concorrentes.

### Rastreabilidade

Cada transferência gera um identificador UUID compartilhado entre os registros de entrada e saída, permitindo relacionar as movimentações de uma mesma operação.

## Endpoints

| Método | Endpoint | Autenticação | Descrição |
|---|---|---|---|
| POST | `/api/usuarios` | Não | Cadastrar usuário |
| POST | `/api/auth/login` | Não | Realizar login |
| GET | `/api/auth/me` | Sim | Consultar usuário autenticado |
| GET | `/api/contas/saldo` | Sim | Consultar saldo |
| POST | `/api/contas/depositos` | Sim | Realizar depósito |
| POST | `/api/contas/saques` | Sim | Realizar saque |
| POST | `/api/contas/transferencias` | Sim | Realizar transferência |
| GET | `/api/contas/extrato` | Sim | Consultar extrato |

## Como executar

### Pré-requisitos

- Java 21
- Docker e Docker Compose
- Git

O projeto utiliza Maven Wrapper.

### 1. Clonar o repositório

```bash
git clone https://github.com/FelipeBernall/DigitalWallet.git
cd DigitalWallet
```

### 2. Configurar as variáveis de ambiente

```bash
cp .env.example .env
```

Preencha as variáveis conforme seu ambiente local:

| Variável | Descrição |
|---|---|
| DB_HOST | Host do PostgreSQL |
| DB_PORT | Porta local do PostgreSQL |
| DB_NAME | Nome do banco de dados |
| DB_USER | Usuário do banco de dados |
| DB_PASSWORD | Senha do banco de dados |
| JWT_SECRET_BASE64 | Chave de assinatura JWT em Base64 |

Utilize localhost como host e escolha uma porta disponível.

Para gerar uma chave JWT, execute:

```bash
openssl rand -base64 32
```

Insira a chave gerada na variável JWT_SECRET_BASE64.

O arquivo .env não deve ser versionado.

### 3. Iniciar o banco de dados

```bash
docker compose up -d
```

### 4. Executar a aplicação

```bash
./mvnw spring-boot:run
```

A API estará disponível em:

http://localhost:8080

## Documentação da API

Swagger UI:

http://localhost:8080/swagger-ui/index.html

Para acessar endpoints protegidos, realize o login e utilize o token retornado no cabeçalho Authorization:

```http
Authorization: Bearer <token>
```

## Créditos

Projeto desenvolvido a partir dos estudos de Clean Architecture no curso Java10x, com adaptação do domínio para uma carteira digital e reorganização da estrutura arquitetural.

O projeto possui finalidade educacional e não deve ser utilizado para operações financeiras reais.

## Autor

**Felipe Bernal**

[GitHub](https://github.com/FelipeBernall)