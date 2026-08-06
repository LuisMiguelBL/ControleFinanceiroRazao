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

# Razão 💰

Sistema web de controle financeiro pessoal desenvolvido com o objetivo de praticar e aplicar conceitos de desenvolvimento de aplicações web.

## 🐳 Executando o projeto com Docker

O projeto possui um ambiente Docker configurado para facilitar a execução da aplicação, criando automaticamente todos os serviços necessários.

A arquitetura do ambiente contém os seguintes containers:

- **Frontend** → Interface web da aplicação
- **Backend** → API desenvolvida utilizando Spring Boot
- **PostgreSQL** → Banco de dados da aplicação
- **PgAdmin** → Ferramenta para gerenciamento do banco de dados

### Estrutura dos containers

```
razao
│
├── frontend-1
│   └── Aplicação frontend
│
├── backend-1
│   └── API Spring Boot
│
├── db-1
│   └── PostgreSQL
│
└── pgadmin-1
    └── Gerenciamento do banco de dados
```

---

## Pré-requisitos

Antes de iniciar o projeto, é necessário possuir instalado:

- [Docker](https://www.docker.com/)
- Docker Compose (incluso nas versões atuais do Docker Desktop)

Para verificar se o Docker está instalado:

```bash
docker --version
```

E para verificar o Docker Compose:

```bash
docker compose version
```

---

## 🚀 Executando o projeto

Primeiramente, clone o repositório:

```bash
git git@github.com:LuisMiguelBL/ControleFinanceiroRazao.git
```

Acesse a pasta do projeto:

```bash
cd razao
```

Execute o comando abaixo para criar as imagens e iniciar todos os containers:

```bash
docker compose up --build
```

O Docker irá:

1. Criar as imagens do frontend e backend;
2. Iniciar o banco PostgreSQL;
3. Iniciar o PgAdmin;
4. Executar a API Spring Boot;
5. Disponibilizar a aplicação frontend.

---

## Executando em segundo plano

Caso queira iniciar os containers sem manter o terminal aberto:

```bash
docker compose up --build -d
```

O parâmetro `-d` executa os containers em modo background.

---

## Verificando os containers

Para visualizar os containers ativos:

```bash
docker compose ps
```

ou:

```bash
docker ps
```

A saída deverá apresentar os serviços:

```
razao
├── db-1
├── pgadmin-1
├── backend-1
└── frontend-1
```

---

## 🌐 Acessando a aplicação

Após todos os containers iniciarem, a aplicação estará disponível nos endereços configurados no `docker-compose.yml`.

Exemplo:

```
Frontend:
http://localhost:3000

Backend:
http://localhost:8080

PgAdmin:
http://localhost:5050
```

> Caso as portas sejam alteradas no arquivo `docker-compose.yml`, utilize as portas configuradas no projeto.

---

## 🗄️ Banco de dados PostgreSQL

O banco de dados é criado automaticamente pelo Docker.

Configuração padrão:

```
Banco: appdb
Usuário: postgres
Senha: postgres
Porta: 5432
```

O volume Docker garante que os dados sejam persistidos mesmo após reiniciar os containers.

---

## 🔍 Acessando o PgAdmin

O PgAdmin é disponibilizado para facilitar a visualização e gerenciamento do banco PostgreSQL.

Ao acessar:

```
http://localhost:5050
```

Utilize as credenciais configuradas no `docker-compose.yml`.

Depois, configure a conexão com o PostgreSQL utilizando:

```
Host:
db

Porta:
5432

Banco:
appdb

Usuário:
postgres

Senha:
postgres
```

---

## 🛑 Parando a aplicação

Para parar todos os containers:

```bash
docker compose down
```

Esse comando encerra os serviços, mas mantém os volumes criados.

---

## 🔄 Reconstruindo os containers

Caso sejam feitas alterações no código e seja necessário reconstruir as imagens:

```bash
docker compose up --build
```

Para reconstruir e executar em segundo plano:

```bash
docker compose up --build -d
```

---

## 📦 Tecnologias utilizadas

### Backend
- Java
- Spring Boot
- Spring Data JPA
- Spring Security
- PostgreSQL

### Frontend
- HTML
- CSS
- JavaScript

### Infraestrutura
- Docker
- Docker Compose
- PostgreSQL
- PgAdmin