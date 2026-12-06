# rt-service

* Springboot v4.1.2
* Java 25
* MySQL

* Nicolas Massuda <@massudesu>
* Lucca Monteiro de Sa <@dev-LuccaMonteiro>

## Rodar localmente

1. Crie o banco: `CREATE DATABASE resttail;` (usuário/senha padrão: `root`/`root`, troque com `DB_USER` e `DB_PASSWORD`).
2. Rode com o perfil `dev` (define o segredo do JWT, o admin e dados de demonstração):

```
SPRING_PROFILES_ACTIVE=dev ./mvnw spring-boot:run
```

Na IDE, basta adicionar a variável de ambiente `SPRING_PROFILES_ACTIVE=dev` na configuração de execução.

Contas criadas no perfil `dev`:

| Perfil | E-mail | Senha |
| --- | --- | --- |
| Admin | admin@resttail.com | admin12345 |
| Funcionário | camila@resttail.com | func12345 |
| Cliente | juliana@email.com | cliente123 |

Swagger: http://localhost:8080/swagger-ui.html

## Variáveis de ambiente (produção)

| Variável | Descrição |
| --- | --- |
| `DB_URL` | URL JDBC do banco |
| `DB_USER` / `DB_PASSWORD` | credenciais do banco |
| `JWT_SECRET` | segredo do token, mínimo 32 caracteres (obrigatório) |
| `ADMIN_EMAIL` / `ADMIN_PASSWORD` | admin criado na primeira inicialização (sem senha, uma é gerada e aparece no log) |
| `CORS_ORIGINS` | URL do front, ex.: `https://rt-web.vercel.app` (várias separadas por vírgula) |
| `SEED_DEMO` | `true` para popular dados de demonstração |

## Endpoints principais

| Método | Rota | Acesso |
| --- | --- | --- |
| POST | `/auth/login` | público |
| POST | `/auth/register` | público (cria cliente) |
| GET/PUT | `/me` | qualquer usuário logado |
| GET/POST | `/tutors` (lista e cadastro manual) | admin e funcionário |
| GET/PUT | `/tutors/{id}` | admin e funcionário |
| GET | `/pets/overview`, `/pets/overview/{id}` | admin e funcionário |
| POST | `/pets/register` (pet vinculado a um tutor) | admin e funcionário |
| GET/PUT | `/me/address` | cliente |
| GET/POST | `/me/pets` | cliente |
| GET | `/dashboard` | admin e funcionário |
| GET/POST | `/admin/employees` | admin |
| PATCH | `/admin/employees/{id}/active` | admin |
| demais CRUDs | `/clients`, `/pets`, ... | admin e funcionário |
| `/users`, `/employees` | CRUD genérico | admin |
