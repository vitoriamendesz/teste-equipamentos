# Teste Técnico: Gestão de Equipamentos (Lode Manutenções)

Módulo simplificado para gerenciar equipamentos de poços artesianos e registrar
a necessidade de manutenção: API REST em Java/Spring Boot e interface em Vue 3.

## Tecnologias

- **Backend:** Java 17, Spring Boot 4, Spring Data JPA, Bean Validation
- **Frontend:** Vue 3 (Composition API) com Vite
- **Banco de dados:** PostgreSQL 16 (via Docker)
- **Testes:** JUnit 5 e Mockito
- **Versionamento:** Git, com commits no padrão Conventional Commits

## Estrutura

```
.
├── backend/              API REST (Spring Boot)
├── frontend/             Interface web (Vue 3)
└── docker-compose.yml    PostgreSQL
```

## Pré-requisitos

- Java 17 ou superior
- Node.js 18 ou superior
- Docker (para o PostgreSQL)

## Como executar

### 1. Banco de dados

```bash
docker compose up -d
```

O PostgreSQL sobe na porta **5433** (banco `equipamentos`, usuário e senha `postgres`).
A porta 5433 foi usada para não conflitar com um PostgreSQL local na 5432.

### 2. Backend

```bash
cd backend
./mvnw spring-boot:run
```

A API fica disponível em http://localhost:8080. A tabela é criada automaticamente.
Na primeira execução, 3 equipamentos de exemplo (um por status) são cadastrados automaticamente.

### 3. Frontend

```bash
cd frontend
npm install
npm run dev
```

Acesse http://localhost:5173.

## Testes

Os testes unitários não precisam do banco:

```bash
cd backend
./mvnw test
```

## Endpoints

| Método | Rota                        | Descrição                   | Resposta        |
| ------ | --------------------------- | --------------------------- | --------------- |
| GET    | `/equipamentos`             | Lista todos os equipamentos | 200             |
| GET    | `/equipamentos/{id}`        | Busca um equipamento        | 200 / 404       |
| POST   | `/equipamentos`             | Cadastra um equipamento     | 201 / 400       |
| PUT    | `/equipamentos/{id}`        | Atualiza um equipamento     | 200 / 400 / 404 |
| PATCH  | `/equipamentos/{id}/status` | Altera apenas o status      | 200 / 400 / 404 |
| DELETE | `/equipamentos/{id}`        | Remove um equipamento       | 204 / 404       |

Exemplo de corpo para `POST` e `PUT`:

```json
{
  "nome": "Bomba Submersa 01",
  "tipo": "BOMBA",
  "dataInstalacao": "2023-05-10",
  "status": "OPERACIONAL"
}
```

- **tipo:** `BOMBA`, `PAINEL`, `TUBULACAO`
- **status:** `OPERACIONAL`, `MANUTENCAO_NECESSARIA`, `CRITICO`

Exemplo de corpo para `PATCH /equipamentos/{id}/status`:

```json
{ "status": "CRITICO" }
```

Os erros seguem o formato `{ "status": 404, "mensagem": "Equipamento não encontrado: 999" }`.

## Decisões de projeto

- **Camadas:** controller → service → repository, com DTOs de entrada e saída (a entidade não é exposta diretamente).
- **Enums** para `tipo` e `status`, o que impede valores inválidos e é gravado como texto no banco.
- **Validação do nome:** feita no DTO (`@NotBlank`) e também no service, para que a regra seja testável com teste unitário puro.
- **Alteração de status:** método `alterarStatus` no service, exposto via `PATCH`. Rejeita status nulo e retorna 404 se o equipamento não existir.
- **Tratamento de erros centralizado** com `@RestControllerAdvice`.
- **CORS** liberado para `http://localhost:5173`.
- **Frontend:** a busca por nome é feita no cliente, em tempo real (sem chamar a API a cada tecla), ignorando maiúsculas e acentos. Cada status tem uma cor: verde (Operacional), amarelo (Manutenção necessária) e vermelho (Crítico).
- **Alteração de status pela interface:** cada card tem um seletor que chama `PATCH /equipamentos/{id}/status` e atualiza a tela na hora.

## Testes implementados (`EquipamentoServiceTest`)

1. Não cadastra equipamento sem nome (nulo ou em branco).
2. Altera o status corretamente e salva.
3. Rejeita status nulo.
4. Lança erro ao alterar o status de equipamento inexistente.

## Uso de ferramentas de IA

Utilizei ferramentas de IA como apoio ao desenvolvimento e à explicação de conceitos.
O código foi revisado, executado e testado por mim.

## Possíveis melhorias

- Formulário de cadastro/edição no frontend
- Paginação e filtros por tipo e status na API
- Testes de integração e testes do frontend
- Autenticação
