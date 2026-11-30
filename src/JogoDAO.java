import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class JogoDAO {

    public Personagem carregarHeroi(int idPersonagem) throws SQLException {
        String sql = "SELECT nome, vida, nivel, recurso_atual, id_classe FROM personagem WHERE id_personagem = ?";

        try (Connection conn = ConexaoDB.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idPersonagem);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    String nome = rs.getString("nome");
                    int vida = rs.getInt("vida");
                    int nivel = rs.getInt("nivel");
                    int recurso = rs.getInt("recurso_atual");
                    int idClasse = rs.getInt("id_classe");

                    if (idClasse == 1) {
                        return new Mago(idPersonagem, nome, vida, nivel, recurso);
                    } else if (idClasse == 2) {
                        return new Arqueiro(idPersonagem, nome, vida, nivel, recurso);
                    }
                }
            }
        }
        return null;
    }

    public int carregarQuantidadePocoes(int idPersonagem) throws SQLException {
        String sql = "SELECT quantidade FROM inventario WHERE id_personagem = ? AND id_item = 1";

        try (Connection conn = ConexaoDB.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idPersonagem);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("quantidade");
                }
            }
        }
        return 0;
    }

    public void atualizarEstadoHeroi(int idPersonagem, Personagem heroi, int recursoAtual, int pocoesRestantes, int ganhoXp) throws SQLException {
        String sqlPersonagem = "UPDATE personagem SET vida = ?, recurso_atual = ?, experiencia = experiencia + ? WHERE id_personagem = ?";
        String sqlInventario = "UPDATE inventario SET quantidade = ? WHERE id_personagem = ? AND id_item = 1";

        try (Connection conn = ConexaoDB.conectar()) {
            try (PreparedStatement stmtP = conn.prepareStatement(sqlPersonagem)) {
                stmtP.setInt(1, heroi.getVida());
                stmtP.setInt(2, recursoAtual);
                stmtP.setInt(3, ganhoXp);
                stmtP.setInt(4, idPersonagem);
                stmtP.executeUpdate();
            }

            try (PreparedStatement stmtI = conn.prepareStatement(sqlInventario)) {
                stmtI.setInt(1, pocoesRestantes);
                stmtI.setInt(2, idPersonagem);
                stmtI.executeUpdate();
            }
        }
    }

    public void registrarPartida(int idPersonagem, String resultado, int turnosJogados, int inimigosDerrotados) throws SQLException {
        String sql = "INSERT INTO partida (id_personagem, resultado, turnos_jogados, inimigos_derrotados) VALUES (?, ?, ?, ?)";

        try (Connection conn = ConexaoDB.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idPersonagem);
            stmt.setString(2, resultado);
            stmt.setInt(3, turnosJogados);
            stmt.setInt(4, inimigosDerrotados);
            stmt.executeUpdate();
        }
    }
}
