# EcoColeta

API RESTful para gestão sustentável de resíduos desenvolvida com Spring Boot, Oracle, Flyway e Docker.

## Objetivo

O projeto EcoColeta tem como objetivo auxiliar no controle de coleta e descarte de resíduos, permitindo o gerenciamento de tipos de resíduos, pontos de coleta e registros de coleta.

## Tecnologias utilizadas

- Java 21
- Spring Boot
- Spring Data JPA
- Spring Security
- Oracle Database
- Flyway
- Docker
- Maven
- Insomnia

## Funcionalidades

### Tipo de Resíduo
- Cadastrar tipo de resíduo
- Listar tipos de resíduos
- Buscar tipo de resíduo por ID
- Atualizar tipo de resíduo
- Excluir tipo de resíduo

### Ponto de Coleta
- Cadastrar ponto de coleta
- Listar pontos de coleta
- Buscar ponto de coleta por ID
- Atualizar ponto de coleta
- Excluir ponto de coleta

### Coleta de Resíduo
- Cadastrar coleta de resíduo
- Listar coletas
- Buscar coleta por ID
- Atualizar coleta
- Excluir coleta

## Validações implementadas

O projeto utiliza Bean Validation com:
- @Valid
- @NotBlank
- @NotNull
- @Positive

## Tratamento de exceções

A aplicação possui tratamento global de exceções utilizando:
- GlobalExceptionHandler
- RecursoNaoEncontradoException

Respostas implementadas:
- 400 Bad Request
- 401 Unauthorized
- 404 Not Found

## Segurança

O projeto utiliza Spring Security com autenticação Basic Auth.

Regras de acesso:
- GET liberado sem autenticação
- POST, PUT e DELETE protegidos

## Banco de dados

Banco utilizado:
- Oracle Database

Migrações:
- Flyway

## Docker

### Gerar o JAR

```bash
.\mvnw.cmd clean package
```

### Criar imagem Docker

```bash
docker build -t ecocoleta .
```

### Executar container

```bash
docker run -p 8080:8080 ecocoleta
```

## Endpoints principais

### TipoResiduo
- GET /tiporesiduo
- GET /tiporesiduo/{id}
- POST /tiporesiduo
- PUT /tiporesiduo/{id}
- DELETE /tiporesiduo/{id}

### PontoColeta
- GET /pontocoleta
- GET /pontocoleta/{id}
- POST /pontocoleta
- PUT /pontocoleta/{id}
- DELETE /pontocoleta/{id}

### ColetaResiduo
- GET /coletaresiduo
- GET /coletaresiduo/{id}
- POST /coletaresiduo
- PUT /coletaresiduo/{id}
- DELETE /coletaresiduo/{id}

## Como testar

Os endpoints podem ser testados utilizando:
- Insomnia
- Postman

Para endpoints protegidos, utilize autenticação Basic Auth do Spring Security.

## Autor

Rafael Vanzele
FIAP - Análise e Desenvolvimento de Sistemas