import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class LaboratorioDAO {

    public List<Laboratorio> listarTodos() {
        List<Laboratorio> lista = new ArrayList<>();
        String sql = "SELECT * FROM laboratorios WHERE status = 'ATIVO' ORDER BY campus, nome";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                lista.add(montarLaboratorio(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar laboratórios: " + e.getMessage(), e);
        }
        return lista;
    }

    public List<Laboratorio> listarTodosComInativos() {
        List<Laboratorio> lista = new ArrayList<>();
        String sql = "SELECT * FROM laboratorios ORDER BY campus, nome";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                lista.add(montarLaboratorio(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar todos os laboratórios: " + e.getMessage(), e);
        }
        return lista;
    }

    public void inserir(Laboratorio lab) throws SQLException {
        String sql = "INSERT INTO laboratorios (nome, tipo, capacidade, campus, andar, sala, status) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, lab.getNome());
            stmt.setString(2, lab.getTipo());
            stmt.setInt(3, lab.getCapacidade());
            stmt.setString(4, lab.getCampus());
            stmt.setInt(5, lab.getAndar());
            stmt.setString(6, lab.getSala());
            stmt.setString(7, lab.getStatus());

            stmt.executeUpdate();
        }
    }

    public void atualizar(Laboratorio lab) throws SQLException {
        String sql = "UPDATE laboratorios SET nome = ?, tipo = ?, capacidade = ?, campus = ?, andar = ?, sala = ?, status = ? "
                   + "WHERE id = ?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, lab.getNome());
            stmt.setString(2, lab.getTipo());
            stmt.setInt(3, lab.getCapacidade());
            stmt.setString(4, lab.getCampus());
            stmt.setInt(5, lab.getAndar());
            stmt.setString(6, lab.getSala());
            stmt.setString(7, lab.getStatus());
            stmt.setInt(8, lab.getId());

            stmt.executeUpdate();
        }
    }

    public void excluir(int id) throws SQLException {
        String sql = "DELETE FROM laboratorios WHERE id = ?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }

    private Laboratorio montarLaboratorio(ResultSet rs) throws SQLException {
        Laboratorio lab = new Laboratorio();
        lab.setId(rs.getInt("id"));
        lab.setNome(rs.getString("nome"));
        lab.setTipo(rs.getString("tipo"));
        lab.setCapacidade(rs.getInt("capacidade"));
        lab.setCampus(rs.getString("campus"));
        lab.setAndar(rs.getInt("andar"));
        lab.setSala(rs.getString("sala"));
        lab.setStatus(rs.getString("status"));
        return lab;
    }
}