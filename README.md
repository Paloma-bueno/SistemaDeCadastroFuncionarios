# Sistema de Cadastro de Funcionários

Aplicação desktop desenvolvida em Java, com interface gráfica construída utilizando Java Swing. O projeto tem como objetivo praticar conceitos de Programação Orientada a Objetos (POO), organização em camadas, arquitetura MVC e padrão DAO.

O sistema permite cadastrar e consultar funcionários, realizar validações dos dados informados e armazenar os registros em um arquivo TXT.

## Objetivo do Projeto

Este projeto foi desenvolvido como atividade prática de aprendizagem, com foco na construção de uma aplicação Java organizada em diferentes camadas, buscando aplicar os conceitos estudados durante a formação acadêmica.

## Funcionalidades

- Cadastro de funcionários.
- Consulta dos funcionários cadastrados.
- Limpeza dos campos do formulário.
- Validação de campos obrigatórios.
- Máscara automática para CPF (`000.000.000-00`).
- Verificação do CPF com 11 dígitos numéricos.
- Máscara automática para CEP (`00000-000`).
- Validação do CEP com 8 dígitos numéricos.
- Máscara automática para telefone celular (`(00) 00000-0000`).
- Validação de telefone celular com 11 dígitos numéricos.
- Verificação do formato de e-mail.
- Validação de idade mínima de 18 anos.
- Verificação das siglas das 27 unidades federativas brasileiras.
- Validação do número do endereço, incluindo formatos como `S/N` e `12B`.
- Armazenamento dos registros em arquivo TXT.
- Exibição dos funcionários cadastrados em uma área de consulta com rolagem.

## Tecnologias e Ferramentas

- **Java JDK 21:** linguagem e ambiente de desenvolvimento.
- **Java Swing:** desenvolvimento da interface gráfica.
- **MigLayout:** organização dos componentes da interface.
- **POO:** organização do código por meio de classes, atributos e métodos.
- **MVC:** separação entre Model, View e Controller.
- **DAO (Data Access Object):** organização das operações de persistência e consulta.
- **Manipulação de arquivos:** leitura e escrita de informações em arquivos TXT.
- **Eclipse IDE:** ambiente de desenvolvimento utilizado.

## Organização do Projeto

```text
SistemaDeCadastroFuncionarios/
│
├── src/
│   ├── controller/
│   │   ├── FuncionarioControler.java
│   │   └── Main.java
│   │
│   ├── dao/
│   │   └── FuncionarioDAO.java
│   │
│   ├── model/
│   │   └── FuncionarioModelo.java
│   │
│   └── view/
│       └── JanelaCadastroFuncionario.java
│
├── .settings/
├── .classpath
├── .project
├── .gitattributes
├── .gitignore
├── README.md
├── com.miglayout.core_11.4.3.jar
└── com.miglayout.swing_11.4.3.jar
```

**Observação:** a pasta `src/dados/` e o arquivo `cadastroFuncionarios.txt` são criados automaticamente durante a execução do sistema, quando necessário. O arquivo de dados é ignorado pelo Git para evitar a publicação de informações cadastradas localmente.

## Arquitetura MVC + DAO

O projeto utiliza a arquitetura MVC (Model-View-Controller), com o padrão DAO para separar as operações de persistência.

**Model:** representa os dados do funcionário e contém métodos relacionados às validações das informações.

**View:** contém a interface gráfica desenvolvida com Java Swing, incluindo campos de cadastro, botões e área de consulta.

**Controller:** realiza a comunicação entre a interface, o modelo e a camada de persistência, controlando as ações executadas pelo usuário.

**DAO (Data Access Object):** responsável pelas operações de gravação e consulta dos registros no arquivo TXT.

## Validações

Foram implementadas verificações para reduzir o armazenamento de informações inválidas:

- Preenchimento dos campos obrigatórios.
- CPF com 11 dígitos numéricos.
- Telefone celular com 11 dígitos numéricos.
- CEP com 8 dígitos numéricos.
- Formato de e-mail.
- Idade mínima de 18 anos.
- Siglas válidas das unidades federativas brasileiras.
- Número do endereço, incluindo formatos especiais.

Os campos de CPF, CEP e telefone possuem máscaras de preenchimento automático para facilitar a digitação e padronizar a apresentação dos dados.

**Observação:** a validação atual do CPF verifica a quantidade de dígitos, mas ainda não realiza o cálculo dos dígitos verificadores oficiais.

## Como Executar

### Pré-requisitos

- Java JDK 21.
- Eclipse IDE.
- Bibliotecas MigLayout incluídas no projeto.

### Importação no Eclipse

1. Clone o repositório:

```bash
git clone https://github.com/Paloma-bueno/SistemaDeCadastroFuncionarios.git
```

2. Abra o Eclipse.
3. Acesse `File → Import`.
4. Selecione `General → Existing Projects into Workspace`.
5. Clique em `Next`.
6. Selecione a pasta do projeto clonado.
7. Finalize a importação.
8. Verifique se os arquivos JAR do MigLayout estão reconhecidos no Build Path.
9. Localize a classe `Main.java`, dentro do pacote `controller`.
10. Execute a classe como aplicação Java.

## Aprendizados

Durante o desenvolvimento, foram trabalhados os seguintes conceitos:

- Programação Orientada a Objetos.
- Organização de projetos em pacotes.
- Desenvolvimento de interfaces gráficas com Swing.
- Tratamento de eventos e ações dos botões.
- Validação e manipulação de dados.
- Utilização de máscaras para campos formatados.
- Leitura e escrita de arquivos.
- Separação de responsabilidades utilizando MVC.
- Persistência de dados utilizando DAO.

## Próximas Melhorias

- Implementar consulta individual por CPF.
- Aprimorar a validação dos dígitos verificadores do CPF.
- Melhorar o tratamento de exceções.
- Integrar uma API de consulta de CEP.
- Substituir a persistência em TXT por um banco de dados relacional.
- Aprimorar a interface gráfica.

---

**Status:** Projeto acadêmico desenvolvido para fins de estudo e prática de Java.
