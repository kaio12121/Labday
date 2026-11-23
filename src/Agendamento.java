import java.sql.Date;
import java.sql.Time; 

public class Agendamento {
    private int id;
    private int idUsuario;
    private int idLaboratorio;
    private int idDisciplina;
    private Date dataAgendamento;
    private Time horaInicio;
    private Time horaFim;
    private String nomeLaboratorio;
    private String campusLaboratorio;
    private String nomeDisciplina;
    
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getIdUsuario() { return idUsuario; }
    public void setIdUsuario(int idUsuario) { this.idUsuario = idUsuario; }

    public int getIdLaboratorio() { return idLaboratorio; }
    public void setIdLaboratorio(int idLaboratorio) { this.idLaboratorio = idLaboratorio; }

    public int getIdDisciplina() { return idDisciplina; }
    public void setIdDisciplina(int idDisciplina) { this.idDisciplina = idDisciplina; }

    public Date getDataAgendamento() { return dataAgendamento; }
    public void setDataAgendamento(Date dataAgendamento) { this.dataAgendamento = dataAgendamento; }

    public Time getHoraInicio() { return horaInicio; }
    public void setHoraInicio(Time horaInicio) { this.horaInicio = horaInicio; }

    public Time getHoraFim() { return horaFim; }
    public void setHoraFim(Time horaFim) { this.horaFim = horaFim; }

    public String getNomeLaboratorio() { return nomeLaboratorio; }
    public void setNomeLaboratorio(String nomeLaboratorio) { this.nomeLaboratorio = nomeLaboratorio; }

    public String getCampusLaboratorio() { return campusLaboratorio; }
    public void setCampusLaboratorio(String campusLaboratorio) { this.campusLaboratorio = campusLaboratorio; }

    public String getNomeDisciplina() { return nomeDisciplina; }
    public void setNomeDisciplina(String nomeDisciplina) { this.nomeDisciplina = nomeDisciplina; }
}