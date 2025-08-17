package GestaoFuncionario;

//dois tipos de funcionários, assalariados e horistas/freelancer;
public class Funcionario {
     private String nome;
    private double salario;
    private double valorHora;
    private int diasTrabalhados;
    private int tempoServico;
    private char turno;

    //assalariados
    public Funcionario(String nome, double salario, int tempoServico, char turno) {
        this.nome = nome;
        this.salario = salario;
        this.tempoServico = tempoServico;
        this.turno = turno;
    }

    public Funcionario(String nome, double valorHora , int diasTrabalhados, int tempoServico, char turno){
        this.nome = nome;
        this.valorHora = valorHora;
        this.salario = valorHora * diasTrabalhados; //calculo automático;
        this.tempoServico = tempoServico;
        this.turno = turno;
    }

    public String getNome() {
        return nome;
    }

    public double getSalario() {
        return salario;
    }

    public int getTempoServico() {
        return tempoServico;
    }

    public char getTurno() {
        return turno;
    }

    // além de enviar, vai receber parametros
    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    public void setTempoServico(int tempoServico) {
        this.tempoServico = tempoServico;
    }

    public void setTurno(char turno) {
        this.turno = turno;
    }

    public double calcularReajuste() {

        double reajuste = 0;
        if (this.salario <= 280) {
            reajuste = 0.2;
        } else if (this.salario > 281 && this.salario <= 700) {
            reajuste = 0.15;
        } else if (this.salario > 701 && this.salario <= 1500) {
            reajuste = 0.1;
        } else {
            reajuste = 0.05;
        }



        double aumento = this.salario * reajuste;

        return aumento;
    }

        public void aplicarReajuste() {
            double aumento = calcularReajuste();
            System.out.printf("\nAumento salarial para %s: R$%.2f (%.1f%%)%n",
                    this.nome, aumento, aumento/this.salario*100);
            this.salario += aumento;
            System.out.printf("Novo salário: R$%.2f%n%n", this.salario);

    }

    public double impostoRenda (){
        double isencao = 0;

        if (this.salario <= 2000){
            isencao = 0;
        } else if( this.salario> 2001 && this.salario <= 3500) {
            isencao = 0.08;
        } else if (this.salario > 3500 && this.salario < 5000) {
            isencao = 0.18;
        }else {
            isencao = 0.27;
        }

        return this.salario * isencao;
    }

    public void folhaPagamento(){
        System.out.println("Solução final da sua folha " + this.nome);
        System.out.println("Salário bruto: " + this.salario);

        double sindicato = this.salario * 0.03;
        double inss = this.salario * 0.1;
         double descontoIr = impostoRenda();

        double fgts = this.salario * 0.11;

        double salarioLiquido = this.salario - (sindicato + inss + descontoIr );

        System.out.printf("desconto do sindicato %.2f%n " , sindicato);
        System.out.printf("desconto do aplicado pelo inss %.2f%n " , inss);
        System.out.printf("desconto do aplicado pelo inss: %.2f%n" , descontoIr);
        System.out.printf("Valor do seu fgts %.2f%n", fgts );
        System.out.printf("Seu salário final, R$%.2f%n%n" , salarioLiquido);

    }
}



