package duasClasses;

public class Funcionario {
    private String nome;
    private double salario;

    public Funcionario(){
    }

    public Funcionario(String nome, double salario){
        this.setNome(nome); /* Dúvida refente para saber qual a diferença uso this.variável = variável,
        para esta maneira */
        this.setSalario(salario);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getSalario() {
        return salario;
    }

    private void setSalario(double salario) {
        this.salario = salario;
    }

    public void alterarSalario(Gerente gerente, double novoSalario){
        if(gerente != null){
            this.salario = novoSalario;
        }else{
            System.out.println("somente gerentes podem alterar");
        }
    }

    public String toString(){
        return "Nome:" + nome + "\nSalário: " + salario;
    }


}
