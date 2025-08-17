package PraticaLogica;

import java.util.Scanner;

public class SomaDeDoisNumeros {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        System.out.println("Informe dois números:");
        int num1 = ler.nextInt();
        int num2 = ler.nextInt();

        int soma = num1 + num2;
        System.out.println("O resultado = "+ soma);
    }
}
