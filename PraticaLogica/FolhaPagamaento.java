package PraticaLogica;

import java.util.Scanner;

public class FolhaPagamaento {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        // Este código tem como finalidade simular uma folha de pagamento de um funcionário.
        //Neste código vou incrementar uma idéia onde, o valor ultrapasse um certo valor aplicar um bónus.
        System.out.println("---Abrindo folha de pagamento---");
        System.out.println("Digite o nome do funcionário:");
        String nomeFuncio = ler.nextLine();
        System.out.println("Digite o valor da hora do funcionário:");
        double valorHora = ler.nextDouble();
        System.out.println("Informe as horas trabalhadas do funcionário:");
        double horasMensais = ler.nextDouble();

        double valorBonus = 300;

        double salarioBruto = horasMensais * valorHora;

        if (salarioBruto > 3200){
            salarioBruto += valorBonus;
        }
        valorBonus = salarioBruto;

        double ir = salarioBruto * 0.11;
        double inss = salarioBruto * 0.08;
        double sindicato = salarioBruto * 0.05;

        double salarioLiquido = salarioBruto - ir - inss - sindicato;

        if(salarioLiquido > 5000){
            System.out.println("Você foi bem demais!!");
        }

        System.out.println("Caro "+nomeFuncio+" aqui está sua folha de pagamento:");
        System.out.printf("o seu salário bruto definido é um total de %.2f%n ", salarioBruto);
        System.out.printf("Seu primeiro desconto definido pelo imposto de renda: R$%.2f%n",ir);
        System.out.printf("Seu primeiro desconto definido pelo inss: R$%.2f%n",inss);
        System.out.printf("Seu primeiro desconto definido pelo sindicato: R$%.2f%n",sindicato);
        System.out.println("Seu salário líquido após os descontos:");
        System.out.printf("Seu salário final de R$%.2f%n", salarioLiquido);
        System.out.printf("Bônus aplicado: R$%.2f%n", valorBonus);


    }
}
