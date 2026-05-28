# Sistema de Cadastro de Clientes

Projeto simples em Java para cadastrar, listar, buscar, editar e remover clientes pelo console.

## Funcionalidades

- Cadastrar cliente
- Listar clientes cadastrados
- Buscar cliente por ID
- Editar dados de um cliente
- Remover cliente
- Menu interativo no console

## Conceitos Praticados

- Classes e objetos
- Encapsulamento
- Getters e setters
- ArrayList
- Métodos
- Estrutura de menus
- Organização de código em pacotes

## Estrutura do Projeto

```text
src
├── Main.java
├── Cadastro
│   └── cadastroCliente.java
└── Modelo
    └── Cliente.java
```

## Classes

### Cliente

Representa os dados de um cliente.

Contém:

- ID
- Nome
- Telefone
- Email
- Getters e setters
- Método para exibir os dados do cliente

### cadastroCliente

Responsável por controlar a lista de clientes.

Contém métodos para:

- Cadastrar cliente
- Listar clientes
- Buscar cliente por ID
- Editar cliente
- Remover cliente

### Main

Classe principal do sistema.

Responsável por:

- Exibir o menu
- Ler as opções do usuário
- Chamar os métodos da classe de cadastro

## Como Executar

### Pelo IntelliJ IDEA

1. Abra o projeto no IntelliJ IDEA.
2. Acesse o arquivo `src/Main.java`.
3. Clique em `Run` para executar o programa.

### Pelo Terminal

Na raiz do projeto, compile os arquivos:

```bash
javac -d out src/Modelo/Cliente.java src/Cadastro/cadastroCliente.java src/Main.java
```

Depois execute:

```bash
java -cp out Main
```

## Exemplo de Menu

```text
=== Sistema de Cadastro de Clientes ===
1 - Cadastrar cliente
2 - Listar clientes
3 - Buscar cliente
4 - Editar cliente
5 - Remover cliente
0 - Sair
```

## Status

Projeto finalizado como exercício inicial de Java.
