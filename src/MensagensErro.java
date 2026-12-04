import javax.swing.JOptionPane;
import java.awt.Component;
import java.sql.SQLException;

/** Traduz os códigos de erro mais comuns do MySQL para frases que o usuário entende. */
public class MensagensErro {

    public static void mostrar(Component pai, SQLException ex, String acao) {
        String detalhe;
        switch (ex.getErrorCode()) {
            case 1062:
                detalhe = "Já existe um registro com esses dados (valor repetido).";
                break;
            case 1451:
                detalhe = "Este registro está em uso (por exemplo, em agendamentos) e não pode ser excluído.";
                break;
            case 1452:
                detalhe = "Um dos itens ligados a este registro não existe.";
                break;
            case 3819:
                detalhe = "Algum valor não respeita as regras do banco (por exemplo, andar acima do limite do campus).";
                break;
            case 1265:
            case 1406:
                detalhe = "Algum valor é inválido ou grande demais para o campo.";
                break;
            default:
                detalhe = "Detalhe: " + ex.getMessage();
        }
        JOptionPane.showMessageDialog(pai, "Não foi possível " + acao + ".\n" + detalhe,
                "Erro do Banco", JOptionPane.ERROR_MESSAGE);
    }

    public static void conexao(Component pai, RuntimeException ex) {
        JOptionPane.showMessageDialog(pai,
                "Não foi possível acessar o banco de dados.\n" + ex.getMessage(),
                "Erro de Conexão", JOptionPane.ERROR_MESSAGE);
    }
}
