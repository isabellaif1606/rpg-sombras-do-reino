import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexaoDB {

    private static final String URL = "jdbc:mysql://localhost:3306/sombras_do_reino?useTimezone=true&serverTimezone=UTC";
    private static final String USUARIO = System.getProperty("db.user", "root");
    private static final String SENHA = System.getProperty("db.pass", "");

    public static Connection conectar() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, SENHA);
    }
}
