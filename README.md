# 🚀 Kanban Backend

<p align="center">

<img src="https://img.shields.io/badge/Java-25-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white"/>

<img src="https://img.shields.io/badge/Micronaut-5-087CFA?style=for-the-badge&logo=micronaut&logoColor=white"/>

<img src="https://img.shields.io/badge/H2-Database-0078D4?style=for-the-badge"/>

<img src="https://img.shields.io/badge/Lombok-Code_Generation-BC4521?style=for-the-badge"/>

<img src="https://img.shields.io/badge/REST-API-4CAF50?style=for-the-badge"/>

<img src="https://img.shields.io/badge/Status-Em%20Desenvolvimento-yellow?style=for-the-badge"/>

</p>

Backend da aplicação **Kanban**, desenvolvido utilizando **Java 25** e **Micronaut 5**, responsável pelo gerenciamento de **cards**, **colunas** e **histórico de movimentações** através de uma API REST.

---

# 🛠 Tecnologias

| Tecnologia | Descrição |
|------------|-----------|
| Java 25 | Linguagem principal |
| Micronaut 5 | Framework Backend |
| Micronaut Data JPA | Persistência |
| Hibernate | ORM |
| H2 Database | Banco de dados |
| HikariCP | Pool de conexões |
| Maven | Gerenciador de dependências |
| MapStruct | Conversão Entity ↔ DTO |
| Lombok | Redução de código boilerplate |
| Bean Validation | Validação de dados |
| Micronaut Serialization | Serialização JSON |

---

# 🏛 Arquitetura

O projeto segue uma arquitetura em camadas para separar responsabilidades.

```text
             HTTP Request
                   │
                   ▼
            Controller Layer
                   │
                   ▼
             Service Layer
                   │
                   ▼
           Repository Layer
                   │
                   ▼
               H2 Database
```

## Controller

Responsável por expor os endpoints REST.

## Service

Contém toda a lógica de negócio da aplicação.

## Repository

Responsável pelo acesso ao banco de dados utilizando Micronaut Data JPA.

## Entity

Representa as tabelas do banco de dados.

## DTO

Objetos utilizados na comunicação entre cliente e servidor.

## Mapper

Conversão entre Entity e DTO utilizando MapStruct.

---

# ✅ Funcionalidades

- Cadastro de cards
- Atualização de cards
- Exclusão de cards
- Movimentação entre colunas
- Controle de prioridade
- Registro automático do histórico
- Registro das datas de cada etapa do fluxo
- API REST

---

# 📋 Fluxo do Kanban

```text
Backlog
     │
     ▼
Para Fazer
     │
     ▼
Em Desenvolvimento
     │
     ▼
Finalizado
```

Sempre que um card muda de coluna o sistema:

- Atualiza a coluna atual
- Registra automaticamente a data da movimentação
- Mantém as datas anteriores
- Cria um novo registro no histórico

---

# 🗄 Banco de Dados

O projeto possui três entidades principais.

## Cards

Armazena o estado atual do card.

## Columns

Representa as colunas do quadro Kanban.

## Card History

Armazena todas as movimentações realizadas pelos cards.

---

# 🌐 API REST

Base URL

```text
/api/kanban
```

## Cards

| Método | Endpoint | Descrição |
|---------|----------|-----------|
| GET | `/cards` | Lista todos os cards |
| GET | `/cards/{id}` | Busca um card |
| POST | `/cards` | Cria um card |
| PUT | `/cards/{id}` | Atualiza um card |
| PATCH | `/cards/{id}/move` | Move um card entre colunas |
| DELETE | `/cards/{id}` | Remove um card |

### Exemplo de criação

```json
{
  "title": "Criar tela Login",
  "description": "Tela inicial",
  "details": "Criar autenticação",
  "assignedTo": "João",
  "priority": "Alta",
  "columnId": 1
}
```

---

## Columns

| Método | Endpoint |
|---------|----------|
| GET | `/columns` |
| GET | `/columns/{id}` |
| POST | `/columns` |
| PUT | `/columns/{id}` |
| DELETE | `/columns/{id}` |

---

## Card History

| Método | Endpoint |
|---------|----------|
| GET | `/card-history` |
| GET | `/card-history/{id}` |

---

## Histórico

Toda movimentação gera automaticamente um novo registro.

Exemplo:

```text
Criação
Backlog → Para Fazer
Para Fazer → Em Desenvolvimento
Em Desenvolvimento → Finalizado
```

---

## Prioridades

O sistema suporta três níveis de prioridade:

- 🟢 Baixa
- 🟡 Média
- 🔴 Alta

---

# ▶ Executando o Projeto

## Pré-requisitos

- Java 25
- Maven

## Instalar dependências

```bash
mvn clean install
```

## Executar

```bash
mvn mn:run
```

ou

```bash
./mvnw mn:run
```

A API ficará disponível em:

```text
http://localhost:8080
```

---

# 📁 Estrutura do Projeto

```text
src
└── main
    ├── controller
    ├── dto
    ├── entity
    ├── enums
    ├── mapper
    ├── repository
    ├── service
    └── resources
```

---

# 🚀 Melhorias Futuras

- JWT Authentication
- Controle de usuários
- Permissões por perfil
- Paginação
- Filtros
- Pesquisa
- Swagger/OpenAPI
- Testes unitários
- Testes de integração
- Docker
- Kubernetes

---
