# Kanban Lite Backend

## Objetivo
O backend do Kanban Lite é responsável por fornecer uma API RESTful robusta e escalável para gerenciar quadros Kanban, listas e cartões. Implementado com Jakarta EE, oferece uma arquitetura modular e de alta performance.

## Arquitetura de Software

### Diagrama UML
```
+----------------+     +----------------+     +----------------+
|    Board       |     |     List       |     |     Card       |
+----------------+     +----------------+     +----------------+
| - id: Long     |     | - id: Long     |     | - id: Long     |
| - title: String|     | - title: String|     | - title: String|
| - description  |     | - position: Int|     | - description  |
| - createdAt    |     | - board: Board |     | - position: Int|
| - updatedAt    |     | - cards: List  |     | - list: List   |
+----------------+     +----------------+     +----------------+
        |                      |                      |
        | 1                    | 1                    | 1
        | *                    | *                    | *
+----------------+     +----------------+     +----------------+
|  BoardService  |     |  ListService   |     |  CardService   |
+----------------+     +----------------+     +----------------+
```

### Diagrama MER (Modelo Entidade-Relacionamento)
```
Board (1) ----< List (1) ----< Card
  |              |              |
  |              |              |
  v              v              v
created_at     position      position
updated_at     title        title
title                       description
description
```

### Componentes

#### 1. API Layer (kanban-lite-api)
- **Controllers**: Endpoints REST
- **DTOs**: Objetos de transferência de dados
- **Mappers**: Conversão entre entidades e DTOs

#### 2. Core Layer (kanban-lite-core)
- **Entities**: Modelos de domínio
- **Services**: Lógica de negócios
- **Exceptions**: Tratamento de erros

#### 3. Persistence Layer (kanban-lite-persistence)
- **Repositories**: Acesso a dados
- **Migrations**: Scripts de banco de dados
- **Configurations**: Configurações JPA/Hibernate

## Estrutura de Diretórios
```
backend/
├── kanban-lite-api/
│   ├── src/main/java/
│   │   ├── controllers/
│   │   ├── dtos/
│   │   └── mappers/
│   └── src/main/resources/
│       └── META-INF/
│           └── persistence.xml
├── kanban-lite-core/
│   └── src/main/java/
│       ├── entities/
│       ├── services/
│       └── exceptions/
└── kanban-lite-persistence/
    └── src/main/java/
        └── repositories/
```

## Tecnologias Utilizadas
- Jakarta EE 9.1
- EJB 4.0
- JPA 3.0
- JAX-RS 3.0
- PostgreSQL 14
- Maven 3.6+

## Pré-requisitos
- Java 11+
- Maven 3.6+
- PostgreSQL 14+
- Servidor Jakarta EE (Payara/WildFly)

## Configuração e Execução

### 1. Banco de Dados
```sql
CREATE DATABASE kanban_lite;
```

### 2. Configuração do Projeto
1. Clone o repositório
2. Configure o `persistence.xml` com suas credenciais do banco
3. Execute as migrações do banco de dados

### 3. Build e Deploy
```bash
mvn clean install
```

### 4. Deploy no Servidor
- Copie o arquivo WAR gerado para o diretório de deploy do seu servidor
- Inicie o servidor Jakarta EE

## API Endpoints

### Boards
- GET    /api/boards
- GET    /api/boards/{id}
- POST   /api/boards
- PUT    /api/boards/{id}
- DELETE /api/boards/{id}

### Lists
- GET    /api/lists/board/{boardId}
- GET    /api/lists/{id}
- POST   /api/lists/board/{boardId}
- PUT    /api/lists/{id}
- DELETE /api/lists/{id}
- PUT    /api/lists/{id}/position

### Cards
- GET    /api/cards/list/{listId}
- GET    /api/cards/{id}
- POST   /api/cards/list/{listId}
- PUT    /api/cards/{id}
- DELETE /api/cards/{id}
- PUT    /api/cards/{id}/move
- PUT    /api/cards/{id}/position

## Conexão com Frontend
O backend expõe uma API RESTful que o frontend consome através de requisições HTTP. A comunicação é feita via JSON, e o CORS está configurado para permitir requisições do frontend.

## Contribuição
1. Fork o projeto
2. Crie uma branch para sua feature (`git checkout -b feature/AmazingFeature`)
3. Commit suas mudanças (`git commit -m 'Add some AmazingFeature'`)
4. Push para a branch (`git push origin feature/AmazingFeature`)
5. Abra um Pull Request

## Licença
MIT 