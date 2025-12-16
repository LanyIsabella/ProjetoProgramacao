package faculdade.programacao.model;

public class Diario {
    private Integer id_diario;
    private Boolean status;
    private Aluno aluno;
    private Turma turma;
    private Periodo periodo;
    private Disciplina disciplina;

    public Diario(){

    }

    public Diario(Integer id_diario, Boolean status, Aluno aluno, Turma turma, Nota nota, Periodo periodo, Disciplina disciplina){
        this.id_diario = id_diario;
        this.status = status;
        this.aluno = aluno;
        this.turma = turma;
        this.periodo = periodo;
        this.disciplina = disciplina;
    }

    public Integer getId_diario() {
        return id_diario;
    }

    public void setId_diario(Integer id_diario) {
        this.id_diario = id_diario;
    }
    public Boolean getStatus() {
        return status;
    }

    public void setStatus(Boolean status) {
        this.status = status;
    }

    public Aluno getAluno() {
        return aluno;
    }

    public void setAluno(Aluno aluno) {
        this.aluno = aluno;
    }

    public Turma getTurma() {
        return turma;
    }

    public void setTurma(Turma turma) {
        this.turma = turma;
    }

    public Periodo getPeriodo() {
        return periodo;
    }

    public void setPeriodo(Periodo periodo) {
        this.periodo = periodo;
    }

    public Disciplina getDisciplina() {
        return disciplina;
    }

    public void setDisciplina(Disciplina disciplina) {
        this.disciplina = disciplina;
    }

    @Override
    public String toString() {
        return this.id_diario.toString();
    }
}
