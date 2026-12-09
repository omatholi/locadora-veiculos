# Sistema de Locação de Veículos

Avaliação de Programação Orientada a Objetos, Bacharelado em Inteligência Artificial, UEMA.

## Autores

- [Matheus Oliveira]
- [George Onassis da Silva Camelo]

## Descrição

Sistema de gerenciamento de locação de veículos desenvolvido em Java, aplicando os princípios da Programação Orientada a Objetos. Os dados ficam salvos em arquivos CSV, sem uso de banco de dados.

## Requisitos

- JDK 17 ou superior (testado com o JDK 25)
- Terminal (PowerShell, no Windows)

## Estrutura do projeto

```
locadora-veiculos/
├── src/
│   ├── enums/        Enumerações (situações, formas de pagamento, etc.)
│   ├── excecoes/     Exceções próprias do sistema
│   ├── interfaces/   Interfaces (Locavel, Repositorio)
│   ├── modelo/       Classes do domínio (Pessoa, Cliente, Veiculo, Locacao...)
│   ├── repositorio/  Persistência em arquivos CSV
│   ├── servico/      Regras de negócio
│   └── ui/           Interface textual (menu)
├── dados/            Arquivos CSV com registros fictícios
├── docs/             Diagrama UML e relatórios
└── README.md
```

## Como compilar

Abra o terminal na pasta raiz do projeto (a que contém `src` e `dados`) e execute:

```
javac -encoding UTF-8 -d out (Get-ChildItem -Recurse src -Filter *.java).FullName
```

## Como executar

Na mesma pasta raiz:

```
java -cp out ui.Main
```

Execute sempre a partir da pasta raiz, porque o sistema lê e grava os arquivos em `dados/`.

## Conceitos de POO aplicados

- Classes, objetos, atributos e métodos
- Encapsulamento (atributos privados, acesso por getters e setters)
- Abstração (`Pessoa`, `Cliente` e `Veiculo` são classes abstratas)
- Herança (`Pessoa` → `Cliente` → `ClientePessoaFisica`/`ClientePessoaJuridica`; `Veiculo` → `Automovel`/`Motocicleta`/`Utilitario`)
- Polimorfismo (cálculo do valor da locação por categoria, `getDocumento()`)
- Interfaces (`Locavel`, `Repositorio`)
- Associação, agregação e composição (`Locacao`, `Frota`, `Vistoria` e `ItemVistoria`)
- Construtores, atributos e métodos estáticos
- Tratamento de exceções (`ValidacaoException`, `PersistenciaException`)
- Manipulação de arquivos (CSV)

## Arquivos de dados

Os registros de demonstração estão na pasta `dados/`: `clientes.csv`, `funcionarios.csv` e `veiculos.csv`. Os campos são separados por ponto e vírgula.