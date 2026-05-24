# Estudos (Books) - Spring Boot Application

## English

Simple Spring Boot REST API to manage books (Livros). The project uses Spring Data JPA with an in-memory H2 database and exposes basic CRUD endpoints.

Requirements

- Java 21
- Maven (the project includes the Maven Wrapper)

Build and run

- Linux / macOS:
  - `./mvnw spring-boot:run`
- Windows (PowerShell / CMD):
  - `mvnw.cmd spring-boot:run`

Run tests

- `./mvnw test` (or `mvnw.cmd test` on Windows)

API Endpoints

- `GET /livros` — list all books
- `GET /livro/{id}` — get a single book by id
- `POST /livro` — create a new book (JSON body)
- `PUT /livro/{id}` — update a book by id (JSON body)
- `DELETE /livro/{id}` — delete a book by id

Notes

- The application uses an in-memory H2 database by default; data is lost on restart.
- Default server port: `8080`.

## Português (Brasil)

API REST simples em Spring Boot para gerenciar livros. O projeto usa Spring Data JPA com banco H2 em memória e fornece endpoints CRUD básicos.

Requisitos

- Java 21
- Maven (o projeto inclui o Maven Wrapper)

Compilar e executar

- Linux / macOS:
  - `./mvnw spring-boot:run`
- Windows (PowerShell / CMD):
  - `mvnw.cmd spring-boot:run`

Executar testes

- `./mvnw test` (ou `mvnw.cmd test` no Windows)

Endpoints

- `GET /livros` — listar todos os livros
- `GET /livro/{id}` — obter um livro por id
- `POST /livro` — criar um novo livro (corpo JSON)
- `PUT /livro/{id}` — atualizar um livro por id (corpo JSON)
- `DELETE /livro/{id}` — excluir um livro por id

Observações

- O aplicativo utiliza banco H2 em memória por padrão; os dados são perdidos ao reiniciar.
- Porta padrão do servidor: `8080`.
