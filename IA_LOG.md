# 🤖 Registro de Uso de Inteligência Artificial — Sombras do Reino

> Conforme diretriz da disciplina, este log documenta as interações mais relevantes com IA generativa durante o desenvolvimento, evidenciando análise crítica, adaptação e validação técnica pelo trio.

---

### Registro 01 — Planejamento da Arquitetura POO e Modelagem do Banco (Checkpoint 1)
- **Problema:** Precisávamos estruturar a divisão de responsabilidades entre as classes Java (incluindo a mecânica autoral de poções limitadas) e as tabelas do banco de dados antes de iniciar a codificação, garantindo aderência aos roteiros da disciplina.
- **Prompt:** Solicitamos o esboço arquitetural das classes Java (`Personagem`, `Mago`, `Arqueiro`, `Item`, `ConexaoDB`, `JogoDAO`, `Main`) e a modelagem das tabelas SQL (`classe_personagem`, `personagem`, `item`, `inventario`, `partida`) com suas chaves primárias e estrangeiras para o jogo Sombras do Reino.
- **Sugestão da IA:** Manter `Personagem` como classe abstrata com encapsulamento rigoroso (`private` e limites de vida 0 a 100), isolar o acesso JDBC em `ConexaoDB` e `JogoDAO`, e estruturar 5 tabelas relacionais usando chave primária composta `(id_personagem, id_item)` na tabela `inventario` para controlar o estoque de poções.
- **Decisão do grupo:** Revisamos o esboço em trio e aprovamos a inclusão da coluna `recurso_atual` na tabela `personagem` para persistir a mana inicial do Mago e as flechas do Arqueiro diretamente do banco, além de manter a tabela `partida` para registrar o desfecho dos combates.
- **Teste realizado:** Conferimos manualmente todas as ligações de PK/FK entre as 5 tabelas e verificamos se cada requisito obrigatório de POO e persistência estava mapeado na documentação do projeto.

---

### Registro 02 — Planejamento Operacional por Integrante e Rotação de Papéis (Checkpoint 1)
- **Problema:** Precisávamos desdobrar o plano geral do projeto em tarefas práticas, critérios de aceite e metas de commits para cada integrante do trio, contemplando a rotação obrigatória de papéis após o Checkpoint 2.
- **Prompt:** Solicitamos a criação de planos individuais de execução para Isabella Vilas, Ediny e Maria Eduarda alinhados aos roteiros de POO, Banco de Dados e Git/GitHub.
- **Sugestão da IA:** Dividir as responsabilidades em Fase 1 (papéis iniciais até o Checkpoint 2) e Fase 2 (rotação de lideranças nos Checkpoints 3 a 5), vinculando cada etapa aos testes de aceitação oficiais (T01–T10) e à preparação para a banca individual.
- **Decisão do grupo:** Definimos a ordem sequencial de inicialização do repositório pela Isabella e, em seguida, o trabalho paralelo em pastas separadas (`src/` e `sql/`) para evitar conflitos no Git antes da integração.
- **Teste realizado:** Validamos em trio se todas as entregas obrigatórias e trocas de papel estavam distribuídas de forma equilibrada entre as três integrantes.

---

### Registro 03 — Implementação de Herança e Polimorfismo em Mago e Arqueiro (Checkpoint 2)
- **Problema:** Precisávamos criar as classes concretas `Mago` e `Arqueiro` herdando de `Personagem`, garantindo que cada uma controlasse seu próprio recurso especial (mana e flechas) e bloqueasse o ataque quando o recurso acabasse.
- **Prompt:** Solicitamos a implementação incremental das subclasses `Mago.java` e `Arqueiro.java` alinhadas à classe abstrata `Personagem` e aos testes de polimorfismo e bloqueio de recurso do roteiro de POO.
- **Sugestão da IA:** Usar `extends Personagem` com chamada `super(...)` nos construtores, encapsular `mana` e `flechas` como `private` e sobrescrever `@Override atacar()` descontando o recurso e retornando `0` quando insuficiente.
- **Decisão do grupo:** Definimos o ataque do Mago com dano 25 (custo de 10 de mana) e o ataque do Arqueiro com dano 20 (custo de 1 flecha), exibindo no console o consumo e o saldo restante a cada turno.
- **Teste realizado:** Compilamos `src/*.java` com `javac` sem erros e validamos que o `.gitignore` oculta os arquivos `.class` gerados.

---

### Registro 04 — Estruturação do Banco Relacional e Carga Inicial no MySQL (Checkpoint 3)
- **Problema:** Precisávamos construir os scripts SQL (`01_criacao.sql` e `02_dados_iniciais.sql`) no MySQL representando classes, personagens, itens, inventário e partidas sem usar comandos `SELECT`, garantindo integridade referencial e todos os testes DDL/DML do laboratório Banco do Reino.
- **Prompt:** Solicitamos revisão e validação dos scripts DDL e DML criados para o banco `sombras_do_reino` conforme os requisitos de chaves primárias/estrangeiras, evolução com `ALTER TABLE` e manipulações seguras com `UPDATE` e `DELETE`.
- **Sugestão da IA:** Manter a chave primária composta `(id_personagem, id_item)` em `inventario` e a tabela `partida`, complementar o catálogo para 5 itens e 6 registros de inventário, e incluir `ALTER TABLE` (`experiencia`), `UPDATE ... WHERE`, `DELETE ... WHERE` e `DROP TABLE rascunho`.
- **Decisão do grupo:** Aplicamos os complementos nos scripts da pasta `sql/` alinhando os nomes e valores dos personagens (`Eldrin` e `Lyra`) e poções com a mecânica autoral do jogo em Java.
- **Teste realizado:** Reexecutamos `01_criacao.sql` e `02_dados_iniciais.sql` em um banco limpo no MySQL e validamos pela árvore de objetos e pela grade de dados (sem `SELECT`) a criação das 5 tabelas, rejeição de chaves inválidas e remoção segura dos itens de teste.

---

### Registro 05 — Implementação da Mecânica Autoral de Poções Limitadas e Game Loop (Checkpoint 2)
- **Problema:** Precisávamos integrar os personagens em uma coleção dinâmica de inimigos, implementar nossa mecânica autoral de poções limitadas e criar um Game Loop resistente a entradas inválidas no console.
- **Prompt:** Solicitamos a criação das classes `Item.java` e `Main.java` utilizando `List<Personagem> horda`, laço `while` controlado por booleano e tratamento de exceções no `Scanner`.
- **Sugestão da IA:** Encapsular o estoque de poções em `Item.java` com método `usar()` retornando `0` quando zerado, gerenciar inimigos em `ArrayList<Personagem>` verificando `!horda.isEmpty()` antes de acessar índices, e validar entradas do menu via `Integer.parseInt(scanner.nextLine())` dentro de `try-catch`.
- **Decisão do grupo:** Permitimos que o jogador escolha entre Mago ou Arqueiro no início da partida com 2 poções de cura (+30 de vida cada) contra uma horda de 3 inimigos variados.
- **Teste realizado:** Compilamos todas as classes com `javac src/*.java` e executamos `java -cp src Main`, testando ataques, bloqueio ao acabar mana/flechas, limite de 2 poções, digitação de letras no menu (sem travar) e encerramento por vitória e fuga.

---

### Registro 06 — Camada de Persistência JDBC (ConexaoDB e JogoDAO) e Segurança de Credenciais (Checkpoints 4 e 5)
- **Problema:** O jogo funcionava apenas em memória e precisávamos conectar ao MySQL via JDBC para carregar e salvar o estado do herói e das poções sem expor a senha local do banco no repositório público do GitHub.
- **Prompt:** Solicitamos a implementação da camada de conexão JDBC e DAO em Java parametrizando as credenciais via `System.getProperty` e mantendo compatibilidade com os construtores de `Mago` e `Arqueiro`.
- **Sugestão da IA:** Criar `ConexaoDB.java` lendo `System.getProperty("db.pass", "")`, isolar as consultas e atualizações SQL em `JogoDAO.java` com `PreparedStatement` e garantir fallback seguro para modo memória caso o MySQL esteja indisponível.
- **Decisão do grupo:** Incluímos o driver `mysql-connector-j` na pasta `lib/`, parametrizamos usuário, senha e porta via propriedades de sistema e integramos o carregamento e salvamento automático no `Main.java`.
- **Teste realizado:** Compilamos com `-cp ".;lib/*"`, executamos o jogo conectado ao MySQL local e verificamos na grade do Workbench a atualização das colunas `vida`, `recurso_atual`, `quantidade` (inventário) e a inserção do registro na tabela `partida`.

---

### Registro 07 — Validação em Ambiente Limpo, Rotação Final e Release de Entrega (Checkpoint 5)
- **Problema:** Necessidade de validar a reprodutibilidade do banco e do jogo em outra máquina do laboratório, registrar as contribuições finais da rotação de papéis (Banco de Dados e Testes) e publicar a versão estável para avaliação.
- **Prompt:** Como sincronizar as entregas finais das três integrantes, resolver conflitos de merge na documentação e marcar a release oficial no GitHub?
- **Sugestão da IA:** Validar os scripts DDL/DML em banco limpo, executar a bateria de testes de aceitação (T01 a T10), consolidar o histórico na branch `main` e criar a tag anotada `v1.0-entrega`.
- **Decisão do grupo:** Cada integrante registrou seu commit na frente rotacionada (`mariabelisario-ui` em Banco de Dados com o item autoral `Elixir Arcano`, `edinylopes` nos testes T01–T10 e `isabellaif1606` na integração e documentação) e consolidamos a tag final.
- **Teste realizado:** Execução limpa de `01_criacao.sql` e `02_dados_iniciais.sql`, partida completa via terminal e conferência da tag `v1.0-entrega` no repositório remoto do GitHub.
