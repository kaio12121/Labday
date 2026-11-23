import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DisciplinaDAO {

    // Lista todas as disciplinas cadastradas no banco 'labday'
    public List<Disciplina> listarTodas() {
        List<Disciplina> lista = new ArrayList<>();
        String sql = "SELECT * FROM disciplinas ORDER BY nome";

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
}