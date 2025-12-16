package faculdade.programacao.model;

public class Disciplina {
    private Integer id_disciplina;
    private String nome_disciplina;
    private Professor professor;

    public Disciplina(){

    }

    public Disciplina(Integer id_disciplina, String nome_disciplina, Professor professor){
        this.id_disciplina = id_disciplina;
        this.nome_disciplina = nome_disciplina;
        this.professor = professor;
    }

    public Integer getId_disciplina() {
        return id_disciplina;
    }

    public void setId_disciplina(Integer id_disciplina) {
        this.id_disciplina = id_disciplina;
    }
    public String getNome_disciplina() {
        return nome_disciplina;
    }

    public void setNome_disciplina(String nome_disciplina) {
        this.nome_disciplina = nome_disciplina;
    }

    public Professor getProfessor() {
        return professor;
    }

    public void setProfessor(Professor professor) {
        this.professor = professor;
    }

    @Override
    public String toString() {
        return this.getNome_disciplina();
    }
}
