\# Sistema de Cadastro de Funcionários



Aplicação desktop desenvolvida em Java com o objetivo de praticar os conceitos de Programação Orientada a Objetos (POO), organização em camadas e arquitetura MVC com DAO.



O sistema permite cadastrar, consultar e gerenciar informações de funcionários por meio de uma interface gráfica desenvolvida com Java Swing.



\## Objetivo do Projeto



Este projeto foi desenvolvido como atividade prática de aprendizagem, com foco na aplicação dos conceitos de Java, manipulação de arquivos e separação de responsabilidades entre as classes.



\## Funcionalidades



\- Cadastro de funcionários.

\- Consulta dos funcionários cadastrados.

\- Limpeza dos campos do formulário.

\- Validação dos dados informados.

\- Verificação de CPF com 11 dígitos.

\- Validação de telefone e CEP.

\- Verificação do formato de e-mail.

\- Validação de idade mínima.

\- Verificação de UF com as siglas das unidades federativas brasileiras.

\- Validação do número do endereço, incluindo formatos como S/N e 12B.

\- Armazenamento dos registros em arquivo TXT.



\## Tecnologias e Ferramentas



\- \*\*Java:\*\* linguagem de programação.

\- \*\*Java Swing:\*\* desenvolvimento da interface gráfica.

\- \*\*POO:\*\* organização do código por meio de classes, atributos e métodos.

\- \*\*MVC:\*\* separação entre Model, View e Controller.

\- \*\*DAO:\*\* organização das operações de persistência e consulta de dados.

\- \*\*Manipulação de arquivos:\*\* leitura e escrita de informações em arquivos TXT.



\## Organização do Projeto



```text

FormularioDeCadastro/

│

├── src/

│   ├── controller/

│   │   └── FuncionarioControler.java

│   │

│   ├── dao/

│   │   └── FuncionarioDAO.java

│   │

│   ├── model/

│   │   └── FuncionarioModelo.java

│   │

│   └── view/

│       ├── JanelaCadastroFuncionario.java

│       └── cadastroFuncionarios.txt

│

└── README.md

```



\## Arquitetura MVC + DAO



O projeto foi organizado de acordo com o padrão MVC, utilizando também o padrão DAO para separar as operações de persistência.



\*\*Model:\*\* representa os dados do funcionário e concentra os métodos de validação das informações.



\*\*View:\*\* contém a interface gráfica desenvolvida com Java Swing, incluindo os campos de cadastro, botões e área de consulta.



\*\*Controller:\*\* realiza a comunicação entre a interface, o modelo e a camada de persistência, controlando as ações executadas pelo usuário.



\*\*DAO (Data Access Object):\*\* responsável pelas operações de gravação e consulta dos registros no arquivo TXT.



\## Validações



Para evitar o armazenamento de informações inválidas, foram implementadas verificações nos dados preenchidos pelo usuário.



Entre elas:



\- Campos obrigatórios.

\- Formato do CPF.

\- Formato do telefone.

\- Formato do CEP.

\- Estrutura do endereço.

\- Formato do e-mail.

\- Idade mínima de 18 anos.

\- Siglas válidas das unidades federativas brasileiras.



\## Como Executar



1\. Clone este repositório:



&#x20;  ```bash

&#x20;  git clone URL\_DO\_REPOSITORIO

&#x20;  ```



2\. Abra o projeto em uma IDE compatível com Java, como Eclipse ou IntelliJ IDEA.



3\. Verifique se a estrutura de pacotes está configurada corretamente.



4\. Execute a classe principal do projeto.



5\. Utilize a interface gráfica para realizar os cadastros e consultas.



\## Aprendizados



Durante o desenvolvimento, foram trabalhados conceitos importantes para a construção de aplicações Java:



\- Programação Orientada a Objetos.

\- Organização de projetos em pacotes.

\- Implementação de interfaces gráficas com Swing.

\- Tratamento de eventos e ações dos botões.

\- Validação e manipulação de dados.

\- Leitura e escrita de arquivos.

\- Integração entre Model, View, Controller e DAO.



\## Próximas Melhorias



\- Implementar consulta por CPF.

\- Melhorar o tratamento de exceções.

\- Integrar uma API de consulta de CEP.

\- Substituir a persistência em TXT por um banco de dados relacional.

\- Aprimorar a interface gráfica.



\---



\*\*Status:\*\* Projeto acadêmico em desenvolvimento.



Desenvolvido para fins de estudo e prática de Java.









