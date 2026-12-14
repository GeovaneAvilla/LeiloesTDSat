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
| `vendasVIEW.java` | Tela de vendas (produtos com status "Vendido") |
| `ProdutosDTO.java` | Objeto de transferência de dados (id, nome, valor, status) |
| `ProdutosDAO.java` | Acesso aos dados dos produtos no banco |
| `conectaDAO.java` | Conexão com o banco de dados MySQL |

### Funcionalidades implementadas

- [x] `cadastroVIEW` definida como tela principal do projeto
- [x] Botão **Salvar** cadastrando o produto no banco de dados
- [x] Mensagem informando se o cadastro foi realizado com sucesso ou não
- [x] Listagem de todos os produtos cadastrados na tela de listagem
- [x] Venda de produto pelo ID na tela de listagem (status passa a "Vendido")
- [x] Tela de Vendas exibindo apenas os produtos vendidos (botão **Consultar Vendas**)

## Tecnologias utilizadas

- **Java** (JDK 17 ou superior) com **Swing** para a interface gráfica
- **MySQL** como banco de dados (base `uc11`)
- **JDBC** com MySQL Connector/J
- **Apache NetBeans** (projeto Ant)
- **Git** e **GitHub** para versionamento

## Como executar

1. No MySQL, crie o banco `uc11` e importe o script `database/uc11.sql`.
2. Copie `db.properties.exemplo` para `db.properties` (na raiz do projeto) e informe o usuário e a senha do seu MySQL. Esse arquivo é ignorado pelo Git, para a senha não ir ao repositório.
3. Abra o projeto no NetBeans e execute (F6): a tela `cadastroVIEW` abre como tela principal.
