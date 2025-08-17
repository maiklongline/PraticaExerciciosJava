package PraticaLogica;

import java.util.Scanner;

public class SalarioDescontos {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        System.out.print("Informe o número de horas trabalhadas no mês: ");
        int horasMensais = ler.nextInt();

        System.out.print("Informe o valor de sua hora: ");
        int valorHora = ler.nextInt();
        int salarioBruto = horasMensais * valorHora;

        double impostoRenda = salarioBruto  * 0.11; //porcentagem * (valor / 100) - parte de 100
        //Isso irá servir quando precisamos saber quantos reais de são de x% de um valor. (A formúla acima).
        // como funciona este cálculo, para que eu possa saber a parte desse todo, eu preciso primeiro
        //dividir o que é necessário para retirar pelo valor total (100). Com isso multiplicar o valor,
        //que irá ser retirado.
        double inss = salarioBruto * 0.08;
        double sindicato = salarioBruto * 0.05;

        double salarioLiquido = salarioBruto - impostoRenda - inss - sindicato;

        System.out.println("Seu salário referido ao mês: " + salarioBruto);
        System.out.println("Desconto do imposto de renda -> " + impostoRenda);
        System.out.println("Desconto do INSS -> " + inss);
        System.out.println("Desconto do sindicato -> " + sindicato);

        System.out.println("Seu salário líquido e final é: " + salarioLiquido);

    }
}
