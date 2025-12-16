package faculdade.programacao.model;

public class Aluno {
    private Integer id_aluno;
    private String matricula;
    private String nome_pai;
    private String nome_mae;
    private Pessoa pessoa;

    public Aluno(){

    }

    public Aluno(Integer id_aluno, String matricula, String nome_pai, String nome_mae, Pessoa pessoa){
        this.id_aluno = id_aluno;
        this.matricula = matricula;
        this.nome_pai = nome_pai;
        this.nome_mae = nome_mae;
        this.pessoa = pessoa;
    }

    public Integer getId_aluno() {
        return id_aluno;
    }

    public void setId_aluno(Integer id_aluno) {
        this.id_aluno = id_aluno;
    }
    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public String getNome_pai() {
        return nome_pai;
    }

    public void setNome_pai(String nome_pai) {
        this.nome_pai = nome_pai;
    }

    public String getNome_mae() {
        return nome_mae;
    }

    public void setNome_mae(String nome_mae) {
        this.nome_mae = nome_mae;
    }

    public Pessoa getPessoa() {
        return pessoa;
    }

    public void setPessoa(Pessoa pessoa) {
        this.pessoa = pessoa;
    }

    @Override
    public String toString(){
        return this.matricula;
    }
}
