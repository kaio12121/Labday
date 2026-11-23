import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;

public class TelaLogin extends JFrame {

    private JTextField txtRa;
    private JPasswordField txtSenha;
    private UsuarioDAO usuarioDAO = new UsuarioDAO();

    public TelaLogin() {
        setTitle("LabDay - Acesso ao Sistema");
        setSize(450, 260);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JLabel lblTitulo = new JLabel("Login - Agendamento de Laboratórios", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 15));
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(15, 0, 5, 0));
        add(lblTitulo, BorderLayout.NORTH);

        JPanel painelCampos = new JPanel(new GridLayout(2, 2, 10, 10));
        painelCampos.setBorder(BorderFactory.createEmptyBorder(10, 35, 10, 35));

        painelCampos.add(new JLabel("RA:"));
        txtRa = new JTextField();
        painelCampos.add(txtRa);

        painelCampos.add(new JLabel("Senha:"));
        txtSenha = new JPasswordField();
        painelCampos.add(txtSenha);

        add(painelCampos, BorderLayout.CENTER);

        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        JButton btnEntrar = new JButton("Entrar");
        JButton btnCadastrar = new JButton("Cadastrar");
        JButton btnRecuperar = new JButton("Recuperar Senha");

        painelBotoes.add(btnEntrar);
        painelBotoes.add(btnCadastrar);
        painelBotoes.add(btnRecuperar);
        add(painelBotoes, BorderLayout.SOUTH);

        btnEntrar.addActionListener(e -> fazerLogin());
        btnCadastrar.addActionListener(e -> abrirTelaCadastro());
        btnRecuperar.addActionListener(e -> abrirTelaRecuperarSenha());
    }

    // Valida RA e Senha e abre a TelaAgendamento
    private void fazerLogin() {
        String ra = txtRa.getText().trim();
        String senha = new String(txtSenha.getPassword()).trim();

        if (ra.isEmpty() || senha.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Preencha o RA e a Senha!");
            return;
        }

        Usuario usuarioLogado = usuarioDAO.autenticar(ra, senha);
        if (usuarioLogado != null) {
            new TelaAgendamento(usuarioLogado).setVisible(true);
            this.dispose();
        } else {
            JOptionPane.showMessageDialog(this, "RA ou senha inválidos!", "Erro de Login", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Abre a janela modal para cadastrar novo usuário
    private void abrirTelaCadastro() {
        JTextField campoNome = new JTextField();
        JTextField campoRa = new JTextField();
        JTextField campoEmail = new JTextField();
        JComboBox<String> comboPerfil = new JComboBox<>(new String[]{"aluno", "professor", "tecnico"});
        JPasswordField campoSenha = new JPasswordField();

        JPanel painel = new JPanel(new GridLayout(5, 2, 8, 8));
        painel.add(new JLabel("Nome Completo:"));
        painel.add(campoNome);
        painel.add(new JLabel("RA:"));
        painel.add(campoRa);
        painel.add(new JLabel("E-mail:"));
        painel.add(campoEmail);
        painel.add(new JLabel("Perfil:"));
        painel.add(comboPerfil);
        painel.add(new JLabel("Senha:"));
        painel.add(campoSenha);

        int opcao = JOptionPane.showConfirmDialog(this, painel, "Cadastro de Usuário", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

        if (opcao == JOptionPane.OK_OPTION) {
            try {
                Usuario novo = new Usuario();
                novo.setNome(campoNome.getText().trim());
                novo.setRa(campoRa.getText().trim());
                novo.setEmail(campoEmail.getText().trim());
                novo.setPerfil((String) comboPerfil.getSelectedItem());
                novo.setSenha(new String(campoSenha.getPassword()).trim());

                if (novo.getNome().isEmpty() || novo.getRa().isEmpty() || novo.getEmail().isEmpty() || novo.getSenha().isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Preencha todos os campos!");
                    return;
                }

                usuarioDAO.cadastrar(novo);
                JOptionPane.showMessageDialog(this, "Cadastro realizado com sucesso!");
                txtRa.setText(novo.getRa());
                txtSenha.setText("");
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, "Erro ao cadastrar: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    private void abrirTelaRecuperarSenha() {
        JTextField campoRa = new JTextField();
        JTextField campoEmail = new JTextField();
        JPasswordField campoNovaSenha = new JPasswordField();

        JPanel painel = new JPanel(new GridLayout(3, 2, 8, 8));
        painel.add(new JLabel("RA Cadastrado:"));
        painel.add(campoRa);
        painel.add(new JLabel("E-mail Cadastrado:"));
        painel.add(campoEmail);
        painel.add(new JLabel("Nova Senha:"));
        painel.add(campoNovaSenha);

        int opcao = JOptionPane.showConfirmDialog(this, painel, "Recuperar Senha", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

        if (opcao == JOptionPane.OK_OPTION) {
            try {
                String ra = campoRa.getText().trim();
                String email = campoEmail.getText().trim();
                String novaSenha = new String(campoNovaSenha.getPassword()).trim();

                if (ra.isEmpty() || email.isEmpty() || novaSenha.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Preencha todos os campos!");
                    return;
                }

                boolean atualizou = usuarioDAO.recuperarSenha(ra, email, novaSenha);
                if (atualizou) {
                    JOptionPane.showMessageDialog(this, "Senha redefinida com sucesso!");
                } else {
                    JOptionPane.showMessageDialog(this, "RA ou E-mail não conferem!", "Erro", JOptionPane.ERROR_MESSAGE);
                }
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, "Erro no banco: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TelaLogin().setVisible(true));
    }
}