# API de criação de usuário (Spring Boot + Bean Validation + Swagger)

## Como executar

Requisitos: Java 17+ e Maven (ou uma IDE que importe projetos Maven).

```
mvn spring-boot:run
```

- API: `http://localhost:8080`
- Swagger (interface interativa): `http://localhost:8080/swagger-ui.html`
- Documentação em JSON (OpenAPI): `http://localhost:8080/v3/api-docs`

## Endpoint

`POST /usuarios`

```json
{ "nome": "Maria Silva", "idade": 30 }
```

| Situação                                      | Status | Resposta                                   |
|-----------------------------------------------|--------|--------------------------------------------|
| Dados válidos                                 | 201    | `{"id":1,"nome":"Maria Silva","idade":30}` |
| Nome com menos de 3 caracteres ou ausente     | 400    | Mensagem de erro por campo                 |
| Idade zero, negativa ou ausente               | 400    | Mensagem de erro por campo                 |
| JSON malformado ou com tipo errado            | 400    | Mensagem de corpo inválido                 |

## Validações

- `nome`: `@NotNull` e `@Size(min = 3)`
- `idade`: `@NotNull` e `@Positive`

## Idempotência

Repetir a mesma requisição (mesmo nome e idade) **não cria um usuário duplicado**: a API devolve o mesmo
usuário, com o mesmo `id`. Nenhuma outra requisição altera o estado da API.

## Testando com curl

```
curl -i -X POST http://localhost:8080/usuarios -H "Content-Type: application/json" -d '{"nome":"Maria Silva","idade":30}'
curl -i -X POST http://localhost:8080/usuarios -H "Content-Type: application/json" -d '{"nome":"Maria Silva","idade":30}'
curl -i -X POST http://localhost:8080/usuarios -H "Content-Type: application/json" -d '{"nome":"Jo","idade":-5}'
```
