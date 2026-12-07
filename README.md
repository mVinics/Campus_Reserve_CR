# Campus Reserve

Sistema web para cadastro, consulta e reserva de salas e ambientes acadêmicos.

O projeto foi desenvolvido com uma arquitetura separada entre back-end e front-end. O back-end disponibiliza uma API REST responsável pelas regras de negócio, persistência de dados, autenticação e autorização. O front-end consome essa API e fornece a interface de interação para usuários e administradores.

## Tecnologias utilizadas

### Back-end

- Java
- Spring Boot
- Spring Web
- Spring Data JPA
- Spring Security
- OAuth2 Resource Server
- JWT
- BCrypt
- PostgreSQL
- Flyway
- Maven

### Front-end

- Angular
- TypeScript
- HTML
- CSS
- RxJS
- Angular Router
- Angular Signals

## Banco de dados

O sistema utiliza PostgreSQL.

O versionamento e a criação da estrutura do banco são realizados automaticamente pelo Flyway.

Os scripts de migration estão localizados em:

```text
src/main/resources/db/migration
```

As migrations são executadas automaticamente durante a inicialização do back-end.

## Configuração do banco de dados

Primeiramente, crie um banco PostgreSQL chamado:

```text
campus_reserve
```

Exemplo:

```sql
CREATE DATABASE campus_reserve;
```

Depois, configure o arquivo:

```text
src/main/resources/application.properties
```

Exemplo:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/campus_reserve
spring.datasource.username=postgres
spring.datasource.password=admin
```

Altere o usuário e a senha conforme a configuração do PostgreSQL instalado na máquina.

O Hibernate está configurado para validar a estrutura existente:

```properties
spring.jpa.hibernate.ddl-auto=validate
```

A criação e evolução das tabelas é responsabilidade do Flyway.

## Estrutura principal do banco

O sistema possui as seguintes entidades principais:

- Usuário
- Sala
- Recurso
- Reserva

### Usuário

Representa os usuários do sistema.

Principais informações:

- nome;
- e-mail;
- senha;
- perfil;
- situação ativa/inativa.

Perfis disponíveis:

```text
ADMIN
PROFESSOR
ALUNO
```

### Sala

Representa os espaços que podem ser reservados.

Tipos disponíveis:

```text
SALA
LABORATORIO
AUDITORIO
```

Status disponíveis:

```text
DISPONIVEL
INDISPONIVEL
MANUTENCAO
```

### Recurso

Representa equipamentos ou recursos pertencentes a uma sala.

Exemplos:

- projetor;
- computadores;
- quadro branco.

Uma sala pode possuir vários recursos.

### Reserva

Relaciona um usuário a uma sala em determinado período.

Status possíveis:

```text
PENDENTE
APROVADA
REJEITADA
CANCELADA
CONCLUIDA
```

O sistema impede reservas conflitantes para uma mesma sala.

## Autenticação

A API utiliza autenticação baseada em JWT.

O login é realizado através de:

```http
POST /auth/login
```

Exemplo de requisição:

```json
{
  "email": "admin@campus.com",
  "senha": "Admin@123"
}
```

Quando as credenciais são válidas, a API retorna um token JWT.

Exemplo:

```json
{
  "token": "eyJ..."
}
```

Nas rotas protegidas, o token deve ser enviado através do header:

```http
Authorization: Bearer <token>
```

O JWT contém informações como:

- e-mail do usuário;
- identificador do usuário;
- perfil;
- data de emissão;
- data de expiração.

As senhas dos usuários são armazenadas utilizando BCrypt.

## Usuário inicial

O projeto possui um administrador inicial criado pelas migrations do Flyway.

```text
E-mail: admin@campus.com
Senha: Admin@123
Perfil: ADMIN
```

Esse usuário pode ser utilizado para acessar as funcionalidades administrativas do sistema.

## Funcionalidades

### Usuário comum

Usuários autenticados podem:

- consultar salas;
- consultar detalhes de uma sala;
- visualizar os recursos disponíveis em uma sala;
- criar reservas;
- consultar suas próprias reservas;
- cancelar suas próprias reservas;
- realizar logout.

### Administrador

O administrador possui as funcionalidades comuns e também pode:

- consultar todas as reservas;
- aprovar reservas;
- rejeitar reservas;
- cadastrar salas;
- editar salas;
- excluir salas;
- cadastrar recursos;
- editar recursos;
- excluir recursos;
- consultar usuários;
- desativar usuários.

O administrador não pode desativar a própria conta.

## Regras de reserva

Para uma reserva ser criada:

- a sala deve existir;
- a sala deve estar disponível;
- a data inicial deve ser anterior à data final;
- as datas devem estar no futuro;
- a quantidade de participantes não pode ultrapassar a capacidade da sala;
- não pode existir conflito de horário com outra reserva pendente ou aprovada.

Uma nova reserva é criada inicialmente com status:

```text
PENDENTE
```

O administrador pode posteriormente aprovar ou rejeitar a solicitação.

## Executando o back-end

### Pré-requisitos

É necessário possuir:

- Java compatível com o projeto;
- Maven;
- PostgreSQL.

Entre na pasta do back-end e execute:

```bash
mvn spring-boot:run
```

Caso utilize o Maven Wrapper no Windows:

```bash
mvnw.cmd spring-boot:run
```

Ou:

```bash
./mvnw spring-boot:run
```

O servidor será iniciado em:

```text
http://localhost:8080
```

Durante a inicialização, o Flyway executará automaticamente as migrations pendentes.

## Executando o front-end

### Pré-requisitos

É necessário possuir:

- Node.js;
- npm;
- Angular CLI.

Entre na pasta do front-end e instale as dependências:

```bash
npm install
```

Depois execute:

```bash
ng serve
```

ou:

```bash
npm start
```

O front-end será disponibilizado em:

```text
http://localhost:4200
```

O back-end deve estar em execução na porta `8080`.

## Comunicação entre front-end e back-end

Durante o desenvolvimento, o sistema utiliza:

```text
Front-end:
http://localhost:4200

Back-end:
http://localhost:8080
```

O back-end possui configuração CORS permitindo requisições originadas do front-end Angular.

O front-end utiliza um interceptor HTTP para adicionar automaticamente o token JWT às requisições protegidas.

## Rotas principais da API

### Autenticação

```http
POST /auth/login
```

### Usuários

```http
POST   /api/usuarios
GET    /api/usuarios
DELETE /api/usuarios/{id}
```

### Salas

```http
GET    /api/salas
GET    /api/salas/{id}
POST   /api/salas
PUT    /api/salas/{id}
DELETE /api/salas/{id}
```

### Recursos

```http
GET    /api/recursos
GET    /api/recursos/{id}
GET    /api/recursos/sala/{salaId}
POST   /api/recursos
PUT    /api/recursos/{id}
DELETE /api/recursos/{id}
```

### Reservas

```http
POST  /api/reservas
GET   /api/reservas
GET   /api/reservas/minhas
GET   /api/reservas/{id}

PATCH /api/reservas/{id}/cancelar
PATCH /api/reservas/{id}/aprovar
PATCH /api/reservas/{id}/rejeitar
```

## Segurança e autorização

As permissões são controladas tanto no back-end quanto no front-end.

O back-end utiliza Spring Security para realizar a proteção efetiva dos endpoints.

O front-end utiliza:

- `authGuard`;
- `adminGuard`;
- interceptor JWT.

Os guards auxiliam na navegação, mas a autorização real permanece sob responsabilidade do back-end.

## Tratamento de erros

A API possui tratamento centralizado de exceções.

Entre os principais códigos HTTP utilizados estão:

```text
400 - requisição inválida
401 - usuário não autenticado
403 - usuário sem permissão
404 - recurso não encontrado
409 - conflito
422 - regra de negócio inválida
```

O front-end apresenta as mensagens retornadas pela API quando aplicável.

## Testes

Os endpoints podem ser testados utilizando Postman, Insomnia ou ferramenta similar.

A coleção utilizada na entrega deve possuir testes para:

- autenticação;
- usuários;
- salas;
- recursos;
- reservas;
- autenticação sem token;
- autorização por perfil;
- conflito de reservas;
- regras de capacidade;
- cancelamento;
- aprovação;
- rejeição.

## Estrutura geral

```text
Campus Reserve

├── Back-end
│   ├── config
│   ├── controller
│   ├── dto
│   ├── exception
│   ├── model
│   ├── repository
│   ├── security
│   ├── service
│   └── db/migration
│
└── Front-end
    ├── core
    │   ├── guards
    │   ├── interceptors
    │   └── services
    │
    ├── features
    │   ├── auth
    │   ├── salas
    │   ├── reservas
    │   └── admin
    │
    └── models
```

## Considerações finais

O Campus Reserve foi desenvolvido para centralizar o gerenciamento de salas, recursos e reservas de ambientes acadêmicos.

A aplicação utiliza uma arquitetura cliente-servidor, com API REST em Spring Boot, interface em Angular, persistência em PostgreSQL, migrations com Flyway e autenticação baseada em JWT.
