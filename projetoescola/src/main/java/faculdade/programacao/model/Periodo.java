package faculdade.programacao.model;

public class Periodo {
    private Integer id_periodo;
    private String nome_periodo;

    public Periodo(){

    }

    public Periodo(Integer id_periodo, String nome_periodo){
        this.id_periodo = id_periodo;
        this.nome_periodo = nome_periodo;
    }

    public Integer getId_periodo() {
        return id_periodo;
    }

    public void setId_periodo(Integer id_periodo) {
        this.id_periodo = id_periodo;
    }
    public String getNome_periodo() {
        return nome_periodo;
    }

    public void setNome_periodo(String nome_periodo) {
        this.nome_periodo = nome_periodo;
    }
    
    @Override
    public String toString() {
        return this.getNome_periodo();
    }
}
