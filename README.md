# Sombras do Reino — Mini-RPG Integrador (POO + Banco de Dados + Git)

Mini-RPG de console desenvolvido em Java com persistência relacional em MySQL como **Projeto Avaliativo Integrador: RPG - Do Código ao Produto** no **IFTO — Campus Pedro Afonso** (Prof. Bruno Ribeiro de Freitas Machado).

## Integrantes e Rotação de Papéis
| Integrante | Papel Inicial (Checkpoints 1 a 3) | Papel Pós-Rotação (Checkpoints 4 e 5) |
| :--- | :--- | :--- |
| **Isabella Vilas** (`isabellaif1606`) | Versionamento / Qualidade | Integração JDBC & Documentação Final |
| **Ediny** (`edinylopes`) | Banco de Dados (DDL/DML) | Qualidade, Testes de Aceitação & Validação Java |
| **Maria Eduarda** (`mariabelisario-ui`) | Desenvolvimento / POO | Persistência SQL & Reprodutibilidade Final |

> **Governança da Equipe:** Conforme diretriz do projeto, os papéis foram rotacionados após a conclusão da base de POO e Banco de Dados (Checkpoint 3) para que todas tivessem commits e domínio técnico em POO, Banco de Dados e Git/Qualidade.

## Visão Geral e Mecânica Autoral
Nas terras de **Sombras do Reino**, criaturas corrompidas avançam em hordas contra os defensores da cidadela. O jogador assume o controle de um herói carregado diretamente do banco de dados MySQL (**Eldrin, o Sábio** — Mago, ou **Lyra, Olho de Águia** — Arqueiro) ou criado rapidamente em memória, precisando gerenciar seus recursos especiais (`mana` ou `flechas`) e suas poções limitadas para sobreviver à horda.

- **Mecânica Autoral (Poções Limitadas Persistentes):** O herói inicia com a quantidade real de `Poção de Vida Menor` carregada da tabela `inventario`. Cada uso em combate cura `+30` pontos de vida (respeitando o teto máximo de `100`), reduz o estoque na memória e atualiza o saldo no MySQL ao encerrar a partida.

## Estrutura do Repositório
- `lib/mysql-connector-j-8.4.0.jar`: Driver JDBC oficial do MySQL para reprodutibilidade entre máquinas.
- `sql/01_criacao.sql`: DDL com `DROP/CREATE DATABASE`, 5 tabelas (`classe_personagem`, `personagem`, `item`, `inventario`, `partida`), PKs, FKs, `ALTER TABLE` e `DROP TABLE`.
- `sql/02_dados_iniciais.sql`: DML com povoamento inicial (`INSERT`), atualizações (`UPDATE ... WHERE`) e remoção segura (`DELETE ... WHERE`).
- `src/Personagem.java`: Classe `abstract` com atributos `private`, limites de vida (`0..100`) e `abstract void atacar(Personagem alvo)`.
- `src/Mago.java` e `src/Arqueiro.java`: Subclasses concretas que sobrescrevem `atacar()` consumindo mana (`-10`) ou flechas (`-1`).
- `src/ConexaoDB.java` e `src/JogoDAO.java`: Camada JDBC/DAO com `PreparedStatement` e credenciais parametrizadas (`-Ddb.pass`).
- `src/Main.java`: Menu inicial, `List<Personagem> horda`, Game Loop com validação de entrada e integração DAO.

## Como Preparar o Banco e Executar
1. **Banco de Dados (MySQL Workbench):** Execute `sql/01_criacao.sql` e depois `sql/02_dados_iniciais.sql` em ambiente limpo.
2. **Compilar Java:**
   ```bash
   javac -cp "lib/mysql-connector-j-8.4.0.jar;src" src/*.java
