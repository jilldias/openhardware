# 🖥️ OpenHardware

**Uma API para explorar, documentar e compartilhar informações sobre compatibilidade de hardware com Linux.**

O OpenHardware é um projeto de estudo e desenvolvimento de uma API GraphQL utilizando Java e Spring Boot, inspirado na proposta do [Linux Hardware](https://linux-hardware.org/).

A iniciativa busca construir uma base estruturada de informações sobre dispositivos, componentes, drivers, distribuições Linux e versões do kernel, permitindo registrar configurações de hardware, consultar compatibilidade e documentar problemas encontrados em diferentes ambientes.

O projeto também funciona como laboratório prático para explorar arquitetura de software, modelagem de dados, persistência e desenvolvimento de APIs modernas.

---

## 🎯 Objetivos

- Catalogar dispositivos e componentes de hardware.
- Organizar informações sobre fabricantes, modelos e identificadores.
- Registrar drivers e suas relações com componentes.
- Documentar compatibilidade entre hardware, distribuições Linux e versões do kernel.
- Registrar relatórios (*hardware probes*) de configurações reais.
- Centralizar problemas conhecidos e possíveis soluções.
- Disponibilizar consultas flexíveis por meio de GraphQL.

## 🛠️ Tecnologias

| Tecnologia | Finalidade |
|---|---|
| Java 21 | Linguagem principal |
| Spring Boot | Framework da aplicação |
| Spring for GraphQL | API e consultas GraphQL |
| Spring Data JPA | Persistência de dados |
| Hibernate | Mapeamento objeto-relacional |
| PostgreSQL | Banco de dados |
| Maven | Gerenciamento de dependências |
| JUnit 5 | Testes automatizados |

## 🏗️ Arquitetura

O projeto utiliza uma arquitetura de **Monólito Modular (Modular Monolith)**, organizada por domínios de negócio.

Cada módulo possui responsabilidades próprias e separação interna entre API, aplicação, domínio e infraestrutura.

### Estrutura de diretórios

```text
com.openhardware/
│
├── OpenHardwareApplication.java
│
├── device/
│   ├── api/
│   │   └── graphql/
│   ├── application/
│   ├── domain/
│   │   ├── model/
│   │   └── repository/
│   └── infrastructure/
│       └── persistence/
│
├── hardware/
│   ├── api/
│   ├── application/
│   ├── domain/
│   └── infrastructure/
│
├── driver/
│   ├── api/
│   ├── application/
│   ├── domain/
│   └── infrastructure/
│
├── distribution/
│   ├── api/
│   ├── application/
│   ├── domain/
│   └── infrastructure/
│
├── kernel/
│   ├── api/
│   ├── application/
│   ├── domain/
│   └── infrastructure/
│
├── compatibility/
│   ├── api/
│   ├── application/
│   ├── domain/
│   └── infrastructure/
│
└── shared/
    ├── config/
    └── exception/
```

### Organização dos módulos

| Módulo | Responsabilidade |
|---|---|
| Device | Cadastro e gerenciamento de dispositivos |
| Hardware | Componentes e identificadores |
| Driver | Drivers e suporte a dispositivos |
| Distribution | Distribuições Linux |
| Kernel | Versões do kernel Linux |
| Compatibility | Registros e avaliações de compatibilidade |
| Shared | Configurações e componentes compartilhados |

### Camadas da aplicação

- **API:** comunicação com clientes através do GraphQL.
- **Application:** execução e orquestração dos casos de uso.
- **Domain:** entidades, regras de negócio e contratos.
- **Infrastructure:** implementações técnicas e persistência de dados.

A organização modular busca reduzir o acoplamento, preservar a independência dos domínios e facilitar a evolução da aplicação.

## 🔍 GraphQL

O GraphQL será utilizado como interface de consulta e manipulação dos dados.

Exemplo conceitual de consulta:

```graphql
query {
  device(id: "1") {
    model

    components {
      name
      vendor

      driver {
        name
      }
    }

    compatibility {
      distribution {
        name
      }

      kernel {
        version
      }

      status
    }
  }
}
```

A proposta é permitir consultas relacionadas e personalizadas, evitando a necessidade de múltiplos endpoints para recuperar informações conectadas.

## 📊 Hardware Probe

Uma das funcionalidades planejadas é o registro de relatórios de hardware (*Hardware Probes*).

Esses relatórios poderão reunir informações como:

- Processador e memória.
- Placas de vídeo e dispositivos de áudio.
- Adaptadores de rede.
- Dispositivos PCI e USB.
- Drivers identificados.
- Distribuição Linux e versão do kernel.

A intenção é construir uma base de conhecimento que permita consultar, comparar e analisar diferentes configurações de hardware.

## 🗺️ Roadmap

**Planejamento e arquitetura**
- Definição dos requisitos e domínios.
- Estruturação do monólito modular.
- Definição dos relacionamentos entre entidades.

**Infraestrutura**
- Configuração da conexão com PostgreSQL.
- Organização das configurações da aplicação.
- Configuração do versionamento do banco de dados.

**Desenvolvimento da API**
- Implementação do módulo Device.
- Modelagem e persistência das entidades.
- Configuração do Schema GraphQL.
- Implementação de Queries e Mutations.
- Desenvolvimento dos relacionamentos entre módulos.

**Funcionalidades**
- Catalogação de hardware e drivers.
- Cadastro de distribuições e versões do kernel.
- Registro de relatórios de hardware.
- Sistema de avaliação de compatibilidade.
- Registro de problemas conhecidos e soluções.

**Qualidade e entrega**
- Implementação de testes automatizados.
- Tratamento de erros e validações.
- Documentação da API.
- Containerização e deploy.

## 📚 Referências

Este projeto utiliza como referência conceitual:

- [Linux Hardware](https://linux-hardware.org/) — plataforma de coleta e compartilhamento de informações sobre hardware em sistemas Linux.
- [hw-probe](https://github.com/linuxhw/hw-probe) — ferramenta para coleta de informações de hardware e geração de relatórios.

O OpenHardware é uma implementação independente, desenvolvida com finalidade educacional. Não possui vínculo oficial com os projetos mencionados.

## 👨‍💻 Desenvolvimento

Desenvolvido por **Jillian Dias** como projeto de estudo em Engenharia de Software, Java, Spring Boot, GraphQL e arquitetura de aplicações.

O desenvolvimento utiliza a metodologia *Vibe Coding* de maneira incremental, com apoio de inteligência artificial para pesquisa, implementação, análise e compreensão das decisões técnicas.

**Status:** Em desenvolvimento 🚧
