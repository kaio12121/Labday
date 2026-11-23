import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AgendamentoDAO {   
    public void agendar(Agendamento ag) throws SQLException {
        String sql = "INSERT INTO agendamentos (id_usuario, id_laboratorio, id_disciplina, data_agendamento, hora_inicio, hora_fim) "
                   + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, ag.getIdUsuario());
            stmt.setInt(2, ag.getIdLaboratorio());
            stmt.setInt(3, ag.getIdDisciplina());
            stmt.setDate(4, ag.getDataAgendamento());
            stmt.setTime(5, ag.getHoraInicio());
            stmt.setTime(6, ag.getHoraFim());

            stmt.executeUpdate();
        }
    }
    public List<Agendamento> listarTodos() {
        List<Agendamento> lista = new ArrayList<>();
        String sql = "SELECT a.*, l.nome AS nome_lab, l.campus AS campus_lab, d.nome AS nome_disc "
                   + "FROM agendamentos a "
                   + "INNER JOIN laboratorios l ON a.id_laboratorio = l.id "
                   + "INNER JOIN disciplinas d ON a.id_disciplina = d.id "
                   + "ORDER BY a.data_agendamento DESC, a.hora_inicio ASC";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Agendamento ag = new Agendamento();
                ag.setId(rs.getInt("id"));
                ag.setIdUsuario(rs.getInt("id_usuario"));
                ag.setIdLaboratorio(rs.getInt("id_laboratorio"));
                ag.setIdDisciplina(rs.getInt("id_disciplina"));
                ag.setDataAgendamento(rs.getDate("data_agendamento"));
                ag.setHoraInicio(rs.getTime("hora_inicio"));
                ag.setHoraFim(rs.getTime("hora_fim"));
                ag.setNomeLaboratorio(rs.getString("nome_lab"));
                ag.setCampusLaboratorio(rs.getString("campus_lab"));
                ag.setNomeDisciplina(rs.getString("nome_disc"));

                lista.add(ag);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar agendamentos: " + e.getMessage(), e);
        }
        return lista;
    }
    public void atualizar(Agendamento ag) throws SQLException {
        String sql = "UPDATE agendamentos SET id_laboratorio = ?, id_disciplina = ?, data_agendamento = ?, hora_inicio = ?, hora_fim = ? "
                   + "WHERE id = ?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, ag.getIdLaboratorio());
            stmt.setInt(2, ag.getIdDisciplina());
            stmt.setDate(3, ag.getDataAgendamento());
            stmt.setTime(4, ag.getHoraInicio());
            stmt.setTime(5, ag.getHoraFim());
            stmt.setInt(6, ag.getId());

            stmt.executeUpdate();
        }
    }
    public void excluir(int id) throws SQLException {
        String sql = "DELETE FROM agendamentos WHERE id = ?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }
}