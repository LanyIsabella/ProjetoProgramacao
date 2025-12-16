package faculdade.programacao.model;

public class Turma {
    private Integer id_turma;
    private String nome_turma;

    public Turma(){

    }

    public Turma(String nome_turma){
        this.nome_turma = nome_turma;
    }

    public Turma(Integer id_turma, String nome_turma){
        this.id_turma = id_turma;
        this.nome_turma = nome_turma;
    }

    public Integer getId_turma() {
        return id_turma;
    }

    public void setId_turma(Integer id_turma) {
        this.id_turma = id_turma;
    }
    public String getNome_turma() {
        return nome_turma;
    }

    public void setNome_turma(String nome_turma) {
        this.nome_turma = nome_turma;
    }

    @Override
    public String toString() {
        return this.getNome_turma();
    }
}
