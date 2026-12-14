# LeiloesTDSat — Sistema de Leilões

## Sobre o projeto

O **LeiloesTDSat** é um sistema desktop desenvolvido para informatizar as rotinas de uma casa de leilões.
Por meio de uma interface gráfica simples, o sistema permite:

- **Cadastrar produtos** que irão a leilão, informando nome e valor;
- **Consultar a lista de produtos** cadastrados, com seu status;
- **Vender um produto** a partir do seu ID;
- **Consultar as vendas** realizadas.

O projeto segue uma organização em camadas:

| Arquivo | Responsabilidade |
|---|---|
| `cadastroVIEW.java` | Tela de cadastro de produtos |
| `listagemVIEW.java` | Tela de listagem e venda de produtos |
| `ProdutosDTO.java` | Objeto de transferência de dados (id, nome, valor, status) |
| `ProdutosDAO.java` | Acesso aos dados dos produtos no banco |
| `conectaDAO.java` | Conexão com o banco de dados MySQL |

> Projeto em desenvolvimento: a implementação foi iniciada e será evoluída nas próximas etapas.

## Tecnologias utilizadas

- **Java** (JDK 18) com **Swing** para a interface gráfica
- **MySQL** como banco de dados (base `uc11`)
- **JDBC** com MySQL Connector/J
- **Apache NetBeans** (projeto Ant)
- **Git** e **GitHub** para versionamento

## Como executar

1. Importe o banco de dados `uc11` no seu MySQL.
2. Ajuste usuário e senha em `src/conectaDAO.java`, se necessário.
3. Abra o projeto no NetBeans e execute a tela `cadastroVIEW`.
