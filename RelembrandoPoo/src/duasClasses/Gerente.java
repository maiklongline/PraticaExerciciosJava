package duasClasses;

public class Gerente {
    private String nome;

    public Gerente(){
    }

    public Gerente(String nome){
        this.setNome(nome);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String toString(){
        return "Nome:" + nome;
    }
}
