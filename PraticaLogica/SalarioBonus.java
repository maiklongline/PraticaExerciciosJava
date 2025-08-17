package PraticaLogica;

import java.util.Scanner;

public class SalarioBonus {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
         //Parecido com o último, só que há envolvido um valor de bonús após os descontos.
        double valorHora = 32.5;
        System.out.print("O  valor da hora pelas normas da empresa --> " + valorHora+ "\n");

        System.out.println("Digite as horas trabalhadas:");
        double horasTrabalhadas = ler.nextDouble();

        double salarioBruto=  horasTrabalhadas * valorHora;
        double bonus = 250.0;

        double ir = salarioBruto * 0.11;
        double inss = salarioBruto * 0.08;
        double sindicato = salarioBruto * 0.05;

        double salarioDescontos = salarioBruto - ir - inss - sindicato;
        double salarioLiquido = salarioDescontos + bonus;

        System.out.println("salário inicial:" + salarioBruto);
        System.out.println("---------Descontos obrigatórios------");
        System.out.print("Imposto de renda: " + ir + "\n");
        System.out.print("INSS: " + inss + "\n");
        System.out.print("Sindicato: " + sindicato + "\n");

        System.out.println("---Salário Aplicado os descontos---");
        System.out.println("Valor de desconto: " + salarioDescontos);

        System.out.println("Salário Liquído(Com bónus de 250 reais)." + salarioLiquido);
    }
}
