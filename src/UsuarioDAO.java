import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UsuarioDAO {
    public Usuario autenticar(String ra, String senha) {
        String sql = "SELECT * FROM usuarios WHERE ra = ? AND senha_hash = ?";
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, ra);
            stmt.setString(2, senha);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Usuario u = new Usuario();
                    u.setId(rs.getInt("id"));
                    u.setNome(rs.getString("nome"));
                    u.setRa(rs.getString("ra"));
                    u.setEmail(rs.getString("email"));
                    u.setPerfil(rs.getString("perfil"));
                    return u;
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao autenticar: " + e.getMessage(), e);
        }
        return null;
    }
    public void cadastrar(Usuario u) throws SQLException {
        String sql = "INSERT INTO usuarios (nome, ra, email, perfil, senha_hash) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, u.getNome());
            stmt.setString(2, u.getRa());
            stmt.setString(3, u.getEmail());
            stmt.setString(4, u.getPerfil());
            stmt.setString(5, u.getSenha());
            stmt.executeUpdate();
        }
    }
    public boolean recuperarSenha(String ra, String email, String novaSenha) throws SQLException {
        String sql = "UPDATE usuarios SET senha_hash = ? WHERE ra = ? AND email = ?";
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, novaSenha);
            stmt.setString(2, ra);
            stmt.setString(3, email);
            return stmt.executeUpdate() > 0;
        }
    }
    public int buscarLimiteMinutos(String perfil) {
        String sql = "SELECT limite_minutos FROM limites_uso WHERE perfil = ?";
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, perfil);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("limite_minutos");
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao consultar limite: " + e.getMessage(), e);
        }
        return 120;
    }
}