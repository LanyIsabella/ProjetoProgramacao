package faculdade.programacao.model;

public class Nota {
    private Integer id_nota;
    private Float nota;
    private Diario diario;

    public Nota(){

    }

    public Nota(Integer id_nota, Float nota){
        this.id_nota = id_nota;
        this.nota = nota;
        this.diario = diario;
    }

    public Integer getId_nota() {
        return id_nota;
    }

    public void setId_nota(Integer id_nota) {
        this.id_nota = id_nota;
    }
    public Float getNota() {
        return nota;
    }

    public void setNota(Float nota) {
        this.nota = nota;
    }

    public Diario getDiario() {
        return diario;
    }

    public void setDiario(Diario diario) {
        this.diario = diario;
    }

    @Override
    public String toString() {
        return this.getNota().toString();
    }
}
