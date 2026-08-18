🏦 Sistema Bancário

API REST de um sistema bancário desenvolvida com Java e Spring Boot, com foco na aplicação de regras de negócio, organização em camadas, persistência de dados e testes unitários.

🚧 Projeto em desenvolvimento — novas funcionalidades e melhorias serão adicionadas durante minha evolução como desenvolvedor Backend Java.

🚀 Tecnologias utilizadas

* Java
* Spring Boot
* Spring Data JPA
* Hibernate
* MySQL
* JUnit
* Mockito
* Maven
* Git e GitHub

📌 Funcionalidades

👤 Clientes

* Criar cliente
* Criar vários clientes
* Listar clientes
* Buscar cliente por ID
* Excluir cliente

🏦 Contas

* Criar conta
* Listar contas
* Excluir conta
* Consultar conta por ID através das operações bancárias

💰 Operações bancárias

* Realizar depósito
* Realizar saque
* Realizar transferência via Pix
* Validação de saldo
* Tratamento de cliente/conta não encontrado

🔌 Endpoints

Clientes

Método	Endpoint	Descrição
GET	/clientes	Lista todos os clientes
GET	/clientes/{id}	Busca um cliente pelo ID
POST	/clientes	Cria um cliente
POST	/clientes/lista	Cria uma lista de clientes
DELETE	/clientes/{id}	Exclui um cliente

Contas

Método	Endpoint	Descrição
GET	/conta	Lista todas as contas
POST	/conta	Cria uma conta
POST	/conta/{id}/deposito	Realiza um depósito
POST	/conta/sacar/{id}	Realiza um saque
POST	/conta/{idOrigem}/{idDestino}/{valor}	Realiza uma transferência via Pix
DELETE	/conta/{id}	Exclui uma conta

🏗️ Arquitetura

O projeto está organizado em camadas para facilitar a manutenção e separação de responsabilidades:

src
├── main
│   ├── java
│   │   └── ...
│   │       ├── controller
│   │       ├── dto
│   │       ├── exception
│   │       ├── model
│   │       ├── repository
│   │       └── service
│   │
│   └── resources
│
└── test

Responsabilidades

Controller
Responsável por receber as requisições HTTP e retornar as respostas da API.

Service
Responsável pelas regras de negócio da aplicação.

Repository
Responsável pela comunicação com o banco de dados através do Spring Data JPA.

Model
Contém as entidades que representam os dados da aplicação.

DTO
Utilizado para transferência e organização dos dados das requisições e respostas.

Exception
Responsável pelo tratamento das exceções da aplicação.

⚠️ Tratamento de exceções

O projeto possui tratamento centralizado de exceções através do GlobalExceptionHandler.

Entre as exceções utilizadas estão:

* RecursoNaoEncontradoException
* SaldoInsuficienteException
* MethodArgumentNotValidException

Também são utilizadas validações com @Valid.

🧪 Testes

O projeto utiliza JUnit e Mockito para testes unitários.

Os testes têm como objetivo validar as regras de negócio e o comportamento dos repositories e services.

🗄️ Banco de dados

A aplicação utiliza MySQL como banco de dados e Spring Data JPA/Hibernate para persistência e mapeamento das entidades.

▶️ Como executar

Pré-requisitos

* Java instalado
* MySQL instalado e configurado
* Git

Clonar o projeto

git clone https://github.com/Silverio-Dev/sistema-bancario.git

Entrar na pasta

cd sistema-bancario

Executar a aplicação

No Windows:

mvnw.cmd spring-boot:run

No Linux/macOS:

./mvnw spring-boot:run

📚 Objetivo do projeto

Este projeto foi desenvolvido para colocar em prática conhecimentos de Backend Java, incluindo:

* Desenvolvimento de APIs REST
* Spring Boot
* Spring Data JPA
* Banco de dados MySQL
* DTOs
* Regras de negócio
* Tratamento de exceções
* Testes unitários
* Git e GitHub
* Organização em camadas

👨‍💻 Autor

Silvério Italo

Desenvolvedor Backend Java em formação.

🔗 GitHub: https://github.com/Silverio-Dev