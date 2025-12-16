package faculdade.programacao.model;

public class Professor {

    private Integer id_professor;
    private String matricula;
    private Pessoa pessoa;

    public Professor() {

    }

    public Professor(Integer id_professor, String matricula, Pessoa pessoa) {
        this.id_professor = id_professor;
        this.matricula = matricula;
        this.pessoa = pessoa;
    }

    public Integer getId_professor() {
        return id_professor;
    }

    public void setId_professor(Integer id_professor) {
        this.id_professor = id_professor;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public Pessoa getPessoa() {
        return pessoa;
    }

    public void setPessoa(Pessoa pessoa) {
        this.pessoa = pessoa;
    }

    @Override
    public String toString() {
        return this.matricula; 
    }
}
