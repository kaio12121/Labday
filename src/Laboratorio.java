public class Laboratorio {

    private int id;
    private int capacidade;
    private int andar;
    private String nome;
    private String tipo;
    private String sala;
    private String campus;
    private String status;

    public int getId() {return id;}
    public void setId(int id) {this.id = id;}

    public int getCapacidade() {return capacidade;}
    public void setCapacidade(int capacidade) {this.capacidade = capacidade;}

    public int getAndar() {return andar;}
    public void setAndar(int andar) {this.andar = andar;}

    public String getNome() {return nome;}
    public void setNome(String nome) {this.nome = nome;}
 
    public String getTipo() {return tipo;}
    public void setTipo(String tipo) {this.tipo = tipo;}

    public String getSala() {return sala;}
    public void setSala(String sala) {this.sala = sala;}

    public String getCampus() {return campus;}
    public void setCampus(String campus) {this.campus = campus;}

    public String getStatus() {return status;}
    public void setStatus(String status) {this.status = status;}

    @Override 
    public String toString() {
        return nome + "-" + campus + "(sala" + sala+ ")";
    }
}
