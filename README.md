# API Tarefas

Esta é uma API REST simples para CRUD de tarefas que utiliza **Spring Boot, JPA e MySQL**.
Foi criada para fins educativos em um dos trabalho do curso "Análise e Desenvolvimento de Sistemas" da Uninter, na disciplina "Desenvolvimento Web - Back End".

### Requisitos

- Java 17
- Maven
- Docker & Docker Compose (opcional, para executar MySQL em container)

As configurações de acesso ao banco estão em `src/main/resources/application.properties`:

### Execução

Na raiz do projeto, execute:

```bash
mvn spring-boot:run
```

A aplicação ficará disponível em http://localhost:8080

### Executando MySQL em container

O projeto inclui um `compose.yaml` que inicia um container MySQL com as credenciais de teste usadas pela aplicação.

1. Inicie o MySQL com Docker Compose:

```bash
docker compose up -d
```

2. Execute a aplicação localmente (como mostrado acima).

### Endpoints

- **GET** `/api/tarefas` -> lista todas as tarefas
- **GET** `/api/tarefas/{id}` -> busca tarefa por id
- **POST** `/api/tarefas` -> cria tarefa
- **PUT** `/api/tarefas/{id}` -> atualiza tarefa
- **DELETE** `/api/tarefas/{id}` -> remove tarefa

Exemplo para criar tarefa:

```json
{
	"nome": "Nome da tarefa",
	"responsavel": "Responsável pela tarefa",
	"dataEntrega": "dd/mm/yyyy"
}
```
