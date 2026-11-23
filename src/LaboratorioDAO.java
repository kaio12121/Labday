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
                Laboratorio lab = new Laboratorio();
                lab.setId(rs.getInt("id"));
                lab.setNome(rs.getString("nome"));
                lab.setTipo(rs.getString("tipo"));
                lab.setCapacidade(rs.getInt("capacidade"));
                lab.setCampus(rs.getString("campus"));
                lab.setAndar(rs.getInt("andar"));
                lab.setSala(rs.getString("sala"));
                lab.setStatus(rs.getString("status"));

                lista.add(lab);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar laboratórios: " + e.getMessage(), e);
        }

        return lista;
    }
}
