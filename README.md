# Sistema Web de Aluguel de Automóveis

Aplicação web desenvolvida em Java, Spring Boot, Thymeleaf e MongoDB Atlas para gerenciar clientes, veículos, agentes, pedidos de aluguel, contratos de locação e contratos de crédito.

---

## Status do Projeto

- Versão: Sprint 3
- Java 17+
- Spring Boot 3.x
- Thymeleaf
- MongoDB Atlas
- Maven

---

## Índice

- [Links Úteis](#links-úteis)
- [Sobre o Projeto](#sobre-o-projeto)
- [Funcionalidades Principais](#funcionalidades-principais)
- [Tecnologias Utilizadas](#tecnologias-utilizadas)
- [Arquitetura](#arquitetura)
- [Instalação e Execução](#instalação-e-execução)
- [Deploy](#deploy)
- [Estrutura de Pastas](#estrutura-de-pastas)
- [Demonstração](#demonstração)
- [Documentações Utilizadas](#documentações-utilizadas)
- [Autores](#autores)
- [Contribuição](#contribuição)

---

## Links Úteis

- **Aplicação Local:** http://localhost:8080

  Endereço padrão da aplicação quando executada localmente.

- **Modelos UML e Documentação:** Pasta `/docs`

  Contém os diagramas UML das Sprints 1, 2 e 3, além dos registros de evolução do projeto.

---

## Sobre o Projeto

O Sistema Web de Aluguel de Automóveis foi desenvolvido como projeto acadêmico, dividido em três sprints. Durante o desenvolvimento, foram realizadas a modelagem UML e a implementação de um protótipo funcional utilizando a arquitetura MVC e o MongoDB Atlas.

O sistema tem como objetivo organizar o processo de aluguel de automóveis, desde o cadastro de clientes e veículos até a análise financeira dos pedidos e a geração de contratos.

Entre os principais problemas que o sistema busca resolver estão a organização dos pedidos de aluguel, o controle da disponibilidade dos veículos e o registro das avaliações realizadas pelos agentes.

O projeto foi desenvolvido para fins acadêmicos, permitindo simular e demonstrar os processos de locação de automóveis e análise financeira.

---

## Funcionalidades Principais

- **Tela Inicial (`/`):** Página principal com acesso às funcionalidades de Clientes, Veículos, Agentes, Pedidos, Contratos e Crédito.

- **Clientes (`/clientes`):** Cadastro, consulta, edição e exclusão de clientes. São armazenadas informações pessoais, como nome, e-mail, CPF, RG, endereço e profissão, além de até três vínculos empregatícios e seus respectivos rendimentos.

- **Veículos (`/veiculos`):** Cadastro, consulta, edição e exclusão de automóveis. São armazenadas informações como marca, modelo, matrícula, placa, ano, valor da diária, proprietário e situação do veículo.

- **Agentes (`/agentes`):** Cadastro e gerenciamento de agentes dos tipos `EMPRESA` ou `BANCO`, contendo nome, CNPJ e endereço.

- **Pedidos de Aluguel (`/pedidos`):** Criação de pedidos vinculando clientes e veículos disponíveis. O sistema calcula o valor total e a renda de referência, além de permitir a avaliação financeira por um agente, registrando data, parecer e justificativa. Pedidos cancelados não podem ser aprovados ou reprovados.

- **Contratos de Aluguel (`/contratos`):** Geração automática de contratos após a aprovação de um pedido. Quando o contrato é encerrado, o veículo volta a ficar disponível para aluguel.

- **Contratos de Crédito (`/creditos`):** Permite associar um contrato de crédito a um pedido de aluguel, exigindo um agente do tipo `BANCO`. São registrados o valor financiado, o prazo em meses e a situação do crédito.

---

## Tecnologias Utilizadas

### Front-end

- **Thymeleaf:** Utilizado para renderizar as páginas HTML no servidor.
- **HTML5:** Estrutura das páginas.
- **CSS3:** Estilização das telas, utilizando uma folha de estilo unificada chamada `estilo.css`.

### Back-end

- **Java 17+:** Linguagem utilizada no desenvolvimento.
- **Spring Boot:** Framework utilizado para estruturar a aplicação.
- **Spring MVC:** Responsável pela organização das requisições e respostas.
- **Spring Data MongoDB:** Utilizado para realizar a comunicação com o banco de dados.
- **MongoDB Atlas:** Banco de dados utilizado para armazenar as informações.

### Outras Ferramentas

- **Maven:** Gerenciamento de dependências e execução do projeto.
- **Git e GitHub:** Versionamento e armazenamento do código-fonte.

---

## Arquitetura

O sistema utiliza a arquitetura MVC (Model-View-Controller), com uma camada adicional de serviços (`Service`) e uma camada de acesso aos dados (`Repository`).

As responsabilidades de cada camada são:

- **Model (`model`):** Contém as entidades e enums utilizados no sistema, como `Cliente`, `Veiculo`, `Agente`, `PedidoAluguel`, `ContratoAluguel` e `ContratoCredito`.

- **Repository (`repository`):** Responsável pela comunicação com o MongoDB, utilizando interfaces `MongoRepository` para realizar operações de cadastro, consulta, atualização e exclusão.

- **Service (`service`):** Contém as regras de negócio do sistema, como cálculos de valores e rendimentos, avaliação financeira dos pedidos, criação e encerramento de contratos e validação dos agentes responsáveis pelos contratos de crédito.

- **Controller (`controller`):** Responsável por receber as requisições HTTP, chamar os serviços necessários e enviar os dados para as páginas da aplicação.

- **View (`templates`):** Contém as páginas HTML desenvolvidas com Thymeleaf, enquanto a pasta `static/css` armazena os arquivos de estilização.

### Modelos UML e Evolução entre Sprints

Os diagramas e documentos desenvolvidos durante as três sprints estão disponíveis na pasta `docs`.

- **Sprint 1:** Casos de Uso, Histórias de Usuário, Diagrama de Classes e Diagrama de Pacotes.
- **Sprint 2:** Revisões dos modelos anteriores e Diagrama de Componentes.
- **Sprint 3:** Modelos finais atualizados de acordo com a implementação do sistema.

---

## Instalação e Execução

### Pré-requisitos

Para executar o projeto, é necessário ter:

- Java JDK 17 ou superior instalado e configurado no PATH.
- Acesso a uma instância do MongoDB, podendo ser o MongoDB Atlas ou uma instalação local.
- Git instalado para clonar o repositório.

### Variáveis de Ambiente

A conexão com o MongoDB deve ser configurada no arquivo `application.properties` ou por meio de variáveis de ambiente.

| Variável | Descrição | Exemplo |
|---|---|---|
| `SPRING_DATA_MONGODB_URI` | URI de conexão com o MongoDB | `mongodb+srv://usuario:senha@cluster.mongodb.net/banco` |
| `SERVER_PORT` | Porta utilizada pela aplicação | `8080` |

É importante não disponibilizar credenciais reais do MongoDB em repositórios públicos.

### Instalação e Execução Local

1. **Clone o repositório:**

```bash
git clone https://github.com/ArturSalesFrancisco/trabalho-pratico2-diaw.git
cd trabalho-pratico2-diaw
```

2. **Execute a aplicação:**

No Linux/macOS ou Git Bash:

```bash
./mvnw clean spring-boot:run
```

No Windows:

```bat
.\mvnw.cmd clean spring-boot:run
```

3. **Acesse a aplicação:**

Após iniciar o projeto, abra o navegador e acesse:

http://localhost:8080

---

## Dados de Exemplo para Popular o Banco

Para testar o funcionamento do sistema, é possível cadastrar os dados diretamente pelas telas da aplicação. Uma sugestão de sequência é:

1. **Clientes (`/clientes/novo`):** Cadastre um cliente com suas informações pessoais e até três rendimentos.

2. **Veículos (`/veiculos`):** Cadastre um automóvel informando marca, modelo, matrícula, placa, ano, valor da diária e proprietário.

3. **Agentes (`/agentes`):** Cadastre pelo menos um agente do tipo `EMPRESA` e outro do tipo `BANCO`.

4. **Pedidos (`/pedidos`):** Crie um pedido selecionando um cliente, um veículo disponível e o período desejado. Depois, selecione um agente para realizar a avaliação.

5. **Contratos (`/contratos`):** Verifique o contrato gerado após a aprovação do pedido e teste seu encerramento.

6. **Crédito (`/creditos`):** Cadastre um contrato de crédito vinculado a um pedido, selecionando um agente do tipo `BANCO`.

---

## Deploy

Para gerar o arquivo `.jar` da aplicação, execute:

```bash
./mvnw clean package
```

Depois, para executar o arquivo gerado:

```bash
java -jar target/*.jar
```

É necessário configurar corretamente as variáveis de ambiente do MongoDB antes de executar a aplicação.

---

## Estrutura de Pastas

```text
.
├── .mvn/
├── src/
│   ├── main/
│   │   ├── java/com/locadora/sistema_aluguel_carros/
│   │   │   ├── controller/
│   │   │   ├── model/
│   │   │   ├── repository/
│   │   │   └── service/
│   │   └── resources/
│   │       ├── static/css/estilo.css
│   │       ├── templates/
│   │       └── application.properties
│   └── test/
├── docs/
├── pom.xml
├── mvnw
├── mvnw.cmd
└── README.md
```

---

## Demonstração

A pasta `docs/` pode ser utilizada para armazenar capturas de tela ou GIFs mostrando o funcionamento das principais páginas do sistema.

As telas que podem ser demonstradas são:

- **Página Inicial (`/`):** Apresenta os módulos disponíveis.
- **Clientes (`/clientes`):** Listagem, cadastro e edição de clientes.
- **Veículos (`/veiculos`):** Cadastro e gerenciamento da frota.
- **Agentes (`/agentes`):** Cadastro e gerenciamento dos agentes.
- **Pedidos (`/pedidos`):** Criação e avaliação financeira dos pedidos.
- **Contratos (`/contratos`):** Gerenciamento dos contratos de aluguel.
- **Crédito (`/creditos`):** Cadastro e gerenciamento dos contratos de crédito.

---

## Documentações Utilizadas

- [Documentação Oficial do Spring Boot](https://spring.io/projects/spring-boot)
- [Documentação do Spring Data MongoDB](https://spring.io/projects/spring-data-mongodb)
- [Documentação do Thymeleaf](https://www.thymeleaf.org/documentation.html)
- [Documentação do MongoDB Atlas](https://www.mongodb.com/docs/atlas/)

---

## Autores

- **Autor(a):** Artur Sales Francisco — Desenvolvimento, modelagem e implementação do sistema.
- **Orientação / Disciplina:** Projeto desenvolvido seguindo as orientações da disciplina e o material de referência do [Prof. Dr. João Paulo Aramuni](https://github.com/joaopauloaramuni).

---

## Contribuição

O projeto foi desenvolvido para fins acadêmicos. Sugestões, correções e melhorias podem ser realizadas por meio de *issues* ou *pull requests* no repositório.