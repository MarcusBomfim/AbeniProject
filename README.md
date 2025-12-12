# Sistema de Cadastro de Usuários - AbeniProject

## Resumo do Projeto
O **AbeniProject** é um sistema de cadastro e login de usuários desenvolvido como parte de um projeto de aprendizado em Java e Spring Boot.  
O sistema permite que usuários se registrem e façam login, com senhas protegidas usando hashing BCrypt.  
O objetivo é proporcionar uma aplicação simples, segura e funcional para gerenciamento de usuários.

## Tecnologias Utilizadas
- **Linguagem de Programação:** Java 25
- **Frameworks:**
  - Spring Boot 4
  - Spring Web (REST API)
  - Spring Data JPA
  - Spring Security (para criptografia de senha)
- **Banco de Dados:** PostgreSQL
- **Criptografia:** BCrypt para hashing de senhas
- **Front-end:** HTML, CSS, JavaScript (para testes do cadastro/login)
- **Dependências Auxiliares:** HikariCP (conexão com banco), Jakarta Persistence (JPA/Hibernate)

## Estrutura do Projeto
- **Model:** `Usuario.java` → representa a entidade do usuário no banco de dados
- **Repository:** `UsuarioRepository.java` → interface para persistência dos dados
- **Controller:** `AuthController.java` → endpoints `/auth/register` e `/auth/login`

## Endpoints Disponíveis
### Cadastro
