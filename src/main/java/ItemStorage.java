import java.sql.*;
import java.util.ArrayList;
import java.util.List;


public class ItemStorage {


    private final String url = "jdbc:h2:./nexcommerce_db";


    public ItemStorage() {
        criarTabelaSeNaoExistir();
    }

    public void criarTabelaSeNaoExistir() {
        String sql = """
            CREATE TABLE IF NOT EXISTS item (
                id INT AUTO_INCREMENT PRIMARY KEY,
                nome VARCHAR(255) NOT NULL,
                preco_base DOUBLE,
                tipo VARCHAR(50),
                preco_final DOUBLE,
                imposto DOUBLE
            );
        """;

        try (Connection conn = DriverManager.getConnection(url);
             Statement stmt = conn.createStatement()) {

            stmt.execute(sql); // cria a tabela se não existir

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void salvarItem(ItemVendavel item) {
        String sql = "INSERT INTO item (nome, preco_base, tipo, preco_final, imposto) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DriverManager.getConnection(url);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, item.getNome());
            stmt.setDouble(2, item.getPrecoBase());
            stmt.setString(3, item.getTipo());
            stmt.setDouble(4, item.calcularPrecoFinal());
            stmt.setDouble(5, item.calcularImposto());

            stmt.executeUpdate(); // executa o INSERT
            System.out.println("Item salvo com sucesso!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<ItemVendavel> buscarTodosItens() {
        List<ItemVendavel> itens = new ArrayList<>();

        String sql = "SELECT * FROM item";

        try (Connection conn = DriverManager.getConnection(url);
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            // percorre cada linha retornada pelo SELECT
            while (rs.next()) {
                int id = rs.getInt("id");
                String nome = rs.getString("nome");
                double precoBase = rs.getDouble("preco_base");
                String tipo = rs.getString("tipo");
                double precoFinal = rs.getDouble("preco_final");
                double imposto = rs.getDouble("imposto");

                // imprime cada linha (didático)
                System.out.printf("ID: %d | Tipo: %s | Nome: %s | Preço Base: %.2f | Preço Final: %.2f | Imposto: %.2f%n",
                        id, tipo, nome, precoBase, precoFinal, imposto);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return itens;
    }

    public void atualizarPrecoBase(int id, double novoPrecoBase) {
        String sql = "UPDATE item SET preco_base = ? WHERE id = ?";

        try (Connection conn = DriverManager.getConnection(url);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setDouble(1, novoPrecoBase);
            stmt.setInt(2, id);

            int linhas = stmt.executeUpdate(); // retorna o número de registros afetados

            if (linhas > 0)
                System.out.println("Preço atualizado com sucesso!");
            else
                System.out.println("Nenhum item encontrado com esse ID.");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deletarItem(int id) {
        String sql = "DELETE FROM item WHERE id = ?";

        try (Connection conn = DriverManager.getConnection(url);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);

            int linhas = stmt.executeUpdate();
            if (linhas > 0)
                System.out.println("Item deletado com sucesso!");
            else
                System.out.println("Nenhum item encontrado com esse ID.");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
