# Job Tracker

API REST para gerenciar empresas, vagas, candidatos e candidaturas.

## Tecnologias

- Java 21
- Spring Boot 4 (Web MVC, Data JPA, Validation)
- PostgreSQL
- Lombok
- Maven

## Como rodar

Pré-requisitos: JDK 21 e PostgreSQL.

**1. Crie o usuário e o banco** (no psql):

```sql
CREATE ROLE seu_usuario WITH LOGIN PASSWORD 'sua_senha';
CREATE DATABASE jobtracker OWNER seu_usuario;
```

**2. Defina as variáveis e suba a aplicação:**

```bash
export DB_USERNAME=seu_usuario
export DB_PASSWORD=sua_senha
./mvnw spring-boot:run
```

No IntelliJ, coloque as variáveis em **Edit Configurations → Environment variables**.

`DB_HOST`, `DB_PORT` e `DB_NAME` são opcionais (padrão: `localhost`, `5432` e `jobtracker`).

A API fica em `http://localhost:8080`.

## Endpoints

### Empresas
| Método | Rota | Descrição |
|---|---|---|
| POST | `/empresas` | Cadastra |
| GET | `/empresas` | Lista |
| GET | `/empresas/{id}` | Busca por id |
| PUT | `/empresas/{id}` | Atualiza |
| DELETE | `/empresas/{id}` | Remove |
| GET | `/empresas/{id}/vagas` | Vagas da empresa |

### Vagas
| Método | Rota | Descrição |
|---|---|---|
| POST | `/vagas` | Publica |
| GET | `/vagas` | Lista (filtros: `status`, `nivel`, `modalidade`) |
| GET | `/vagas/{id}` | Busca por id |
| PUT | `/vagas/{id}` | Atualiza |
| PATCH | `/vagas/{id}/fechar` | Fecha a vaga |
| GET | `/vagas/{id}/candidaturas` | Candidaturas da vaga |

### Candidatos
| Método | Rota | Descrição |
|---|---|---|
| POST | `/candidatos` | Cadastra |
| GET | `/candidatos` | Lista |
| GET | `/candidatos/{id}` | Busca por id |
| PUT | `/candidatos/{id}` | Atualiza |
| DELETE | `/candidatos/{id}` | Remove |
| GET | `/candidatos/{id}/candidaturas` | Candidaturas do candidato |

### Candidaturas
| Método | Rota | Descrição |
|---|---|---|
| POST | `/candidaturas` | Candidata-se a uma vaga |
| GET | `/candidaturas` | Lista |
| GET | `/candidaturas/{id}` | Busca por id |
| PATCH | `/candidaturas/{id}/status` | Altera o status |
| DELETE | `/candidaturas/{id}` | Cancela |

## Valores aceitos

- `modalidade`: `REMOTO`, `HIBRIDO`, `PRESENCIAL`
- `nivel`: `ESTAGIO`, `JUNIOR`, `PLENO`, `SENIOR`
- status da vaga: `ABERTA`, `FECHADA`
- status da candidatura: `ENVIADA`, `EM_ANALISE`, `ENTREVISTA`, `PROPOSTA`, `APROVADA`, `REJEITADA`

## Exemplos

```bash
curl -X POST http://localhost:8080/empresas -H "Content-Type: application/json" \
  -d '{"nome":"Acme","cnpj":"00000000000100","email":"rh@acme.com","site":"https://acme.com","cidade":"Curitiba","setor":"Tecnologia"}'

curl -X POST http://localhost:8080/vagas -H "Content-Type: application/json" \
  -d '{"titulo":"Dev Java","descricao":"Backend com Spring","modalidade":"REMOTO","nivel":"JUNIOR","empresaId":1}'

curl "http://localhost:8080/vagas?status=ABERTA&nivel=JUNIOR"
```

## Regras de negócio

- Só é possível se candidatar a vagas abertas.
- Um candidato não pode se candidatar duas vezes à mesma vaga.
- Uma candidatura não pode voltar para o status `ENVIADA`.
- Recurso inexistente retorna `404`; regra violada retorna `409`.

## Testes

Os testes dos endpoints ficam em `src/test/java/com/ryanmelopd/job_tracker` e usam um banco H2 em memória (não precisa de PostgreSQL).

```bash
./mvnw test
```