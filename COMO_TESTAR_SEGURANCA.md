# Avaliação 4 — Segurança via Token JWT (Projeto Oficina Mecânica)

Implementação do Spring Security com autenticação stateless por token JWT,
seguindo as aulas (conteúdos 10, 12 e 13).

## Credenciais de teste
- **login:** `admin@oficina.com`
- **senha:** `123456`
- O token JWT **expira em 2 horas**.

---

## 1. Como subir a aplicação

### Pelo IntelliJ
- Pare qualquer execução anterior (quadrado vermelho ⏹).
- Rode a classe `Av03Application` (botão ▶).
- Aguarde no log: `Started Av03Application`.

### Pelo terminal
```bash
cd /Users/gabrielsgobbe/IdeaProjects/av_03
./mvnw spring-boot:run
```

> Se aparecer **"Port 8080 was already in use"**, já existe uma instância rodando.
> Pare-a (⏹ no IntelliJ) ou libere a porta:
> ```bash
> lsof -ti tcp:8080 | xargs kill
> ```

---

## 2. Rotas disponíveis

| Método | Rota | Precisa token? | Descrição |
|--------|------|----------------|-----------|
| POST   | `/login` | ❌ | Autentica e devolve o token JWT |
| GET    | `/consertos` | ✅ | Lista consertos (paginado) |
| GET    | `/consertos/resumo` | ✅ | Lista resumida (só ativos) |
| GET    | `/consertos/{id}` | ✅ | Detalhe de um conserto |
| POST   | `/consertos` | ✅ | Cria um conserto |
| PUT    | `/consertos` | ✅ | Atualiza um conserto |
| DELETE | `/consertos/{id}` | ✅ | Exclusão lógica |

---

## 3. Testando no Postman

### Passo 1 — Login (pegar token)
- Método: **POST** · URL: `http://localhost:8080/login`
- Aba **Body** → **raw** → **JSON**:
```json
{
    "login": "admin@oficina.com",
    "senha": "123456"
}
```
- **Send** → copie o valor de `"token"` na resposta.

### Passo 2 — Acessar rota protegida
- Método: **GET** · URL: `http://localhost:8080/consertos`
- Aba **Authorization** → Type **Bearer Token** → cole o token.
- **Send** → deve retornar **200 OK** com a lista.

### (Opcional) Salvar o token automaticamente
Na requisição `/login`, aba **Tests**, cole:
```javascript
pm.environment.set("token", pm.response.json().token);
```
Nas outras rotas, use `{{token}}` no campo Bearer Token.

---

## 4. Roteiro de testes do slide (resultado esperado)

| # | Teste | Token | Esperado |
|---|-------|-------|----------|
| 1 | `GET /consertos` | sem | **403** |
| 2 | `GET /consertos` | inválido | **403** |
| 3 | `POST /login` (senha errada) | — | **403** |
| 4 | `POST /login` (senha certa) | — | **200** + token |
| 5 | `POST /consertos` (criar) | com | **201** |
| 6 | `GET /consertos` | com | **200** |
| 7 | `GET /consertos/{id}` | sem | **403** |
| 8 | `GET /consertos/{id}` | com | **200** |
| 9 | `PUT /consertos` | com | **200** |
| 10| `DELETE /consertos/{id}` | com | **204** |

Exemplo de body para **criar** conserto (POST `/consertos`):
```json
{
    "dataEntrada": "10/06/2026",
    "mecanico": { "nome": "Joao Silva", "anosExperiencia": 8 },
    "veiculo": { "marca": "Fiat", "modelo": "Uno", "ano": "2010", "cor": "azul" }
}
```

Exemplo de body para **atualizar** conserto (PUT `/consertos`):
```json
{
    "id": 1,
    "dataSaida": "12/06/2026",
    "nomeMecanico": "Carlos",
    "anosExperienciaMecanico": 10
}
```

---

## 5. Arquivos criados/alterados na implementação

**Pacote `usuario`:**
- `Usuario.java` — entidade que implementa `UserDetails`
- `UsuarioRepository.java` — `findByLogin(...)`
- `AutenticacaoService.java` — `UserDetailsService`
- `AutenticacaoController.java` — endpoint `/login`
- `DadosAutenticacao.java`, `DadosTokenJWT.java` — DTOs

**Pacote `security`:**
- `SecurityConfigurations.java` — stateless, BCrypt, ordem dos filtros
- `PW3TokenService.java` — gera e valida o JWT
- `SecurityFilter.java` — lê o header `Bearer` e autentica a cada requisição

**Outros:**
- `pom.xml` — dependências `spring-boot-starter-security` e `com.auth0:java-jwt`
- `application.properties` — segredo do JWT via variável de ambiente
- `db/migration/V5__create_table_usuarios.sql` — tabela `usuarios`
- `db/migration/V6__insere_usuario_admin.sql` — usuário de teste
