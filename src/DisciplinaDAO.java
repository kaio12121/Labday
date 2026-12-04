import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DisciplinaDAO {

    public List<Disciplina> listarTodas() {
        List<Disciplina> lista = new ArrayList<>();
        String sql = "SELECT * FROM disciplinas ORDER BY campus, nome";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Disciplina d = new Disciplina();
                d.setId(rs.getInt("id"));
                d.setNome(rs.getString("nome"));
                d.setCurso(rs.getString("curso"));
                d.setTipoLaboratorio(rs.getString("tipo_laboratorio"));
                d.setCampus(rs.getString("campus"));
                lista.add(d);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar disciplinas: " + e.getMessage(), e);
        }
        return lista;
    }

    public void inserir(Disciplina d) throws SQLException {
        String sql = "INSERT INTO disciplinas (nome, curso, tipo_laboratorio, campus) VALUES (?, ?, ?, ?)";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, d.getNome());
            stmt.setString(2, d.getCurso());
            stmt.setString(3, d.getTipoLaboratorio());
            stmt.setString(4, d.getCampus());

            stmt.executeUpdate();
        }
    }

    public void atualizar(Disciplina d) throws SQLException {
        String sql = "UPDATE disciplinas SET nome = ?, curso = ?, tipo_laboratorio = ?, campus = ? WHERE id = ?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, d.getNome());
            stmt.setString(2, d.getCurso());
            stmt.setString(3, d.getTipoLaboratorio());
            stmt.setString(4, d.getCampus());
            stmt.setInt(5, d.getId());

            stmt.executeUpdate();
        }
    }

    public void excluir(int id) throws SQLException {
        String sql = "DELETE FROM disciplinas WHERE id = ?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }
}