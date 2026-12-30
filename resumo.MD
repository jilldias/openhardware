# OpenHardware — Resumo de Estudos e Desenvolvimento

Este documento reúne os conceitos, tecnologias, ferramentas, decisões arquiteturais e funcionalidades estudadas durante o desenvolvimento do projeto OpenHardware.

Seu objetivo é servir como material de consulta e registro de aprendizado, documentando não apenas o que foi implementado, mas também os fundamentos teóricos e técnicos por trás de cada decisão.

O documento será atualizado incrementalmente, acompanhando a evolução da API. Os tópicos são classificados conforme seu estágio: implementados, estudados ou planejados.

---

# 1. Fundamentos do Projeto

## 1.1. Objetivo

O OpenHardware é uma API destinada à catalogação e organização de informações sobre hardware, dispositivos, drivers, distribuições Linux, kernels e compatibilidade entre componentes.

O projeto busca construir uma base estruturada de informações que permita relacionar equipamentos físicos a características de hardware, suporte de drivers e compatibilidade com diferentes ambientes Linux.

Além de seu objetivo funcional, o OpenHardware também é um projeto de estudo para aprofundar conhecimentos em Java, Spring Boot, GraphQL, persistência de dados, arquitetura de software e desenvolvimento de APIs.

## 1.2. Tecnologias utilizadas

| Tecnologia | Finalidade |
|---|---|
| Java 21 | Linguagem de programação. |
| Spring Boot | Framework para desenvolvimento da aplicação. |
| Spring for GraphQL | Exposição da API por meio de GraphQL. |
| Spring Data JPA | Abstração para operações de persistência. |
| Hibernate | Implementação de ORM utilizada pelo JPA. |
| PostgreSQL 17 | Banco de dados relacional. |
| Maven | Gerenciamento de dependências e build. |
| Docker | Containerização dos serviços. |
| Docker Compose | Orquestração do ambiente local. |
| Flyway | Controle de versões do esquema do banco de dados. |
| JUnit 5 | Testes automatizados. |
| Mockito | Simulação de dependências nos testes. |
| Git | Controle de versão. |

## 1.3. Escopo funcional planejado

Os principais domínios previstos para o projeto são:

- Device: equipamentos físicos individuais.
- Hardware: componentes e características de hardware.
- Driver: informações sobre drivers.
- Distribution: distribuições Linux.
- Kernel: versões e informações de kernels.
- Compatibility: relações de compatibilidade entre dispositivos, componentes e ambientes.
- ProbeReport: possíveis relatórios de identificação e diagnóstico de hardware.

O desenvolvimento acontece incrementalmente, começando pelo módulo Device.

---

# 2. Arquitetura e Organização

## 2.1. Arquitetura Modular Monolith

O projeto utiliza a abordagem de Modular Monolith.

Um monólito modular é uma aplicação executada como uma única unidade de implantação, mas organizada internamente em módulos com responsabilidades delimitadas.

Essa abordagem permite:

- Separar os domínios da aplicação.
- Reduzir o acoplamento entre funcionalidades.
- Organizar o código por responsabilidade.
- Facilitar testes e manutenção.
- Preservar a possibilidade de evolução arquitetural.

Diferentemente de uma arquitetura de microsserviços, os módulos não precisam ser implantados ou executados como aplicações independentes.

## 2.2. Organização por domínio

A estrutura principal utiliza o domínio como ponto de organização.

Exemplo do módulo Device:

```text
device/
├── domain/
├── application/
└── infrastructure/
```

Essa organização aproxima os elementos técnicos das funcionalidades que representam.

## 2.3. Separação em camadas

### Domain

Representa o núcleo do domínio e concentra os conceitos e contratos fundamentais da aplicação.

Responsabilidades:

- Modelos de domínio.
- Regras de negócio.
- Interfaces de repositório.
- Invariantes do domínio.

### Application

Coordena a execução das operações disponibilizadas pelo sistema.

Responsabilidades:

- Casos de uso.
- Commands.
- Orquestração das operações.
- Comunicação com os contratos do domínio.

### Infrastructure

Contém os detalhes técnicos necessários para conectar a aplicação a sistemas externos.

Responsabilidades:

- Persistência.
- Implementações de repositórios.
- Mapeamento entre objetos.
- Integração com GraphQL.
- Comunicação com o banco de dados.

## 2.4. Conceitos arquiteturais estudados

| Conceito | Objetivo |
|---|---|
| Domain-Driven Design (DDD) | Organizar o desenvolvimento em torno do domínio do negócio. |
| Clean Architecture | Separar responsabilidades e proteger as regras centrais dos detalhes externos. |
| SOLID | Conjunto de princípios para melhorar a organização e manutenção do código. |
| Dependency Inversion Principle (DIP) | Fazer módulos de alto nível dependerem de abstrações. |
| Repository Pattern | Abstrair o acesso e a persistência dos dados. |
| Ports and Adapters | Separar o núcleo da aplicação dos mecanismos externos de comunicação. |

Esses conceitos orientam a organização do projeto. Sua aplicação deve ser avaliada conforme a implementação evolui, sem presumir que todos os padrões estejam integralmente aplicados.

---

# 3. Java

Conceitos da linguagem utilizados durante a implementação.

## 3.1. Orientação a objetos

- Classes e objetos.
- Encapsulamento.
- Modificadores de acesso.
- Construtores.
- Atributos `final`.
- Imutabilidade.
- Interfaces.
- Herança e composição.

## 3.2. Recursos da linguagem

- Records.
- Enums.
- Generics.
- Optional.
- UUID.
- Tratamento de exceções.
- Streams e Collections.
- API de datas e horários (`java.time`).

## 3.3. Conceitos aplicados no Device

### Imutabilidade

O modelo `Device` utiliza atributos `private final` e não disponibiliza setters.

Isso impede alterações diretas nos atributos depois da construção do objeto.

A imutabilidade ajuda a preservar a consistência do modelo e reduz efeitos colaterais.

### UUID

O identificador do dispositivo utiliza `java.util.UUID`.

UUID significa Universally Unique Identifier e representa um identificador de 128 bits.

No modelo, o identificador é gerado automaticamente durante a criação de um novo dispositivo.

### Enum

`DeviceType` utiliza um enum para restringir os tipos de dispositivos aceitos.

Isso evita representar tipos conhecidos por meio de strings arbitrárias.

### Optional

`Optional<T>` representa a possibilidade de um resultado estar presente ou ausente.

É utilizado no contrato de consulta individual do repositório:

```java
Optional<Device> findById(UUID id);
```

### Normalização de strings

Os campos textuais opcionais passam por normalização:

- Valores `null` permanecem nulos.
- Strings vazias ou compostas apenas por espaços são convertidas para `null`.
- Espaços nas extremidades são removidos com `strip()`.

Essa operação mantém os dados mais consistentes.

---

# 4. Spring Boot

Conceitos e funcionalidades do framework.

## 4.1. Conceitos fundamentais

- Injeção de dependência.
- Inversão de controle (IoC).
- Beans.
- Component scanning.
- Configuração da aplicação.
- Configuração por propriedades.
- Configuração de serviços.
- Spring Data JPA.
- Spring for GraphQL.

## 4.2. Injeção de dependência

A aplicação utiliza injeção de dependência por construtor.

Exemplo:

```java
@Service
public class CreateDeviceUseCase {

    private final DeviceRepository deviceRepository;

    public CreateDeviceUseCase(DeviceRepository deviceRepository) {
        this.deviceRepository = deviceRepository;
    }
}
```

O Spring identifica o componente e fornece a implementação compatível da dependência durante a criação do Bean.

Essa abordagem facilita testes e reduz o acoplamento com implementações concretas.

## 4.3. Anotações utilizadas

| Anotação | Finalidade |
|---|---|
| `@Service` | Identifica um componente da camada de aplicação. |
| `@Repository` | Identifica componentes relacionados à persistência. |
| `@Component` | Declara um componente gerenciado pelo Spring. |
| `@SpringBootApplication` | Configura a inicialização principal da aplicação. |
| `@MutationMapping` | Associa um método Java a uma Mutation GraphQL. |
| `@QueryMapping` | Associa um método Java a uma Query GraphQL. |
| `@Argument` | Associa um argumento GraphQL a um parâmetro Java. |

---

# 5. Modelagem de Domínio

Conceitos relacionados à representação das entidades e regras de negócio.

## 5.1. Device

Representa um equipamento físico individual.

O conceito de Device não representa necessariamente um modelo comercial, mas uma unidade física de equipamento que pode ser identificada individualmente.

### Atributos

| Atributo | Tipo | Descrição |
|---|---|---|
| `id` | UUID | Identificador único do dispositivo. |
| `deviceType` | DeviceType | Tipo do dispositivo. |
| `manufacturer` | String | Fabricante. |
| `model` | String | Modelo. |
| `description` | String | Descrição. |
| `serialNumber` | String | Número de série. |
| `createdAt` | Instant | Data e horário de criação. |

### Características da implementação

- Atributos privados e finais.
- Construtor para criação de novos dispositivos.
- Construtor para reconstrução de dispositivos existentes.
- Geração automática de UUID.
- Geração automática de data de criação.
- Validação de atributos obrigatórios.
- Normalização de campos textuais opcionais.
- Ausência de setters.

O construtor de reconstrução permite recuperar um dispositivo persistido preservando seu identificador e sua data original de criação.

## 5.2. DeviceType

Enum responsável por representar os tipos de dispositivos aceitos pelo sistema.

Valores implementados:

- `DESKTOP`
- `LAPTOP`
- `SERVER`
- `TABLET`
- `SMARTPHONE`
- `WORKSTATION`
- `OTHER`

## 5.3. Regras de domínio

- O identificador não pode ser nulo.
- O tipo do dispositivo é obrigatório.
- A data de criação não pode ser nula.
- Campos textuais são opcionais.
- Textos opcionais são normalizados.
- A criação de um dispositivo gera UUID e data automaticamente.
- A reconstrução preserva o identificador e a data de criação originais.

---

# 6. Camada de Aplicação

Responsável pela execução dos casos de uso e coordenação das operações do sistema.

## 6.1. Commands

Objetos responsáveis por transportar os dados necessários para executar uma operação.

### CreateDeviceCommand

Representa os dados necessários para solicitar a criação de um dispositivo.

### UpdateDeviceCommand

Representa os dados necessários para solicitar a atualização de um dispositivo, incluindo seu identificador.

Os Commands são objetos de entrada da camada de aplicação e ajudam a separar os dados recebidos da interface externa dos objetos de domínio.

Na implementação atual, são classes imutáveis tradicionais.

## 6.2. Use Cases

Os Use Cases representam as operações que o sistema disponibiliza.

### CreateDeviceUseCase

Responsável por:

1. Receber os dados de criação.
2. Construir um objeto `Device`.
3. Solicitar ao repositório que persista o dispositivo.
4. Retornar o dispositivo resultante.

### FindDeviceByIdUseCase

Responsável por:

1. Receber um UUID.
2. Consultar o repositório.
3. Retornar um `Optional<Device>`.

### ListDevicesUseCase

Responsável por solicitar ao repositório a listagem dos dispositivos cadastrados.

Retorna uma coleção de objetos `Device`.

### UpdateDeviceUseCase

Responsável por:

1. Receber um `UpdateDeviceCommand`.
2. Consultar o dispositivo pelo identificador.
3. Verificar se o dispositivo existe.
4. Reconstruir o objeto preservando o UUID e a data de criação.
5. Aplicar os novos valores.
6. Solicitar a persistência do dispositivo atualizado.
7. Retornar o resultado.

Se o dispositivo não existir, o caso de uso lança uma `IllegalArgumentException`.

A operação atual possui semântica de substituição dos campos recebidos: valores opcionais nulos podem substituir os valores anteriormente armazenados.

### DeleteDeviceUseCase

Responsável por:

1. Receber o UUID do dispositivo.
2. Verificar se o dispositivo existe.
3. Solicitar ao repositório sua exclusão.
4. Retornar `true` quando a operação é concluída.

Se o dispositivo não existir, o caso de uso lança uma `IllegalArgumentException`.

## 6.3. Resumo dos casos de uso

| Caso de uso | Operação | Situação |
|---|---|---|
| CreateDeviceUseCase | Criar dispositivo | Implementado |
| FindDeviceByIdUseCase | Consultar por ID | Implementado |
| ListDevicesUseCase | Listar dispositivos | Implementado |
| UpdateDeviceUseCase | Atualizar dispositivo | Implementado |
| DeleteDeviceUseCase | Excluir dispositivo | Implementado |

---

# 7. Persistência de Dados

Conceitos relacionados à comunicação entre a aplicação e o banco de dados.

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

| Método | Responsabilidade |
|---|---|
| `save(Device device)` | Persistir um dispositivo. |
| `findById(UUID id)` | Consultar um dispositivo pelo identificador. |
| `findAll()` | Recuperar os dispositivos cadastrados. |
| `deleteById(UUID id)` | Excluir um dispositivo pelo identificador. |

A interface pertence ao domínio. Sua implementação concreta fica na infraestrutura.

## 7.2. SpringDataDeviceRepository

Interface da infraestrutura que estende `JpaRepository`.

Ela fornece operações de persistência disponibilizadas pelo Spring Data JPA, reduzindo a necessidade de implementar manualmente operações comuns.

## 7.3. DeviceEntity

Entidade de persistência que representa a estrutura do dispositivo no banco de dados.

É separada do modelo de domínio `Device`.

Essa separação permite que o modelo de negócio não dependa diretamente das particularidades do JPA e do Hibernate.

## 7.4. DeviceMapper

Responsável por converter objetos entre o domínio e a persistência:

- `Device` para `DeviceEntity`.
- `DeviceEntity` para `Device`.

O mapeamento de retorno utiliza o construtor de reconstrução do domínio, preservando o UUID e o `createdAt`.

## 7.5. DevicePersistenceAdapter

Implementa o contrato `DeviceRepository` utilizando os componentes do Spring Data JPA.

O adapter funciona como intermediário entre a camada de domínio e os mecanismos concretos de persistência.

## 7.6. Flyway e migrations

O Flyway é responsável pelo controle de versões do esquema do banco de dados.

A migration inicial:

```text
V1__create_devices_table.sql
```

Cria a tabela de dispositivos, incluindo:

- Chave primária UUID.
- Tipo do dispositivo.
- Fabricante.
- Modelo.
- Descrição.
- Número de série.
- Data de criação.
- Restrição para os valores permitidos de `device_type`.

O Hibernate está configurado para não gerenciar automaticamente a criação do esquema (`ddl-auto=none`), deixando essa responsabilidade para as migrations.

---

# 8. API GraphQL

Interface de comunicação utilizada para disponibilizar as operações da aplicação.

## 8.1. Conceitos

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

## 8.2. Schema do Device

O tipo `Device` representa a estrutura disponibilizada pela API.

```graphql
enum DeviceType {
    DESKTOP
    LAPTOP
    SERVER
    TABLET
    SMARTPHONE
    WORKSTATION
    OTHER
}

type Device {
    id: ID!
    deviceType: DeviceType!
    manufacturer: String
    model: String
    description: String
    serialNumber: String
    createdAt: String!
}
```

O símbolo `!` indica que um campo é obrigatório no schema GraphQL.

## 8.3. Input Types

Os tipos de entrada organizam os dados recebidos pelas operações.

```graphql
input CreateDeviceInput {
    deviceType: DeviceType!
    manufacturer: String
    model: String
    description: String
    serialNumber: String
}

input UpdateDeviceInput {
    id: ID!
    deviceType: DeviceType!
    manufacturer: String
    model: String
    description: String
    serialNumber: String
}
```

## 8.4. Queries implementadas

```graphql
type Query {
    device(id: ID!): Device
    devices: [Device!]!
}
```

| Query | Responsabilidade |
|---|---|
| `device` | Consultar um dispositivo pelo ID. |
| `devices` | Listar os dispositivos cadastrados. |

## 8.5. Mutations implementadas

```graphql
type Mutation {
    createDevice(input: CreateDeviceInput!): Device!
    updateDevice(input: UpdateDeviceInput!): Device!
    deleteDevice(id: ID!): Boolean!
}
```

| Mutation | Responsabilidade |
|---|---|
| `createDevice` | Criar um dispositivo. |
| `updateDevice` | Atualizar um dispositivo existente. |
| `deleteDevice` | Excluir um dispositivo pelo ID. |

## 8.6. DeviceGraphQLController

Responsável por conectar as operações GraphQL aos casos de uso da camada de aplicação.

O controller recebe os argumentos da API, converte os identificadores quando necessário e delega a execução aos respectivos Use Cases.

A regra de negócio permanece na camada de aplicação, evitando concentrar responsabilidades no controller.

---

# 9. Testes Automatizados

Conceitos e técnicas utilizados para verificar o comportamento da aplicação.

## 9.1. Testes unitários

Verificam unidades isoladas do código, como classes e métodos, buscando garantir que apresentem o comportamento esperado.

Os testes de casos de uso utilizam mocks para isolar a camada de aplicação de suas dependências.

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
- Conversão de textos vazios em `null`.
- Rejeição de tipo nulo.

### CreateDeviceUseCaseTest

Testes do caso de uso de criação:

- Construção do dispositivo a partir do comando.
- Interação com `DeviceRepository`.
- Retorno do dispositivo fornecido pelo repositório.

### FindDeviceByIdUseCaseTest

Testes de consulta individual:

- Consulta de dispositivo existente.
- Comportamento quando o dispositivo não é encontrado.

### ListDevicesUseCaseTest

Testes de listagem:

- Retorno dos dispositivos fornecidos pelo repositório.
- Comportamento quando a coleção está vazia.

### UpdateDeviceUseCaseTest

Testes de atualização:

- Atualização de um dispositivo existente.
- Preservação de identificador e data de criação.
- Tratamento de dispositivo inexistente.

### DeleteDeviceUseCaseTest

Testes de exclusão:

- Exclusão de dispositivo existente.
- Verificação da interação com o repositório.
- Tratamento de dispositivo inexistente.

### DeviceMapperTest

Testes de conversão entre o modelo de domínio e a entidade de persistência:

- Conversão de `Device` para `DeviceEntity`.
- Conversão de `DeviceEntity` para `Device`.
- Preservação dos dados durante o mapeamento.

## 9.6. Execução dos testes

Comando utilizado para executar a suíte de testes:

```bash
./mvnw clean test
```

O comando limpa os artefatos anteriores, compila o projeto e executa os testes automatizados.

## 9.7. Testes unitários e testes de integração

É importante distinguir os dois tipos:

- **Teste unitário:** verifica uma unidade isolada, normalmente utilizando mocks.
- **Teste de integração:** verifica a comunicação entre componentes reais, como aplicação, banco de dados e API.

Os testes unitários dos modelos, casos de uso e mapper já fazem parte do módulo.

As validações manuais das operações GraphQL também foram realizadas. Testes automatizados de integração para a API e para a persistência podem ser incorporados em uma etapa posterior.

---

# 10. Docker e Ambiente de Desenvolvimento

Conceitos relacionados à infraestrutura local do projeto.

- Containers.
- Imagens.
- Docker Compose.
- Volumes.
- Redes.
- Variáveis de ambiente.
- Arquivos `.env`.
- Persistência de dados em containers.
- Healthchecks.

## 10.1. Banco de dados

O PostgreSQL é executado em um container Docker.

Configurações utilizadas no ambiente de desenvolvimento:

| Item | Valor |
|---|---|
| Container | `openhardware-db` |
| Banco de dados | `openhardware` |
| Usuário da aplicação | `openhardware_app` |
| Banco | PostgreSQL 17 |

As credenciais são mantidas fora do versionamento por meio de variáveis de ambiente e arquivos protegidos pelo `.gitignore`.

---

# 11. Git e Controle de Versão

Conceitos relacionados ao versionamento e colaboração.

- Repositórios.
- Commits.
- Branches.
- Merge.
- Rebase.
- Pull Requests.
- Resolução de conflitos.
- Conventional Commits.
- `.gitignore`.

## 11.1. Conventional Commits

Padrão utilizado para organizar as mensagens de commit.

Estrutura:

```text
tipo(escopo): descrição
```

Tipos comuns:

| Tipo | Finalidade |
|---|---|
| `feat` | Nova funcionalidade. |
| `fix` | Correção de defeito. |
| `test` | Inclusão ou alteração de testes. |
| `docs` | Alterações na documentação. |
| `refactor` | Refatoração sem alteração funcional. |
| `chore` | Tarefas de manutenção. |

Exemplos utilizados no projeto:

```text
feat(device): implement device update use case
feat(device): implement device deletion use case
test(device): cover device reconstruction
docs(device): document device module implementation
```

Os commits devem representar mudanças pequenas e coerentes, facilitando a compreensão do histórico do projeto.

---

# 12. Segurança e Qualidade

Conceitos que serão estudados conforme a API evoluir.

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
- Testes de integração.
- Paginação.
- Tratamento padronizado de erros GraphQL.

---

# 13. Referências e Materiais de Estudo

Espaço para registrar livros, artigos científicos, documentação oficial, vídeos, repositórios e outros materiais utilizados durante o desenvolvimento.

| Tema | Referência | Tipo |
|---|---|---|
| Java | [Documentação oficial Java](https://docs.oracle.com/en/java/) | Documentação |
| Spring Boot | [Spring Boot Reference](https://docs.spring.io/spring-boot/reference/) | Documentação |
| Spring Data JPA | [Spring Data JPA Reference](https://docs.spring.io/spring-data/jpa/reference/) | Documentação |
| Spring GraphQL | [Spring for GraphQL](https://docs.spring.io/spring-graphql/reference/) | Documentação |
| GraphQL | [GraphQL Documentation](https://graphql.org/learn/) | Documentação |
| PostgreSQL | [PostgreSQL Documentation](https://www.postgresql.org/docs/) | Documentação |
| Flyway | [Flyway Documentation](https://documentation.red-gate.com/flyway) | Documentação |
| JUnit | [JUnit 5 User Guide](https://junit.org/junit5/docs/current/user-guide/) | Documentação |
| Mockito | [Mockito Documentation](https://javadoc.io/doc/org.mockito/mockito-core/latest/org/mockito/Mockito.html) | Documentação |
| Docker | [Docker Documentation](https://docs.docker.com/) | Documentação |

---

# 14. Histórico de Atualizações

| Data | Atualização |
|---|---|
| 2026-12-27 | Estrutura inicial da documentação de estudos e desenvolvimento do OpenHardware. Registro dos conceitos de Java, arquitetura, aplicação, persistência, GraphQL e testes já introduzidos. |
| 2026-12-30 | Documentação da implementação do módulo Device: modelo de domínio, operações CRUD, casos de uso, persistência com PostgreSQL, integração GraphQL e testes automatizados. |
