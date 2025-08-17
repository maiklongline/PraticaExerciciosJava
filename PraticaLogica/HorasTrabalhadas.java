package PraticaLogica;

import java.util.Scanner;

public class HorasTrabalhadas {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        System.out.print("Informe o número de horas trabalhadas no mês: ");
        int horasMensais = ler.nextInt();

        System.out.print("Informe o valor de sua hora: ");
        int valorHora = ler.nextInt();
        int valorTotal = horasMensais * valorHora;

        System.out.println("Seu salário referido ao mês: " + valorTotal);


    }
}
