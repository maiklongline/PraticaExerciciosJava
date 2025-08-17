package praticaEncapsulamento;

public class Pessoa {
    private String nome;
    private int dataNascimento;
    private double altura;
    private boolean ativo;


    public Pessoa(String nome, int dataNascimento, double altura, boolean ativo){
        this.nome = nome;
        this.dataNascimento = dataNascimento;
        this.altura = altura;
        this.ativo = ativo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(int dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }

    public void exibirDados(){
        System.out.printf(" Nome: %s%n data de nascimento: %d%n altura: %.2f%n %b%n", nome, dataNascimento,
                altura,ativo);
    }
}



