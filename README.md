# Controle Financeiro Razão

Sistema web para controle financeiro pessoal, permitindo o registro de receitas e despesas, organização por categorias e contas, e acompanhamento do saldo e histórico de lançamentos — como um "razão" contábil simplificado para uso pessoal.

## Funcionalidades

- Cadastro de contas (ex: carteira, conta corrente, poupança)
- Cadastro de categorias de receitas e despesas
- Registro de lançamentos financeiros (entradas e saídas)
- Consulta de saldo por conta
- Filtros por período, categoria e tipo de lançamento
- Relatórios e visão consolidada das finanças
- Autenticação de usuário

> Funcionalidades em desenvolvimento — esta lista será atualizada conforme o projeto evolui.

## Tecnologias utilizadas

**Backend**
- Java 21
- Spring Boot
- Spring Data JPA
- Spring Security (autenticação/autorização)
- Maven

**Banco de dados**
- PostgreSQL

**Frontend**
- (a definir — ex: React)

**Outros**
- Swagger/OpenAPI (documentação da API)
- Flyway (versionamento do banco de dados)

## Documentação de modelagem

- [Diagrama de Classes](./docs/diagrama-classes.png) — modelagem das entidades do domínio
- [DER (Diagrama de Entidade-Relacionamento)](./docs/der.png) — modelo relacional do banco de dados

## Como executar o projeto

### Pré-requisitos

- JDK 21
- Maven 3.8+
- PostgreSQL instalado e em execução
- (Node.js, se for rodar o frontend)

### Backend

```bash
# Clonar o repositório
git clone <url-do-repositorio>
cd controle-financeiro-razao

# Configurar o banco de dados
# Edite o arquivo src/main/resources/application.properties com suas credenciais:
spring.datasource.url=jdbc:postgresql://localhost:5432/controle_financeiro
spring.datasource.username=seu_usuario
spring.datasource.password=sua_senha

# Rodar as migrations (Flyway) e iniciar a aplicação
mvn spring-boot:run
```

A API estará disponível em `http://localhost:8080`.

### Documentação da API

Após iniciar o backend, a documentação Swagger estará disponível em:
`http://localhost:8080/swagger-ui.html`

### Frontend

```bash
cd frontend
npm install
npm start
```

A aplicação estará disponível em `http://localhost:3000`.

## Configuração de ambiente

| Variável | Descrição | Exemplo |
|---|---|---|
| `DB_URL` | URL de conexão do banco | `jdbc:postgresql://localhost:5432/controle_financeiro` |
| `DB_USERNAME` | Usuário do banco | `postgres` |
| `DB_PASSWORD` | Senha do banco | `senha123` |
| `JWT_SECRET` | Chave secreta para tokens JWT | `sua-chave-secreta` |

## Testes

```bash
mvn test
```

## Como contribuir

1. Faça um fork do projeto
2. Crie uma branch para sua feature (`git checkout -b feature/nome-da-feature`)
3. Commit suas alterações (`git commit -m 'Adiciona nova feature'`)
4. Faça push para a branch (`git push origin feature/nome-da-feature`)
5. Abra um Pull Request

## Licença

Este projeto está sob a licença MIT. Veja o arquivo [LICENSE](./LICENSE) para mais detalhes.