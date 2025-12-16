package faculdade.programacao.model;

public class Pessoa {
    private Integer id_pessoa;
    private String nome;
    private String endereco;
    private String telefone;
    private String email;


    public Pessoa(){

    }


    public Pessoa(Integer id_pessoa, String nome, String endereco, String telefone, String email){
        this.id_pessoa = id_pessoa;
        this.nome = nome;
        this.endereco = endereco;
        this.telefone = telefone;
        this.email = email;
    }

    public Integer getId_pessoa() {
        return id_pessoa;
    }
    public void setId_pessoa(Integer id_pessoa) {
        this.id_pessoa = id_pessoa;
    }
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public String getEndereco() {
        return endereco;
    }
    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }
    public String getTelefone() {
        return telefone;
    }
    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }

    
}
