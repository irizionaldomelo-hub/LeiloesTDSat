
import java.sql.PreparedStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.JOptionPane;

public class ProdutosDAO {

    public boolean cadastrarProduto(ProdutosDTO produto) {

        String sql = "INSERT INTO produtos (nome, valor, status) "
                   + "VALUES (?, ?, ?)";

        try (Connection conn = new conectaDAO().connectDB()) {

            if (conn == null) {
                return false;
            }

            try (PreparedStatement prep = conn.prepareStatement(sql)) {

                prep.setString(1, produto.getNome());
                prep.setInt(2, produto.getValor());
                prep.setString(3, produto.getStatus());

                prep.executeUpdate();
                return true;
            }

        } catch (SQLException erro) {
            JOptionPane.showMessageDialog(
                null,
                "Erro ao cadastrar produto: " + erro.getMessage()
            );
            return false;
        }
    }

    public ArrayList<ProdutosDTO> listarProdutos() {

        ArrayList<ProdutosDTO> listagem = new ArrayList<>();

        String sql = "SELECT id, nome, valor, status FROM produtos";

        try (Connection conn = new conectaDAO().connectDB()) {

            if (conn == null) {
                return listagem;
            }

            try (PreparedStatement prep = conn.prepareStatement(sql);
                 ResultSet resultado = prep.executeQuery()) {

                while (resultado.next()) {

                    ProdutosDTO produto = new ProdutosDTO();

                    produto.setId(resultado.getInt("id"));
                    produto.setNome(resultado.getString("nome"));
                    produto.setValor(resultado.getInt("valor"));
                    produto.setStatus(resultado.getString("status"));

                    listagem.add(produto);
                }
            }

        } catch (SQLException erro) {
            JOptionPane.showMessageDialog(
                null,
                "Erro ao listar produtos: " + erro.getMessage()
            );
        }

        return listagem;
    }
    
    public boolean venderProduto(int id) {

    String sql = "UPDATE produtos SET status = ? WHERE id = ? AND status = ?";

    try (Connection conn = new conectaDAO().connectDB()) {

        if (conn == null) {
            return false;
        }

        try (PreparedStatement prep = conn.prepareStatement(sql)) {

            prep.setString(1, "Vendido");
            prep.setInt(2, id);
            prep.setString(3, "A Venda");

            int linhasAlteradas = prep.executeUpdate();

            return linhasAlteradas > 0;
        }

    } catch (SQLException erro) {

        JOptionPane.showMessageDialog(
            null,
            "Erro ao vender produto: " + erro.getMessage()
        );

        return false;
    }
}
    
    public ArrayList<ProdutosDTO> listarProdutosVendidos() {

    ArrayList<ProdutosDTO> listagem = new ArrayList<>();

    String sql = "SELECT id, nome, valor, status FROM produtos "
               + "WHERE status = ?";

    try (Connection conn = new conectaDAO().connectDB()) {

        if (conn == null) {
            return listagem;
        }

        try (PreparedStatement prep = conn.prepareStatement(sql)) {

            prep.setString(1, "Vendido");

            try (ResultSet resultado = prep.executeQuery()) {

                while (resultado.next()) {

                    ProdutosDTO produto = new ProdutosDTO();

                    produto.setId(resultado.getInt("id"));
                    produto.setNome(resultado.getString("nome"));
                    produto.setValor(resultado.getInt("valor"));
                    produto.setStatus(resultado.getString("status"));

                    listagem.add(produto);
                }
            }
        }

    } catch (SQLException erro) {

        JOptionPane.showMessageDialog(
            null,
            "Erro ao listar produtos vendidos: " + erro.getMessage()
        );
    }

    return listagem;
}
}
