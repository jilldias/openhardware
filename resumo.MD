# OpenHardware — Resumo de Estudos e Desenvolvimento

Este documento reúne os conceitos, tecnologias, ferramentas, decisões arquiteturais e funcionalidades estudadas durante o desenvolvimento do projeto OpenHardware.

Seu objetivo é servir como material de consulta e registro de aprendizado, documentando não apenas o que foi implementado, mas também os fundamentos teóricos e técnicos por trás de cada decisão.

O documento será atualizado incrementalmente, acompanhando a evolução da API.

---

# 1. Fundamentos do Projeto

## 1.1. Objetivo

O OpenHardware é uma API destinada à catalogação e organização de informações sobre hardware, dispositivos, drivers, distribuições Linux, kernels e compatibilidade entre componentes.

## 1.2. Tecnologias utilizadas

| Tecnologia | Finalidade |
|---|---|
| Java 21 | Linguagem de programação. |
| Spring Boot | Framework para desenvolvimento da aplicação. |
| Spring for GraphQL | Exposição da API por meio de GraphQL. |
| Spring Data JPA | Abstração para operações de persistência. |
| Hibernate | Implementação de ORM. |
| PostgreSQL | Banco de dados relacional. |
| Maven | Gerenciamento de dependências e build. |
| Docker | Containerização dos serviços. |
| JUnit 5 | Testes automatizados. |
| Mockito | Simulação de dependências nos testes. |
| Git | Controle de versão. |

---

# 2. Arquitetura e Organização

*Seção destinada aos conceitos arquiteturais, padrões e responsabilidades das camadas.*

- Arquitetura Modular Monolith.
- Separação por domínio.
- Separação em camadas.
- Domain-Driven Design (DDD).
- Clean Architecture.
- SOLID.
- Dependency Inversion Principle (DIP).
- Repository Pattern.
- Ports and Adapters (Hexagonal Architecture).

---

# 3. Java

*Conceitos da linguagem utilizados durante a implementação.*

- Classes e objetos.
- Encapsulamento.
- Modificadores de acesso.
- Construtores.
- Atributos `final`.
- Imutabilidade.
- Records.
- Enums.
- Interfaces.
- Generics.
- Optional.
- UUID.
- Tratamento de exceções.
- Streams e Collections.

---

# 4. Spring Boot

*Conceitos e funcionalidades do framework.*

- Injeção de dependência.
- Inversão de controle (IoC).
- Beans.
- Configuração da aplicação.
- Component scanning.
- Configuração por propriedades.
- Validação.
- Spring Data JPA.
- Spring for GraphQL.

---

# 5. Modelagem de Domínio

*Conceitos relacionados à representação das entidades e regras de negócio.*

## 5.1. Device

Representa um equipamento físico individual.

Atributos definidos:

- `id`: identificador UUID.
- `deviceType`: tipo do dispositivo.
- `manufacturer`: fabricante.
- `model`: modelo.
- `description`: descrição.
- `serialNumber`: número de série.
- `createdAt`: data de criação.

## 5.2. DeviceType

Enum responsável por representar os tipos de dispositivos aceitos pelo sistema.

Valores implementados:

- DESKTOP
- LAPTOP
- SERVER
- TABLET
- SMARTPHONE
- WORKSTATION
- OTHER

## 5.3. Regras de domínio

- Identificador gerado automaticamente.
- Data de criação gerada automaticamente.
- Tipo do dispositivo obrigatório.
- Campos textuais opcionais.
- Normalização de textos.
- Rejeição de tipo nulo.

---

# 6. Camada de Aplicação

*Responsável pela execução dos casos de uso e coordenação das operações do sistema.*

## 6.1. Commands

Objetos responsáveis por transportar os dados necessários para executar uma operação.

### CreateDeviceCommand

Representa os dados necessários para solicitar a criação de um dispositivo.

Implementado utilizando Java Record.

## 6.2. Use Cases

Representam as operações que o sistema disponibiliza.

### CreateDeviceUseCase

Responsável por:

1. Receber o comando de criação.
2. Construir um objeto `Device`.
3. Solicitar ao repositório que persista o dispositivo.
4. Retornar o dispositivo resultante.

---

# 7. Persistência de Dados

*Conceitos relacionados à comunicação entre a aplicação e o banco de dados.*

- Banco de dados relacional.
- PostgreSQL.
- JDBC.
- ORM.
- JPA.
- Hibernate.
- Entidades de persistência.
- Mapeamento objeto-relacional.
- Migrations.
- Flyway.
- Transações.
- Repository Pattern.
- Adapters de persistência.

## 7.1. DeviceRepository

Contrato definido no domínio para abstrair a persistência de dispositivos.

Operações implementadas:

- `save(Device device)`: solicita o armazenamento de um dispositivo.
- `findById(UUID id)`: consulta um dispositivo pelo identificador.

A implementação concreta ficará na camada de infraestrutura.

---

# 8. API GraphQL

*Seção destinada aos conceitos e funcionalidades da interface de comunicação da API.*

- GraphQL.
- Schema Definition Language (SDL).
- Types.
- Queries.
- Mutations.
- Resolvers.
- Data Fetchers.
- Scalars.
- Enums.
- Input Types.
- Tratamento de erros.
- Paginação.
- Relacionamentos.

---

# 9. Testes Automatizados

*Conceitos e técnicas utilizados para verificar o comportamento da aplicação.*

## 9.1. Testes unitários

Verificam unidades isoladas do código, como classes e métodos, buscando garantir que apresentem o comportamento esperado.

## 9.2. JUnit 5

Framework utilizado para estruturar e executar testes automatizados.

### `@Test`

Identifica um método como teste.

### Asserções

| Asserção | Finalidade |
|---|---|
| `assertEquals()` | Verifica igualdade entre valores. |
| `assertNotNull()` | Verifica se um valor não é nulo. |
| `assertNull()` | Verifica se um valor é nulo. |
| `assertSame()` | Verifica identidade entre referências. |
| `assertThrows()` | Verifica se uma operação lança uma exceção. |

## 9.3. Padrão AAA

Organização dos testes em três etapas:

- **Arrange:** preparação dos dados e dependências.
- **Act:** execução da operação.
- **Assert:** verificação do resultado.

## 9.4. Mockito

Biblioteca utilizada para simular dependências durante os testes.

| Recurso | Finalidade |
|---|---|
| `@Mock` | Cria um objeto simulado. |
| `@InjectMocks` | Cria a classe testada e injeta os mocks. |
| `@ExtendWith(MockitoExtension.class)` | Integra Mockito ao JUnit 5. |
| `when()` | Configura o comportamento de um mock. |
| `thenReturn()` | Define um retorno fixo. |
| `thenAnswer()` | Define uma resposta dinâmica. |
| `any()` | Argument matcher para aceitar argumentos compatíveis. |
| `verify()` | Verifica se uma interação ocorreu. |
| `times()` | Define a quantidade esperada de chamadas. |

## 9.5. Testes implementados

### DeviceTest

Testes das regras do modelo de domínio:

- Criação com dados válidos.
- Geração de UUID.
- Geração automática da data de criação.
- Campos opcionais nulos.
- Normalização de textos.
- Conversão de textos vazios em null.
- Rejeição de tipo nulo.

### CreateDeviceUseCaseTest

Testes do caso de uso de criação:

- Construção do dispositivo a partir do comando.
- Interação com `DeviceRepository`.
- Retorno do dispositivo fornecido pelo repositório.

*Os cenários devem ser registrados como concluídos somente após sua implementação e execução bem-sucedida.*

## 9.6. Execução

Comando utilizado para executar os testes:

```bash
./mvnw clean test
```

---

# 10. Docker e Ambiente de Desenvolvimento

*Conceitos relacionados à infraestrutura local do projeto.*

- Containers.
- Imagens.
- Docker Compose.
- Volumes.
- Redes.
- Variáveis de ambiente.
- Arquivos `.env`.
- Persistência de dados em containers.
- Healthchecks.

---

# 11. Git e Controle de Versão

*Conceitos relacionados ao versionamento e colaboração.*

- Repositórios.
- Commits.
- Branches.
- Merge.
- Rebase.
- Pull Requests.
- Resolução de conflitos.
- Conventional Commits.
- `.gitignore`.

---

# 12. Segurança e Qualidade

*Conceitos que serão estudados conforme a API evoluir.*

- Validação de entradas.
- Tratamento de exceções.
- Autenticação.
- Autorização.
- Segurança de credenciais.
- Logs.
- Observabilidade.
- Tratamento de dados sensíveis.
- Análise estática.
- Qualidade de código.

---

# 13. Referências e Materiais de Estudo

Espaço para registrar livros, artigos científicos, documentação oficial, vídeos, repositórios e outros materiais utilizados durante o desenvolvimento.

| Tema | Referência | Tipo |
|---|---|---|
| Java | [Documentação oficial Java](https://docs.oracle.com/en/java/) | Documentação |
| Spring Boot | [Spring Boot Reference](https://docs.spring.io/spring-boot/reference/) | Documentação |
| GraphQL | [GraphQL Documentation](https://graphql.org/learn/) | Documentação |
| PostgreSQL | [PostgreSQL Documentation](https://www.postgresql.org/docs/) | Documentação |
| JUnit | [JUnit 5 User Guide](https://junit.org/junit5/docs/current/user-guide/) | Documentação |
| Mockito | [Mockito Documentation](https://javadoc.io/doc/org.mockito/mockito-core/latest/org/mockito/Mockito.html) | Documentação |
| Docker | [Docker Documentation](https://docs.docker.com/) | Documentação |

---

# 14. Histórico de Atualizações

| Data | Atualização |
|---|---|
| 2026-12-27 | Estrutura inicial da documentação de estudos e desenvolvimento do OpenHardware. Registro dos conceitos de Java, arquitetura, aplicação, persistência, GraphQL e testes já introduzidos. |

---

