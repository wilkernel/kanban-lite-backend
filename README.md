# Kanban Lite - Backend

Este é o backend do projeto Kanban Lite, uma aplicação de quadro Kanban desenvolvida com Jakarta EE e Payara Server.

## Tecnologias Utilizadas

- Java 17
- Jakarta EE 10
- Payara Server 6
- PostgreSQL
- EclipseLink (JPA Provider)
- Maven
- Jackson (JSON Provider)

## Estrutura do Projeto

O projeto está organizado em módulos Maven:

- `kanban-lite-api`: Módulo WAR que contém os endpoints REST
- `kanban-lite-core`: Módulo JAR com a lógica de negócios
- `kanban-lite-persistence`: Módulo JAR com as entidades e repositórios

## Pré-requisitos

- Java 17 ou superior
- Maven 3.8 ou superior
- PostgreSQL 12 ou superior
- Payara Server 6

## Configuração do Banco de Dados

1. Crie um banco de dados PostgreSQL:
```sql
CREATE DATABASE kanban_lite;
```

2. Configure o usuário e senha no arquivo `init-db.sh`:
```bash
./init-db.sh
```

## Configuração do Payara Server

1. Baixe e instale o Payara Server 6
2. Configure o pool de conexões JDBC:
   - Nome: `jdbc/kanban_lite_db`
   - Tipo: `javax.sql.DataSource`
   - Driver: `org.postgresql.ds.PGSimpleDataSource`
   - URL: `jdbc:postgresql://localhost:5432/kanban_lite`
   - Usuário: `postgres`
   - Senha: `postgres`

3. Crie o pool de conexões:
```bash
./asadmin create-jdbc-connection-pool --datasourceclassname org.postgresql.ds.PGSimpleDataSource --restype javax.sql.DataSource --property user=postgres:password=postgres:databaseName=kanban_lite:serverName=localhost:portNumber=5432 kanban_lite_db_pool
```

4. Crie o recurso JDBC:
```bash
./asadmin create-jdbc-resource --connectionpoolid kanban_lite_db_pool jdbc/kanban_lite_db
```

## Compilação e Execução

1. Clone o repositório:
```bash
git clone https://github.com/seu-usuario/kanban-lite.git
cd kanban-lite/backend
```

2. Compile o projeto:
```bash
mvn clean package
```

3. Inicie o Payara Server:
```bash
cd payara6/bin
./asadmin start-domain
```

4. Faça o deploy no Payara Server:
```bash
./asadmin deploy --force=true ../kanban-lite-api/target/kanban-lite-api-1.0-SNAPSHOT.war
```

## API Endpoints

### Boards

- `GET /api/boards` - Lista todos os quadros
- `GET /api/boards/{id}` - Obtém um quadro específico
- `POST /api/boards` - Cria um novo quadro
- `PUT /api/boards/{id}` - Atualiza um quadro
- `DELETE /api/boards/{id}` - Remove um quadro

### Lists

- `GET /api/boards/{boardId}/lists` - Lista todas as listas de um quadro
- `GET /api/lists/{id}` - Obtém uma lista específica
- `POST /api/lists` - Cria uma nova lista
- `PUT /api/lists/{id}` - Atualiza uma lista
- `DELETE /api/lists/{id}` - Remove uma lista
- `PUT /api/lists/{id}/position` - Atualiza a posição de uma lista

### Cards

- `GET /api/lists/{listId}/cards` - Lista todos os cards de uma lista
- `GET /api/cards/{id}` - Obtém um card específico
- `POST /api/lists/{listId}/cards` - Cria um novo card
- `PUT /api/cards/{id}` - Atualiza um card
- `DELETE /api/cards/{id}` - Remove um card
- `PUT /api/cards/{id}/move` - Move um card para outra lista
- `PUT /api/cards/{id}/position` - Atualiza a posição de um card

## Comunicação com o Frontend

O frontend pode se comunicar com o backend através dos endpoints REST disponíveis. Todos os endpoints retornam JSON e esperam receber dados em formato JSON.

### Exemplo de Requisição

```javascript
// Criar um novo quadro
fetch('http://localhost:8098/kanban-lite-api-1.0-SNAPSHOT/api/boards', {
  method: 'POST',
  headers: {
    'Content-Type': 'application/json'
  },
  body: JSON.stringify({
    title: 'Novo Quadro'
  })
})
.then(response => response.json())
.then(data => console.log(data));
```

### Exemplo de Resposta

```json
{
  "id": 1,
  "title": "Novo Quadro",
  "createdAt": "2024-05-16T15:30:00Z",
  "updatedAt": "2024-05-16T15:30:00Z",
  "lists": []
}
```

## Contribuição

1. Faça um fork do projeto
2. Crie uma branch para sua feature (`git checkout -b feature/nova-feature`)
3. Faça commit das suas alterações (`git commit -m 'Adiciona nova feature'`)
4. Faça push para a branch (`git push origin feature/nova-feature`)
5. Abra um Pull Request

## Licença

Este projeto está licenciado sob a licença MIT - veja o arquivo [LICENSE](LICENSE) para mais detalhes. 