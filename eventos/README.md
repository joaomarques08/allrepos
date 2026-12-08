# Eventos e inscrições — API REST de estudo

Projeto independente, baseado no padrão do simulado Reservas. Tema hipotético de prática, não enunciado oficial de prova.

## 1. Spring Initializr

- Maven, Java 21, JAR, Spring Boot 3.5.0 (versão fixada para estes exemplos).
- Group: `com.estudo`; Artifact: `eventos`; package: `com.estudo.eventos`.
- Spring Web, Spring Data JPA, PostgreSQL Driver, Flyway Migration, Validation, Spring Security.
- O `pom.xml` já inclui `flyway-database-postgresql`. Não precisa gerar outro projeto.
- Requer JDK 21, Maven 3.9+ e PostgreSQL local. Na primeira execução, Maven precisa acessar as dependências.

## 2. Banco e execução

Crie apenas o banco vazio no pgAdmin (Databases > Create > Database), ou execute no banco `postgres`:

```sql
CREATE DATABASE eventos;
```

Em `src/main/resources/application.properties`, ajuste `spring.datasource.username` e `spring.datasource.password` às credenciais reais. Alternativamente use as variáveis abaixo. A porta do PostgreSQL é normalmente 5432; a da API é 8080. Flyway cria as tabelas automaticamente. Hibernate somente valida (`ddl-auto=validate`).

**Windows — PowerShell** (na pasta do `pom.xml`):

```powershell
java -version
mvn -version
$env:DB_USER="postgres"
$env:DB_PASSWORD="SUA_SENHA_DO_BANCO"
mvn clean spring-boot:run
```

**Mac/Linux — terminal:**

```bash
java -version
mvn -version
export DB_USER=postgres
export DB_PASSWORD='SUA_SENHA_DO_BANCO'
mvn clean spring-boot:run
```

Se o banco usa outro endereço, defina `DB_URL` (ex.: `jdbc:postgresql://localhost:5432/eventos`). Se estiver usando o Mac com usuário próprio e sem senha, ajuste DB_USER e deixe DB_PASSWORD vazio. Não confunda as credenciais do PostgreSQL com as da API.

## 3. Os funcionários do sistema

| Funcionário | Responsabilidade | Arquivos |
|---|---|---|
| Manual | Endereço e acesso ao banco | `application.properties` |
| Carpinteiro (Flyway) | Cria tabelas versionadas | `V1__criar_eventos.sql`, `V2__criar_inscricoes.sql` |
| Fichas (Entity) | Representam registros do banco e relacionamentos | `Evento`, `Inscricao`, `StatusInscricao` |
| Arquivista (Repository) | Busca e salva dados com JPA; consultas e filtros | `EventoRepository`, `InscricaoRepository` |
| Formulários (DTO) | Request valida entrada; Response controla saída | `dto/` |
| Gerente (Service) | Regras de negócio, conversão e transação | `EventoService`, `InscricaoService` |
| Recepção (Controller) | Rotas HTTP, validação e entrega da resposta | `EventoController`, `InscricaoController`, `StatusController` |
| Segurança | Autenticação HTTP Basic e rota pública | `SecurityConfig` |

Fluxo: Postman → Security → Controller → Service → Repository → PostgreSQL; a resposta volta pelo caminho inverso.

`Inscricao` possui `@ManyToOne` para `Evento`; cada registro tem um ID automático. A solicitação informa `eventoId`, e a resposta contém o objeto `evento`. O status inicial é `CONFIRMADA`, definido pelo Service. Os campos de texto têm limite de 255 caracteres; quantidades positivas (estoque inicial aceita zero). Os DTOs e a entidade não são a mesma coisa.

## 4. Regras de negócio

Evento ativo, e soma de participantes de inscrições CONFIRMADAS não pode superar a capacidade. Cancelamento libera vagas.

- PUT preserva ID e status. Neste exercício, só se altera registro nos estados CONFIRMADA.
- A entidade principal precisa existir e estar ativa; registros inexistentes retornam 404, período/capacidade simples inválidos retornam 400 e conflitos de disponibilidade/transição retornam 409.
- PATCH altera somente o status, sem excluir. As transições aceitas estão no Service.
- Os filtros são opcionais e combináveis. Lista sem resultados retorna `[]`.
- A consulta agrega registros nos status relevantes e ignora o ID atualizado. No POST, zero é a sentinela para não ignorar nenhum registro real.

## 5. Rotas e testes no Postman

Base: `http://localhost:8080`. Authentication: Basic Auth, usuário `avaliador`, senha `senai123` (somente para estudo local). A rota `/status` é pública. POST e PUT: Body → raw → JSON. GET e PATCH: sem Body.

| Método | URL | Esperado |
|---|---|---|
| `GET` | `/status` | 200 (público) |
| `POST` | `/eventos` | 201 |
| `GET` | `/eventos` | 200 |
| `GET` | `/eventos/{id}` | 200 |
| `POST` | `/inscricoes` | 201 |
| `GET` | `/inscricoes` | 200 |
| `GET` | `/inscricoes/{id}` | 200 |
| `GET` | `/inscricoes?eventoId=1&status=CONFIRMADA` | 200 |
| `PUT` | `/inscricoes/{id}` | 200 |
| `PATCH` | `/inscricoes/{id}/cancelamento` | 200 se status permitido |

### Teste 1 — cadastrar Evento

`POST /eventos` → 201. Exemplo:

```json
{
  "nome": "Palestra Java",
  "dataEvento": "2026-12-20T19:00:00",
  "capacidade": 5,
  "ativo": true
}
```

### Teste 2 — cadastrar Inscricao

`POST /inscricoes` → 201. Use o ID retornado pelo teste 1 (o exemplo pressupõe banco novo, ID 1).

```json
{
  "participante": "Maria Silva",
  "emailParticipante": "maria@email.com",
  "quantidade": 2,
  "eventoId": 1
}
```

### Teste 3 — atualizar

`PUT /inscricoes/1` → 200. Use o ID da entidade secundária que foi criada.

```json
{
  "participante": "Maria Silva (atualizado)",
  "emailParticipante": "maria@email.com",
  "quantidade": 2,
  "eventoId": 1
}
```

### Teste 4 — consultar e filtrar

`GET /inscricoes`; `GET /inscricoes/1`; `GET /inscricoes?eventoId=1`; `GET /inscricoes?status=CONFIRMADA`; `GET /inscricoes?eventoId=1&status=CONFIRMADA`. Todos → 200.

### Teste 5 — mudar status

`PATCH /inscricoes/1/cancelamento` → 200, sem JSON. Resposta esperada:

```json
{
  "id": 1,
  "status": "CANCELADA"
}
```

Repita a mesma operação → 409. Para outras transições, use registros novos no status apropriado.

### Testes negativos

- `GET /status` sem autenticação → 200 e `{"status":"online"}`.
- GET de rota protegida sem credenciais → 401. No Postman, retire também qualquer header Authorization.
- POST com campo obrigatório ausente ou inválido → 400.
- GET ou PUT de ID inexistente → 404 (use corpo válido no PUT).
- Repita cadastros até ultrapassar a disponibilidade (ou envie quantidade superior ao limite, se houver) → 409. Faça isso antes de liberar o registro.

O arquivo `postman_collection.json` contém requisições importáveis. Execute-as em ordem, em banco recém-criado; os IDs padrão são 1, e os testes de cadastro atualizam as variáveis automaticamente. Cada requisição contém uma checagem simples de status HTTP. Testes negativos adicionais podem ser feitos manualmente.

## 6. Comandos rápidos

| Ação | Windows PowerShell | Mac/Linux |
|---|---|---|
| Executar | `mvn clean spring-boot:run` | `mvn clean spring-boot:run` |
| Compilar | `mvn clean compile` | `mvn clean compile` |
| Empacotar | `mvn clean package` | `mvn clean package` |
| Parar servidor | Ctrl+C | Ctrl+C |
| PostgreSQL | `psql -U postgres -d postgres` | `psql -U postgres -d postgres` |
| Gerar Maven Wrapper (opcional) | `mvn wrapper:wrapper -Dtype=only-script` | `mvn wrapper:wrapper -Dtype=only-script` |
| Rodar após gerar wrapper | `.\mvnw.cmd clean spring-boot:run` | `./mvnw clean spring-boot:run` |

No `psql`: `\l` lista bancos, `\c NOME_DO_BANCO` conecta, `\dt` lista tabelas, `\q` sai. Se psql não estiver no PATH, utilize o SQL Shell ou pgAdmin.

## 7. Escopo e limites

Exercício didático: sem frontend, JWT, paginação, cadastro de usuários ou testes JUnit. HTTP Basic foi escolhido para estudo local; produção exige HTTPS e outra gestão de credenciais. As validações de disponibilidade foram projetadas para requisições sequenciais; transações não eliminam corridas de concorrência entre requisições simultâneas. Os exemplos precisam de execução no seu ambiente para validação real com PostgreSQL e Maven. Não utilize material gerado por IA durante a prova se as regras não permitirem.
