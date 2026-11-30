import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        JogoDAO jogoDAO = new JogoDAO();

        System.out.println("=== SOMBRAS DO REINO ===");
        System.out.println("Escolha o modo de jogo:");
        System.out.println("[1] Carregar Eldrin, o Sábio (Mago - Banco MySQL)");
        System.out.println("[2] Carregar Lyra, Olho de Águia (Arqueiro - Banco MySQL)");
        System.out.println("[3] Novo Herói Rápido (Modo Memória)");
        System.out.print("Opção: ");
        String modo = scanner.nextLine().trim();

        Personagem heroi = null;
        Item pocaoVida = null;
        int idHeroiBanco = -1;

        if (modo.equals("1") || modo.equals("2")) {
            int idEscolhido = Integer.parseInt(modo);
            try {
                heroi = jogoDAO.carregarHeroi(idEscolhido);
                int qtdPocoes = jogoDAO.carregarQuantidadePocoes(idEscolhido);
                if (heroi != null) {
                    idHeroiBanco = idEscolhido;
                    pocaoVida = new Item("Poção de Vida Menor", 30, qtdPocoes);
                    System.out.println("\n[MySQL] Herói carregado: " + heroi.getNome()
                            + " | Vida: " + heroi.getVida()
                            + " | Poções no inventário: " + qtdPocoes);
                } else {
                    System.out.println("\n[Aviso] Personagem não encontrado no banco. Iniciando em modo memória...");
                }
            } catch (SQLException e) {
                System.out.println("\n[Aviso MySQL] Não foi possível conectar ao banco (" + e.getMessage() + ").");
                System.out.println("Iniciando partida em modo memória...");
            }
        }

        // Fallback ou Modo Memória (T01)
        if (heroi == null) {
            System.out.print("\nDigite o nome do seu herói: ");
            String nomeHeroi = scanner.nextLine().trim();
            if (nomeHeroi.isEmpty()) {
                nomeHeroi = "Aventureiro";
            }

            while (heroi == null) {
                System.out.println("\nEscolha sua classe:");
                System.out.println("[1] Mago (Vida: 100 | Mana: 30 | Dano: 25)");
                System.out.println("[2] Arqueiro (Vida: 100 | Flechas: 5 | Dano: 20)");
                System.out.print("Opção: ");
                String escolhaClasse = scanner.nextLine();

                if (escolhaClasse.equals("1")) {
                    heroi = new Mago(1, nomeHeroi, 100, 1, 30);
                } else if (escolhaClasse.equals("2")) {
                    heroi = new Arqueiro(1, nomeHeroi, 100, 1, 5);
                } else {
                    System.out.println("Opção inválida! Digite 1 ou 2.");
                }
            }
            pocaoVida = new Item("Poção de Vida", 30, 2);
        }

        // Coleção polimórfica de inimigos
        List<Personagem> horda = new ArrayList<>();
        horda.add(new Mago(2, "Goblin Xamã", 45, 1, 20));
        horda.add(new Arqueiro(3, "Batedor Orc", 50, 1, 3));
        horda.add(new Mago(4, "Necromante Sombrio", 60, 2, 30));

        System.out.println("\nUma horda com " + horda.size() + " inimigos bloqueia o caminho!");

        boolean jogando = true;
        int turnosJogados = 0;
        int inimigosDerrotados = 0;
        String resultadoFinal = "FUGA";

        while (jogando) {
            System.out.println("\n----------------------------------------");
            System.out.println("HERÓI: " + heroi.getNome() + " | Vida: " + heroi.getVida() + "/100 | Poções: " + pocaoVida.getQuantidade());
            System.out.println("INIMIGOS RESTANTES: " + horda.size());
            if (!horda.isEmpty()) {
                Personagem alvoAtual = horda.get(0);
                System.out.println("PRÓXIMO ALVO: " + alvoAtual.getNome() + " (Vida: " + alvoAtual.getVida() + ")");
            }
            System.out.println("----------------------------------------");
            System.out.println("[1] Atacar  [2] Usar Poção  [3] Status da Horda  [4] Fugir");
            System.out.print("Escolha sua ação: ");

            int opcao;
            try {
                opcao = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida! Digite apenas números de 1 a 4.");
                continue;
            }

            boolean turnoConsumido = false;

            switch (opcao) {
                case 1:
                    if (!horda.isEmpty()) {
                        Personagem inimigo = horda.get(0);
                        int danoCausado = heroi.atacar();
                        inimigo.receberDano(danoCausado);
                        System.out.println(inimigo.getNome() + " ficou com " + inimigo.getVida() + " de vida.");

                        if (!inimigo.estaVivo()) {
                            System.out.println(">> " + inimigo.getNome() + " foi derrotado!");
                            horda.remove(0);
                            inimigosDerrotados++;
                        }
                        turnoConsumido = true;
                        turnosJogados++;
                    }
                    break;

                case 2:
                    int cura = pocaoVida.usar();
                    if (cura > 0) {
                        heroi.receberCura(cura);
                        System.out.println("Vida atual de " + heroi.getNome() + ": " + heroi.getVida() + "/100");
                    }
                    turnoConsumido = true;
                    turnosJogados++;
                    break;

                case 3:
                    System.out.println("\n--- STATUS DA HORDA ---");
                    for (Personagem p : horda) {
                        System.out.println("- " + p.getNome() + " | Vida: " + p.getVida());
                    }
                    break;

                case 4:
                    System.out.println("\nVocê recuou estrategicamente das Sombras do Reino. Fim de jogo!");
                    resultadoFinal = "FUGA";
                    jogando = false;
                    break;

                default:
                    System.out.println("Opção inexistente! Escolha entre 1 e 4.");
            }

            if (jogando && horda.isEmpty()) {
                System.out.println("\nVITÓRIA! Todos os inimigos da horda foram derrotados!");
                resultadoFinal = "VITORIA";
                jogando = false;
            }

            if (jogando && turnoConsumido && !horda.isEmpty()) {
                Personagem inimigoAtivo = horda.get(0);
                System.out.println("\n[Turno do Inimigo]");
                int danoInimigo = inimigoAtivo.atacar();
                heroi.receberDano(danoInimigo);
                System.out.println(heroi.getNome() + " agora tem " + heroi.getVida() + "/100 de vida.");

                if (!heroi.estaVivo()) {
                    System.out.println("\nDERROTA! " + heroi.getNome() + " caiu em batalha...");
                    resultadoFinal = "DERROTA";
                    jogando = false;
                }
            }
        }

        // Persistência real no MySQL ao encerrar a partida (Teste T07)
        if (idHeroiBanco != -1) {
            int recursoAtual = 0;
            if (heroi instanceof Mago) {
                recursoAtual = ((Mago) heroi).getMana();
            } else if (heroi instanceof Arqueiro) {
                recursoAtual = ((Arqueiro) heroi).getFlechas();
            }
            int ganhoXp = resultadoFinal.equals("VITORIA") ? 50 : 10;

            try {
                jogoDAO.atualizarEstadoHeroi(idHeroiBanco, heroi, recursoAtual, pocaoVida.getQuantidade(), ganhoXp);
                jogoDAO.registrarPartida(idHeroiBanco, resultadoFinal, turnosJogados, inimigosDerrotados);
                System.out.println("\n[MySQL] Progresso do herói, inventário e histórico da partida salvos com sucesso!");
            } catch (SQLException e) {
                System.out.println("\n[Erro MySQL] Falha ao salvar partida: " + e.getMessage());
            }
        }

        scanner.close();
    }
}
