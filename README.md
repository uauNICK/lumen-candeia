# Lúmen Candeia

API REST para gerenciamento de estoque. Controla o que entra, o que sai, quando sai e quanto sobra, mantendo o histórico das movimentações. Também impede que vendas simultâneas retirem a mesma unidade duas vezes.

## Funcionalidades

- Cadastro e listagem de categorias e produtos
- Entrada e saída de estoque, sem permitir saldo negativo
- Histórico de movimentações com data e hora
- Validação dos dados no cadastro de produtos
- Controle de concorrência com bloqueio otimista (`@Version`)

## Tecnologias

Java 25, Spring Boot 4, Spring Data JPA, H2 (em memória), Bean Validation, Lombok e JUnit.

## Como executar

Pré-requisito: JDK 25.

```bash
git clone https://github.com/uauNICK/lumen-candeia.git
cd lumen-candeia
./mvnw spring-boot:run     # se o projeto usa Maven (tem pom.xml)
./gradlew bootRun          # se o projeto usa Gradle (tem build.gradle)
```

A API sobe em `http://localhost:8080`. Os dados são apagados ao reiniciar.

## Endpoints

| Método | Rota | O que faz |
|---|---|---|
| POST | `/categorias` | Cadastra categoria |
| GET | `/categorias` | Lista categorias |
| POST | `/produtos` | Cadastra produto |
| GET | `/produtos` | Lista produtos |
| POST | `/produtos/{id}/entrada?quantidade=5` | Registra entrada |
| POST | `/produtos/{id}/saida?quantidade=1` | Registra saída |
| GET | `/movimentacoes` | Lista o histórico |

## Venda simultânea

Se duas saídas disputam a última unidade, apenas uma é aceita. O teste `VendaSimultaneaTest` reproduz essa situação.

## Próximos passos

- Registrar o estoque inicial no histórico
- PostgreSQL com Flyway
- Documentação com Swagger
- Docker
- Autenticação com Spring Security
