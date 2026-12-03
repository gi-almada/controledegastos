# Controle de Gastos com Spring Boot e HTMX (v1)

Atividade 02 — FATEC — GTI

Sistema simples de controle de gastos pessoais: cadastrar, listar e excluir lançamentos sem recarregar a página, usando **Spring Boot 3**, **Spring Data JPA**, **H2 em memória**, **Thymeleaf** e **HTMX**.

## Funcionalidades

| ID | Requisito | Como foi atendido |
|---|---|---|
| RF01 | Cadastrar gastos (descrição, valor em reais e data) | Formulário com `hx-post="/gastos"` |
| RF02 | Listar os gastos em ordem cronológica com valor formatado e total | `GET /gastos`, ordenado por data, valores em `R$ 0,00` e total no rodapé |
| RF03 | Excluir um gasto sem recarregar a página | Botão com `hx-delete="/gastos/{id}"` |
| RNF01 | Interface reativa sem SPA | O HTMX troca só o fragmento `tabela-gastos` (`hx-target`) |
| RNF02 | Banco H2 em memória | Configurado em `application.properties` |

## Tecnologias

- Java 21
- Spring Boot 3.5 (Web, Data JPA, Thymeleaf, DevTools)
- H2 Database (em memória)
- HTMX 2
- JUnit 5 + MockMvc

## Estrutura

```
src/main/java/br/com/controledegastos/
├── ControleDeGastosApplication.java   # classe principal
├── controller/
│   ├── GastoController.java           # rotas /gastos (listar, criar, excluir)
│   └── HomeController.java            # redireciona "/" para "/gastos"
├── model/
│   └── Gasto.java                     # entidade JPA (id, descricao, valor, data)
└── repository/
    └── GastoRepository.java           # acesso ao banco (Spring Data JPA)

src/main/resources/
├── application.properties             # configuração do H2
└── templates/gastos/index.html        # tela com formulário + tabela (fragmento HTMX)
```

## Rotas

| Método | Rota | Retorno |
|---|---|---|
| GET | `/gastos` | Página completa |
| POST | `/gastos` | Fragmento `tabela-gastos` atualizado |
| DELETE | `/gastos/{id}` | Fragmento `tabela-gastos` atualizado |

## Como executar

Linux/macOS:

```bash
./mvnw spring-boot:run
```

Windows (PowerShell):

```powershell
.\mvnw.cmd spring-boot:run
```

Depois acesse **http://localhost:8080/gastos**.

Para ver os dados direto no banco: **http://localhost:8080/h2-console** (JDBC URL `jdbc:h2:mem:gastosdb`, usuário `sa`, sem senha).

> Como o banco é em memória, os dados são apagados sempre que a aplicação é reiniciada.

## Testes

```bash
./mvnw test
```

Os testes conferem se a página abre, se o cadastro e a exclusão funcionam e se o total é somado corretamente.

## Próximas versões

- v2: edição dinâmica e tema claro/escuro
- v3: paginação, saldo em tempo real e Bean Validation
- v4: trabalho em equipe com backlog, sprints e Git Flow
