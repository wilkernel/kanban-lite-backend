# Kanban Lite — Backend

API REST de quadros Kanban (quadros, listas e cards com reordenação) em Jakarta EE.

**Stack:** Java 17 · Jakarta EE 10 · Payara 6 · JPA/EclipseLink · PostgreSQL · Maven

## Módulos

| Módulo | Conteúdo |
|---|---|
| `kanban-lite-api` | WAR com os recursos JAX-RS, DTOs, mappers e tratamento de erros |
| `kanban-lite-core` | Regras de negócio (serviços) |
| `kanban-lite-persistence` | Entidades JPA e repositórios |

## Executar

Pré-requisitos: Java 17, Maven, PostgreSQL e Payara Server 6.

```bash
# 1. Banco e schema
PGPASSWORD=postgres ./init-db.sh

# 2. Pool de conexões e recurso JDBC no Payara
asadmin create-jdbc-connection-pool \
  --datasourceclassname org.postgresql.ds.PGSimpleDataSource --restype javax.sql.DataSource \
  --property user=postgres:password=postgres:databaseName=kanban_lite:serverName=localhost:portNumber=5432 \
  kanban_lite_db_pool
asadmin create-jdbc-resource --connectionpoolid kanban_lite_db_pool jdbc/kanban_lite_db

# 3. Build e deploy
mvn clean package
asadmin deploy --force=true kanban-lite-api/target/kanban-lite-api-1.0-SNAPSHOT.war
```

## Endpoints

Base: `/api` (com o WAR padrão: `http://localhost:8080/kanban-lite-api-1.0-SNAPSHOT/api`).

| Recurso | Rotas |
|---|---|
| Quadros | `GET/POST /boards` · `GET/PUT/DELETE /boards/{id}` |
| Listas | `GET /lists/board/{boardId}` · `POST /lists` · `GET/PUT/DELETE /lists/{id}` · `PUT /lists/{id}/position?position=` |
| Cards | `GET /cards/list/{listId}` · `POST /cards` · `GET/PUT/DELETE /cards/{id}` · `PUT /cards/{id}/move?listId=` · `PUT /cards/{id}/position?position=` |

Todas as rotas recebem e retornam JSON. Em `POST /lists` e `POST /cards`, o corpo leva `boardId` ou `listId`.

## Frontend

A interface em Vue 3 está em [kanban-lite-frontend](https://github.com/wilkernel/kanban-lite-frontend).

## Licença

MIT
