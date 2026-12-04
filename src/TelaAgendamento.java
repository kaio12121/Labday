import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.Date;
import java.sql.SQLException;
import java.sql.Time;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class TelaAgendamento extends JFrame {

    private JComboBox<Laboratorio> cbLaboratorio;
    private JComboBox<Disciplina> cbDisciplina;
    private JTextField txtData;
    private JTextField txtHoraInicio;
    private JTextField txtHoraFim;

    private JTable tabelaAgendamentos;
    private DefaultTableModel modeloAgendamentos;

    private LaboratorioDAO labDAO = new LaboratorioDAO();
    private DisciplinaDAO discDAO = new DisciplinaDAO();
    private AgendamentoDAO agendamentoDAO = new AgendamentoDAO();
    private UsuarioDAO usuarioDAO = new UsuarioDAO();

    private final DateTimeFormatter formatoBR = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private Usuario usuarioLogado;
    private int idSelecionado = -1;

    public TelaAgendamento(Usuario usuarioLogado) {
        this.usuarioLogado = usuarioLogado;

        setTitle("LabDay - Usuário: " + usuarioLogado.getNome() + " (" + usuarioLogado.getPerfil() + ")");
        setSize(920, 560);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JTabbedPane abas = new JTabbedPane();
        abas.addTab("Agendamentos", criarAbaAgendamentos());
        abas.addTab("Laboratórios", criarAbaLaboratorios());
        abas.addTab("Disciplinas", criarAbaDisciplinas());

        add(abas);
    }

    private JPanel criarAbaAgendamentos() {
        JPanel painelPrincipal = new JPanel(new BorderLayout(10, 10));

        JPanel painelForm = new JPanel(new GridLayout(5, 2, 10, 8));
        painelForm.setBorder(BorderFactory.createTitledBorder("Novo / Editar Agendamento"));

        painelForm.add(new JLabel("Laboratório:"));
        cbLaboratorio = new JComboBox<>();
        for (Laboratorio lab : labDAO.listarTodos())
            cbLaboratorio.addItem(lab);
        painelForm.add(cbLaboratorio);

        painelForm.add(new JLabel("Disciplina:"));
        cbDisciplina = new JComboBox<>();
        for (Disciplina d : discDAO.listarTodas())
            cbDisciplina.addItem(d);
        painelForm.add(cbDisciplina);

        painelForm.add(new JLabel("Data (DD/MM/AAAA):"));
        txtData = new JTextField(LocalDate.now().format(formatoBR));
        painelForm.add(txtData);

        painelForm.add(new JLabel("Hora Início (HH:MM):"));
        txtHoraInicio = new JTextField("19:00");
        painelForm.add(txtHoraInicio);

        painelForm.add(new JLabel("Hora Fim (HH:MM):"));
        txtHoraFim = new JTextField("21:00");
        painelForm.add(txtHoraFim);

        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 5));
        JButton btnAgendar = new JButton("Agendar");
        JButton btnAtualizar = new JButton("Atualizar Selecionado");
        JButton btnExcluir = new JButton("Cancelar Reserva");
        JButton btnLimpar = new JButton("Limpar");
        JButton btnSair = new JButton("Trocar Usuário");

        painelBotoes.add(btnAgendar);
        painelBotoes.add(btnAtualizar);
        painelBotoes.add(btnExcluir);
        painelBotoes.add(btnLimpar);
        painelBotoes.add(btnSair);

        JPanel painelTopo = new JPanel(new BorderLayout());
        painelTopo.add(painelForm, BorderLayout.CENTER);
        painelTopo.add(painelBotoes, BorderLayout.SOUTH);
        painelPrincipal.add(painelTopo, BorderLayout.NORTH);

        String[] colunas = { "ID", "Laboratório", "Campus", "Disciplina", "Data", "Início", "Fim" };
        modeloAgendamentos = new DefaultTableModel(colunas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tabelaAgendamentos = new JTable(modeloAgendamentos);
        painelPrincipal.add(new JScrollPane(tabelaAgendamentos), BorderLayout.CENTER);

        tabelaAgendamentos.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int linha = tabelaAgendamentos.getSelectedRow();
                if (linha != -1) {
                    idSelecionado = (int) modeloAgendamentos.getValueAt(linha, 0);
                    txtData.setText(modeloAgendamentos.getValueAt(linha, 4).toString());
                    txtHoraInicio.setText(modeloAgendamentos.getValueAt(linha, 5).toString().substring(0, 5));
                    txtHoraFim.setText(modeloAgendamentos.getValueAt(linha, 6).toString().substring(0, 5));
                }
            }
        });

        btnAgendar.addActionListener(e -> salvarAgendamento());
        btnAtualizar.addActionListener(e -> atualizarAgendamento());
        btnExcluir.addActionListener(e -> excluirAgendamento());
        btnLimpar.addActionListener(e -> {
            idSelecionado = -1;
            tabelaAgendamentos.clearSelection();
            txtData.setText(LocalDate.now().format(formatoBR));
        });
        btnSair.addActionListener(e -> {
            new TelaLogin().setVisible(true);
            this.dispose();
        });

        atualizarTabelaAgendamentos();
        return painelPrincipal;
    }

    private JPanel criarAbaLaboratorios() {
        JPanel painel = new JPanel(new BorderLayout());
        String[] colunas = { "ID", "Nome", "Tipo", "Capacidade", "Campus", "Andar", "Sala", "Status" };
        DefaultTableModel modelo = new DefaultTableModel(colunas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        for (Laboratorio l : labDAO.listarTodos()) {
            modelo.addRow(new Object[] {
                    l.getId(), l.getNome(), l.getTipo(), l.getCapacidade(),
                    l.getCampus(), l.getAndar() + "º", l.getSala(), l.getStatus()
            });
        }

        painel.add(new JScrollPane(new JTable(modelo)), BorderLayout.CENTER);
        return painel;
    }

    private JPanel criarAbaDisciplinas() {
        JPanel painel = new JPanel(new BorderLayout());
        String[] colunas = { "ID", "Disciplina", "Curso", "Tipo de Laboratório", "Campus" };
        DefaultTableModel modelo = new DefaultTableModel(colunas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        for (Disciplina d : discDAO.listarTodas()) {
            modelo.addRow(new Object[] {
                    d.getId(), d.getNome(), d.getCurso(), d.getTipoLaboratorio(), d.getCampus()
            });
        }

        painel.add(new JScrollPane(new JTable(modelo)), BorderLayout.CENTER);
        return painel;
    }

    private void atualizarTabelaAgendamentos() {
        modeloAgendamentos.setRowCount(0);
        for (Agendamento ag : agendamentoDAO.listarTodos()) {
            String dataBR = ag.getDataAgendamento().toLocalDate().format(formatoBR);
            modeloAgendamentos.addRow(new Object[] {
                    ag.getId(), ag.getNomeLaboratorio(), ag.getCampusLaboratorio(),
                    ag.getNomeDisciplina(), dataBR, ag.getHoraInicio(), ag.getHoraFim()
            });
        }
    }

    private boolean validarDataFuturaOuHoje(LocalDate data) {
        if (data.isBefore(LocalDate.now())) {
            JOptionPane.showMessageDialog(this,
                    "Não é possível agendar para uma data que já passou!",
                    "Data Inválida", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        return true;
    }

    private boolean validarLimiteHoras(LocalTime inicio, LocalTime fim) {
        long minutosPedidos = Duration.between(inicio, fim).toMinutes();
        int limiteMaximo = usuarioDAO.buscarLimiteMinutos(usuarioLogado.getPerfil());

        if (minutosPedidos <= 0) {
            JOptionPane.showMessageDialog(this, "A hora final deve ser maior que a hora inicial!", "Horário Inválido",
                    JOptionPane.WARNING_MESSAGE);
            return false;
        }
        if (minutosPedidos > limiteMaximo) {
            JOptionPane.showMessageDialog(this,
                    "Erro de limite de uso: o tempo máximo permitido por agendamento é de " + (limiteMaximo / 60)
                            + " horas (" + limiteMaximo + " minutos).",
                    "Limite Excedido", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        return true;
    }

    private void salvarAgendamento() {
        try {
            LocalDate dataLocal = LocalDate.parse(txtData.getText().trim(), formatoBR);
            if (!validarDataFuturaOuHoje(dataLocal))
                return;

            LocalTime inicio = LocalTime.parse(txtHoraInicio.getText().trim());
            LocalTime fim = LocalTime.parse(txtHoraFim.getText().trim());

            if (!validarLimiteHoras(inicio, fim))
                return;

            Laboratorio lab = (Laboratorio) cbLaboratorio.getSelectedItem();
            Disciplina disc = (Disciplina) cbDisciplina.getSelectedItem();

            Agendamento ag = new Agendamento();
            ag.setIdUsuario(usuarioLogado.getId());
            ag.setIdLaboratorio(lab.getId());
            ag.setIdDisciplina(disc.getId());
            ag.setDataAgendamento(Date.valueOf(dataLocal));
            ag.setHoraInicio(Time.valueOf(inicio));
            ag.setHoraFim(Time.valueOf(fim));

            agendamentoDAO.agendar(ag);
            JOptionPane.showMessageDialog(this, "Laboratório agendado com sucesso!");
            atualizarTabelaAgendamentos();

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Erro do Banco: " + ex.getMessage(), "Conflito de Horário",
                    JOptionPane.ERROR_MESSAGE);
        } catch (DateTimeParseException ex) {
            JOptionPane.showMessageDialog(this, "Formato inválido! Use Data: DD/MM/AAAA e Hora: HH:MM",
                    "Erro de Formato", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void atualizarAgendamento() {
        if (idSelecionado == -1) {
            JOptionPane.showMessageDialog(this, "Selecione um agendamento na tabela primeiro!");
            return;
        }
        try {
            LocalDate dataLocal = LocalDate.parse(txtData.getText().trim(), formatoBR);
            if (!validarDataFuturaOuHoje(dataLocal))
                return;

            LocalTime inicio = LocalTime.parse(txtHoraInicio.getText().trim());
            LocalTime fim = LocalTime.parse(txtHoraFim.getText().trim());

            if (!validarLimiteHoras(inicio, fim))
                return;

            Laboratorio lab = (Laboratorio) cbLaboratorio.getSelectedItem();
            Disciplina disc = (Disciplina) cbDisciplina.getSelectedItem();

            Agendamento ag = new Agendamento();
            ag.setId(idSelecionado);
            ag.setIdLaboratorio(lab.getId());
            ag.setIdDisciplina(disc.getId());
            ag.setDataAgendamento(Date.valueOf(dataLocal));
            ag.setHoraInicio(Time.valueOf(inicio));
            ag.setHoraFim(Time.valueOf(fim));

            agendamentoDAO.atualizar(ag);
            JOptionPane.showMessageDialog(this, "Agendamento atualizado!");
            atualizarTabelaAgendamentos();
            idSelecionado = -1;

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Erro do Banco: " + ex.getMessage(), "Conflito de Horário",
                    JOptionPane.ERROR_MESSAGE);
        } catch (DateTimeParseException ex) {
            JOptionPane.showMessageDialog(this, "Formato inválido! Use Data: DD/MM/AAAA e Hora: HH:MM",
                    "Erro de Formato", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void excluirAgendamento() {
        if (idSelecionado == -1) {
            JOptionPane.showMessageDialog(this, "Selecione um agendamento na tabela para cancelar!");
            return;
        }
        int confirmacao = JOptionPane.showConfirmDialog(this, "Deseja cancelar esta reserva?", "Confirmar",
                JOptionPane.YES_NO_OPTION);
        if (confirmacao == JOptionPane.YES_OPTION) {
            try {
                agendamentoDAO.excluir(idSelecionado);
                JOptionPane.showMessageDialog(this, "Reserva cancelada!");
                atualizarTabelaAgendamentos();
                idSelecionado = -1;
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, "Erro ao excluir: " + ex.getMessage());
            }
        }
    }
}