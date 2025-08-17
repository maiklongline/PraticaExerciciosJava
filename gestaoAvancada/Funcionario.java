package gestaoAvancada;

abstract class Funcionario {

    private String nome;
    private String dataNascimento;
    protected double salario;


    public Funcionario(String cargo,String nome, String dataNascimento, double salario){

        this.nome = nome;
        this.dataNascimento = dataNascimento;
        this.salario = salario;
    }


    public String getNome(){
        return nome;
    }

    public void setNome(String nome){
        this.nome = nome;
    }

    public String getDataNascimento(){
        return dataNascimento;
    }

    public void setDataNascimento(String dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    public double getSalario(){
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    //método abstrato
    public abstract double calcularBonus();

    public abstract String categoriaFuncionario();

    public abstract  double ajusteSalarial(double imposto);

    void exibirDados(){
        System.out.println("Nome: " + nome);
        System.out.println("Data de nascimento: " + dataNascimento);
        System.out.println("Salário original: " + salario);
        System.out.println();
    }



}


