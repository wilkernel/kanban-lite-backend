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

| Recurso | Rotas |
|---|---|
| Quadros | `GET/POST /api/boards` · `GET/PUT/DELETE /api/boards/{id}` |
| Listas | `GET /api/boards/{boardId}/lists` · `POST /api/lists` · `GET/PUT/DELETE /api/lists/{id}` · `PUT /api/lists/{id}/position` |
| Cards | `GET/POST /api/lists/{listId}/cards` · `GET/PUT/DELETE /api/cards/{id}` · `PUT /api/cards/{id}/move` · `PUT /api/cards/{id}/position` |

Todas as rotas recebem e retornam JSON.

## Licença

MIT
