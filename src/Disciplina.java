public class Disciplina {
    private int id;
    private String nome;
    private String curso;
    private String tipoLaboratorio;
    private String campus;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getCurso() { return curso; }
    public void setCurso(String curso) { this.curso = curso; }

    public String getTipoLaboratorio() { return tipoLaboratorio; }
    public void setTipoLaboratorio(String tipoLaboratorio) { this.tipoLaboratorio = tipoLaboratorio; }

    public String getCampus() { return campus; }
    public void setCampus(String campus) { this.campus = campus; }

    @Override
    public String toString() {
        return nome;
    }
}