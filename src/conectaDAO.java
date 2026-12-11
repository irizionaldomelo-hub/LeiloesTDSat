import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.io.InputStream;
import java.io.IOException;
import java.util.Properties;
import javax.swing.JOptionPane;

public class conectaDAO {

    public Connection connectDB() {
        Connection conn = null;

        try {
            Properties config = new Properties();

            try (InputStream arquivo = conectaDAO.class
                    .getResourceAsStream("/db.properties")) {

                if (arquivo == null) {
                    throw new IOException("Arquivo db.properties não encontrado.");
                }

                config.load(arquivo);
            }

            String usuario = config.getProperty("db.user");
            String senha = config.getProperty("db.password");

            conn = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/uc11?useSSL=false",
                    usuario,
                    senha
            );

        } catch (SQLException | IOException erro) {
            JOptionPane.showMessageDialog(
                    null,
                    "Erro na conexão: " + erro.getMessage()
            );
        }

        return conn;
    }
}