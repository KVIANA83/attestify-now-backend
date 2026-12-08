# Attestify-Now

### Sistema de gerenciamento e entrega de atestados para instituições educacionais

![Status](https://img.shields.io/badge/status-em%20desenvolvimento-yellow)
![Java](https://img.shields.io/badge/Java-21-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2.4-brightgreen)
![MySQL](https://img.shields.io/badge/MySQL-8.0-blue)
![API REST](https://img.shields.io/badge/API-REST-lightgrey)

## Sobre o projeto

O **Attestify-Now** é um sistema desenvolvido para auxiliar instituições educacionais no gerenciamento da entrega e do acompanhamento de atestados médicos de alunos, professores e demais profissionais da comunidade escolar.

A proposta é centralizar o recebimento dos documentos, facilitar o acompanhamento das solicitações e permitir que os administradores acompanhem os atestados submetidos para validação.

O projeto busca contribuir para a organização dos processos administrativos das instituições de ensino, reduzindo a dependência de procedimentos manuais e proporcionando maior controle das informações.

## Objetivos

- Centralizar o gerenciamento de atestados em uma aplicação.
- Permitir o cadastro e gerenciamento de alunos, profissionais e administradores.
- Organizar o registro e o acompanhamento dos atestados.
- Disponibilizar informações sobre o status de cada solicitação.
- Facilitar o trabalho administrativo das instituições educacionais.

## Funcionalidades implementadas

A versão atual contempla os seguintes módulos:

### Usuários
- Cadastro e gerenciamento de usuários.
- Organização dos perfis de acesso.
- Consulta de informações cadastradas.

### Alunos
- Cadastro de alunos.
- Listagem e consulta por identificação e nome.
- Busca por turma.
- Atualização e exclusão de registros.

### Profissionais
- Cadastro de professores e demais profissionais da instituição.
- Listagem e consulta por identificação e nome.
- Busca por cargo.
- Atualização e exclusão de registros.

### Administradores
- Cadastro de administradores escolares.
- Listagem e consulta por identificação e nome.
- Busca por cargo.
- Atualização e exclusão de registros.

### Atestados
- Cadastro de atestados.
- Consulta individual e listagem.
- Armazenamento do caminho do arquivo.
- Registro das datas de solicitação e entrega.
- Definição inicial do status como `PENDENTE`.
- Atualização e exclusão de registros.

### Autenticação
- Endpoint de login.
- Busca de usuário pelo login.
- Verificação das credenciais.
- Validação de campos obrigatórios.

## Status dos atestados

A aplicação possui os seguintes estados previstos:

| Status | Descrição |
|---|---|
| `EM_ANDAMENTO` | Processo em andamento |
| `PENDENTE` | Aguardando validação |
| `ACEITO` | Atestado aceito |
| `CANCELADO` | Atestado cancelado |

## Tecnologias utilizadas

| Tecnologia | Aplicação |
|---|---|
| Java 21 | Linguagem de programação |
| Spring Boot 3.2.4 | Desenvolvimento do backend |
| Spring Data JPA | Persistência e acesso aos dados |
| Hibernate | Mapeamento objeto-relacional |
| MySQL 8.0 | Banco de dados utilizado na versão atual |
| H2 | Banco de dados utilizado durante o desenvolvimento |
| Docker Desktop | Ambiente opcional para execução do MySQL em container |
| Maven | Gerenciamento de dependências e build |
| Lombok | Redução de código repetitivo |
| Jakarta Validation | Validação de dados |
| Postman | Testes manuais dos endpoints REST |
| Git e GitHub | Versionamento e hospedagem do código |

## Banco de dados e ambiente de desenvolvimento

Durante o desenvolvimento, foram utilizadas diferentes abordagens para configuração do banco de dados.

O H2 foi uma alternativa utilizada pela facilidade de configuração e por dispensar a instalação de um servidor externo quando executado em memória.

Posteriormente, foram realizadas tentativas de configuração com PostgreSQL e Oracle Database. Devido às dificuldades encontradas durante esses testes, a versão atual passou a utilizar MySQL 8.0.

Durante a configuração do ambiente, foram identificados problemas de conexão com o MySQL instalado localmente, que comprometiam a inicialização da aplicação Spring Boot e o funcionamento dos endpoints REST.

Para facilitar a configuração e a execução do banco, foi utilizado o Docker Desktop com um container MySQL 8.0.

**Observação:** o Docker não é uma dependência obrigatória da aplicação. Ele foi utilizado como recurso para facilitar o ambiente de desenvolvimento. O requisito é disponibilizar um servidor MySQL acessível e corretamente configurado, ou adaptar a configuração para outro banco compatível.

## Arquitetura do projeto

O backend segue uma organização em camadas, separando as responsabilidades da aplicação:

- **Controller:** recebe as requisições HTTP e disponibiliza os endpoints.
- **Service:** concentra as regras de negócio.
- **Repository:** realiza o acesso e a persistência dos dados.
- **Model:** representa as entidades do banco de dados.
- **DTO:** organiza os dados utilizados na comunicação entre a API e os clientes.
- **Exceptions:** concentra o tratamento de exceções e erros da aplicação.

A aplicação utiliza Spring Data JPA e Hibernate para o mapeamento das entidades e seus relacionamentos.

## Testes realizados

Os endpoints foram testados manualmente utilizando o Postman.

### Operações CRUD

Foram realizados testes de:

- GET: listagem e consulta de registros.
- POST: criação de registros.
- PUT: atualização de informações.
- DELETE: exclusão de registros.

Os módulos de usuários, alunos, profissionais, administradores e atestados passaram pelos testes funcionais realizados.

### Testes de autenticação

Também foram realizados testes para os seguintes cenários:

- Login com credenciais válidas.
- Tentativa de login com senha incorreta.
- Envio de senha vazia.
- Tentativa de autenticação com usuário inexistente.

As respostas foram verificadas de acordo com os cenários de sucesso e falha.

### Validações e integridade dos dados

Durante os testes, também foram verificados:

- Campos obrigatórios.
- Consultas por identificadores.
- Pesquisas por nome, cargo e turma.
- Atualização e exclusão de registros.
- Restrições de integridade do banco de dados.

Os testes foram realizados com dados fictícios em ambiente local.

## Próximas melhorias e implementações

O Attestify-Now continua em desenvolvimento. Entre as melhorias planejadas para as próximas etapas estão:

- Aprimoramento da segurança e proteção das credenciais.
- Evolução do processo de autenticação e controle de acesso.
- Implementação e aprimoramento do fluxo de validação dos atestados.
- Evolução do gerenciamento e armazenamento dos arquivos enviados.
- Aprimoramento das consultas e dos filtros.
- Ampliação do tratamento de erros e validações.
- Desenvolvimento de uma interface frontend para interação com a API.
- Ampliação dos testes automatizados.

Essas melhorias serão implementadas gradualmente, respeitando a proposta original do sistema.

## Como executar o projeto

### Pré-requisitos

- JDK 21.
- Maven.
- MySQL 8.0 ou outro banco compatível, com configuração adequada.
- Git.
- Docker Desktop (opcional, caso queira executar o MySQL em container).

### 1. Clonar o repositório

```bash
git clone https://github.com/KVIANA83/attestify-now-backend.git
```

### 2. Acessar a pasta do projeto

```bash
cd attestify-now-backend/Attestify-Now
```

### 3. Configurar o banco de dados

Configure as propriedades de conexão do MySQL no arquivo `application.properties`.

Exemplo de configuração:

```properties
spring.datasource.url=jdbc:mysql://localhost:3307/attestify_now
spring.datasource.username=SEU_USUARIO
spring.datasource.password=SUA_SENHA

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

server.port=8081
```

Ajuste a porta e as credenciais conforme a configuração do seu ambiente.

**Importante:** não publique senhas, credenciais ou informações pessoais no repositório.

### 4. Compilar o projeto

```bash
mvn clean compile
```

### 5. Executar a aplicação

```bash
mvn spring-boot:run
```

A aplicação estará disponível, conforme a configuração apresentada, em:

```text
http://localhost:8081
```

## Endpoints principais

| Módulo | Endpoint base |
|---|---|
| Usuários | `/usuario` |
| Alunos | `/alunos` |
| Profissionais | `/profissionais` |
| Administradores | `/administradores` |
| Atestados | `/atestados` |
| Login | `/login` |

Os caminhos específicos podem ser consultados nos respectivos controllers.

## Demonstração

Os testes funcionais foram realizados no Postman, utilizando requisições HTTP para verificar o comportamento dos endpoints e a persistência das informações no banco de dados.

*Espaço reservado para adicionar capturas de tela das requisições e respostas da API.*

## Contexto de desenvolvimento

O Attestify-Now é um projeto pessoal de desenvolvimento backend, criado inicialmente durante meu processo de aprendizagem sobre APIs REST e posteriormente retomado para evolução técnica e aprimoramento da aplicação.

A retomada do projeto envolve a revisão da estrutura existente, evolução da persistência de dados, organização das camadas, resolução de problemas de configuração do ambiente, testes dos endpoints e aperfeiçoamento das funcionalidades.

Este projeto representa uma oportunidade de aplicar conhecimentos de Java, Spring Boot, bancos de dados relacionais, desenvolvimento de APIs REST e versionamento de código em uma solução com finalidade prática.

## Autoria

**Desenvolvido por Karine Viana Caldas.**

Projeto de estudo e desenvolvimento de backend com Java e Spring Boot.

---

*Attestify-Now — organização e gerenciamento de atestados no ambiente educacional.*