# Student Grades API

API REST para gerenciamento de alunos e notas, com relacionamento **OneToMany** entre alunos e disciplinas.

## 🚀 Tecnologias

- Java 17
- Spring Boot 3.2
- Spring Data JPA (relacionamento @OneToMany)
- H2 Database (in-memory)
- Bean Validation
- Maven

## 📦 Como executar

```bash
git clone https://github.com/seu-usuario/student-grades-api.git
cd student-grades-api
./mvnw spring-boot:run
```

API disponível em `http://localhost:8081`

## 📋 Endpoints

### Alunos
| Método | Endpoint | Descrição |
|--------|----------|-----------|
| GET | `/api/students` | Listar todos |
| GET | `/api/students/{id}` | Buscar por ID (inclui média) |
| POST | `/api/students` | Cadastrar aluno |
| PUT | `/api/students/{id}` | Atualizar aluno |
| DELETE | `/api/students/{id}` | Remover aluno |

### Notas
| Método | Endpoint | Descrição |
|--------|----------|-----------|
| GET | `/api/students/{id}/grades` | Listar notas do aluno |
| POST | `/api/students/{id}/grades` | Lançar nota |

## 📝 Exemplos

### Cadastrar Aluno
```json
POST /api/students
{
  "name": "Ana Souza",
  "email": "ana@email.com",
  "registration": "2024001"
}
```

### Lançar Nota
```json
POST /api/students/1/grades
{
  "subject": "Matemática",
  "value": 8.5
}
```

### Resposta com Média
```json
GET /api/students/1
{
  "id": 1,
  "name": "Ana Souza",
  "email": "ana@email.com",
  "registration": "2024001",
  "average": 8.5,
  "grades": [
    { "subject": "Matemática", "value": 8.5, "situation": "APROVADO" }
  ]
}
```

## 💡 Conceitos demonstrados

- Relacionamentos JPA (`@OneToMany` / `@ManyToOne`)
- Validação de unicidade (e-mail e matrícula duplicados → HTTP 409)
- Lógica de negócio calculada no modelo (média, situação)
- `@Transactional` para operações críticas
- Exceção de negócio (`BusinessException`) separada da de infraestrutura
