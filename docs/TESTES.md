
**Responsável pelos Testes:** Ediny (Qualidade, Testes & Validação de Ambiente)
**Ambiente Validado:** Windows / MySQL 8.0 (porta 3306) / Java JDBC (`mysql-connector-j`)


| ID | Descrição do Teste | Status | Evidência / Observação |
| :--- | :--- | :---: | :--- |
| **T01** | Criação do schema `sombras_do_reino` | [x] Passou | Executado via `01_criacao.sql` sem erros |
| **T02** | Criação das 5 tabelas principais | [x] Passou | `classe_personagem`, `personagem`, `item`, `inventario`, `partida` criadas |
| **T03** | Carga de dados iniciais | [x] Passou | Executado via `02_dados_iniciais.sql` |
| **T04** | Conexão Java com MySQL via JDBC | [x] Passou | Conectado com sucesso via `ConexaoDB` |
| **T05** | Listagem de personagens iniciais | [x] Passou | Eldrin e Lyra carregados corretamente |
| **T06** | Consulta de itens e inventário inicial | [x] Passou | Itens e poções associados aos personagens |
| **T07** | Atualização de inventário em partida | [x] Passou | Consumo de 1 poção refletido na tabela `inventario` |
| **T08** | Registo de histórico de partida | [x] Passou | Novo registo inserido na tabela `partida` após conclusão |
| **T09** | Validação visual na grade de dados | [x] Passou | Tabelas e registos conferidos no MySQL Workbench |
| **T10** | Reprodutibilidade em ambiente limpo | [x] Passou | Repositório sincronizado, compilado e executado na máquina da sala |
