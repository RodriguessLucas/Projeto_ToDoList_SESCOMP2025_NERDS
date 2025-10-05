### 📝 Projeto: API REST Todo List

---

#### 👨‍💻 Autores
Este projeto foi desenvolvido por **Lucas Rodrigues Pereira** e **Thiago Viana**, membros do projeto de extensão **NERDS**, da **Universidade Federal do Ceará**, campus Russas.

Este material serve como guia prático para o minicurso do evento **SESCOMP** (Semana de Engenharia de Software e Ciência da Computação).

---

#### 📋 Sobre o Projeto
O projeto **Todo List** é uma aplicação **API REST** simples, construída com o framework **Spring Boot**. O objetivo é demonstrar os conceitos básicos de uma API, incluindo a criação, leitura, atualização e exclusão de tarefas. A aplicação utiliza um banco de dados **H2** em memória, ideal para o desenvolvimento e testes rápidos.

A estrutura do projeto segue a arquitetura **MVC** (Model-View-Controller) e utiliza o padrão de design de software **Model-Service-Repository-Controller**.

---

#### 📂 Estrutura de Pastas
A organização do projeto é clara e dividida por responsabilidades:
``` 
├── src
│    ├── main
│   │   ├── java
│   │   │   └── com.nerds.todolist
│   │   │       ├── controller (Controladores para requisições HTTP)
│   │   │       ├── model (Classes de modelo de dados e enums)
│   │   │       ├── repository (Interface para operações de banco de dados)
│   │   │       └── service (Lógica de negócio)
│   │   └── resources
│   │       └── application.properties (Arquivo de configuração)
``` 

#### ⚙️ Tecnologias e Dependências
O projeto foi configurado com as seguintes dependências no **Spring Initializr**:

* **Spring Web**: Para o desenvolvimento de APIs REST.
* **Spring Data JPA**: Para a persistência e manipulação de dados com o banco.
* **H2 Database**: Banco de dados em memória para desenvolvimento.
* **Lombok**: Para reduzir código clichê (getters, setters, construtores, etc.).

---

#### 🚀 Como Instalar e Executar o Projeto

1.  **Pré-requisitos**: Certifique-se de ter o **Java Development Kit (JDK)** (versão 17 ou superior) e uma IDE (como VS Code, IntelliJ ou Eclipse) instalados.
2.  **Clonar o repositório**: No seu terminal, execute o seguinte comando para clonar o projeto do GitHub:
    ```bash
    git clone (link  repositorio)
    ```
3.  **Abrir na IDE**: Importe o projeto na sua IDE. A IDE irá baixar automaticamente todas as dependências do `pom.xml`.
4.  **Executar**: Execute a classe principal `TodolistApplication.java`. A aplicação iniciará na porta padrão `8080`.

---

#### 📊 Modelagem de Dados
O projeto utiliza uma única tabela para representar as tarefas.

![imagem da tabela de tarefas](./src/main/resources/templates/img.png)

---

#### 🔄 Fluxo de Dados e Funcionamento
O fluxo de dados da aplicação segue a arquitetura **MVC**, utilizando a camada de `Service` para a lógica de negócio e o `Repository` para a comunicação com o banco de dados.

1.  **Requisição**: Uma requisição chega ao **Controller** (ex: `TarefaController`).
2.  **Lógica de Negócio**: O Controller delega a requisição para o **Service** (`TarefaService`).
3.  **Acesso ao Banco**: O Service utiliza o **Repository** (`TarefaRepository`) para interagir com o banco de dados (ex: salvar uma nova tarefa).
4.  **Resposta**: O Service retorna os dados para o Controller, que então envia a resposta ao cliente em formato JSON.

--- 

#### 🧪 Como Testar a API
Você pode testar a API usando ferramentas como o **Postman** ou o **Insomnia**.
    

[Json do POSTMAN com endpoints](./src/main/resources/templates/TODOLIST%20NERDS.postman_collection.json)

1.  **Acessar o Console do H2**: Com a aplicação em execução, acesse o console do banco de dados H2 pelo navegador para visualizar os dados.
    * **URL**: `http://localhost:8080/h2-console`
    * **JDBC URL**: `jdbc:h2:mem:testdb`
    * **Usuário**: `sa`
    * **Senha**: (deixe em branco)
2.  **Endpoints para Teste**:
    * **GET /api/tarefas**: Lista todas as tarefas.
    * **GET /api/tarefa/{id}**: Busca uma tarefa por ID.
    * **POST /api/salvar**: Salva uma nova tarefa (enviar um JSON no corpo da requisição).
    * **PUT /api/atualizar/{id}**: Atualiza uma tarefa existente.
    * **DELETE /api/deletar/{id}**: Deleta uma tarefa por ID.

---

#### 📚 Ebook Completo
Você pode baixar o **Ebook** do minicurso para ter acesso a mais informações e detalhes sobre o Spring e a arquitetura MVC.

[PDF do Ebook Baixável]()