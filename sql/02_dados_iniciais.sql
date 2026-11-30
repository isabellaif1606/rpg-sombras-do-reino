USE sombras_do_reino;

-- 1. Povoamento das tabelas base (referenciadas por FK)
INSERT INTO classe_personagem (nome, recurso_especial) VALUES
('Mago', 'Mana'),
('Arqueiro', 'Flechas'),
('Monstro', 'Fúria');

INSERT INTO item (nome, tipo, valor, raridade) VALUES
('Poção de Vida Menor', 'CURA', 30, 'Comum'),
('Poção de Vida Maior', 'CURA', 60, 'Rara'),
('Elixir de Mana', 'MANA', 20, 'Comum'),
('Aljava Reforçada', 'MUNICAO', 5, 'Comum'),
('Amuleto das Sombras', 'DEFESA', 15, 'Épico');

-- 2. Povoamento de personagens (mínimo 4, alinhados às classes do Java)
INSERT INTO personagem (nome, vida, nivel, recurso_atual, id_classe) VALUES
('Eldrin, o Sábio', 100, 1, 50, 1),
('Lyra, Olho de Águia', 100, 1, 15, 2),
('Goblin Saqueador', 40, 1, 10, 3),
('Orc Brutamontes', 70, 2, 20, 3);

-- 3. Povoamento do inventário (mínimo 6 registros com quantidade positiva)
INSERT INTO inventario (id_personagem, id_item, quantidade) VALUES
(1, 1, 3),
(1, 3, 2),
(2, 1, 3),
(2, 4, 2),
(3, 1, 1),
(4, 5, 1);

-- 4. Registro inicial de partida
INSERT INTO partida (id_personagem, resultado, turnos_jogados, inimigos_derrotados) VALUES
(1, 'VITORIA', 5, 2);

-- 5. Atualizações seguras com WHERE (DML + expansão da coluna experiencia em 2 personagens)
UPDATE personagem SET experiencia = 150, nivel = 2 WHERE id_personagem = 1;
UPDATE personagem SET experiencia = 80, nivel = 1 WHERE id_personagem = 2;
UPDATE item SET raridade = 'Rara' WHERE id_item = 3;

-- 6. Teste seguro de inserção e remoção com DELETE ... WHERE (Critério A09)
INSERT INTO item (id_item, nome, tipo, valor, raridade) VALUES
(999, 'Item de Teste', 'TESTE', 1, 'Comum');

DELETE FROM item WHERE id_item = 999;
