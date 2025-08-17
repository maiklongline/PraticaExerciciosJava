package PraticaLogica;

import java.util.Scanner;

public class ClassificacaoNumeros {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        System.out.print("Informe dois números: ");
        int num1 = ler.nextInt();
        int num2 = ler.nextInt();

        System.out.print("Informe um número decimal: ");
        double num3 = ler.nextDouble();

        System.out.println("------Classificação-------");
        //int a = (2 * num1) * (2 / num2);
        // Ao utilizar desta maneira, inverte a lógica (tá dividindo 2 pelo número, e não o número por 2)
        double a = (2 * num1) * (num2 / 2.0);
        //Desta maneira, num2 / 2 com dois int trunca a divisão (ex: 3 / 2 = 1)
        double b = (3 * num1) + num3;
        double c = Math.pow(num3, 3);

        System.out.println("O produto do dobro do primeiro com metade do segundo -> " + a);
        System.out.println("A soma do triplo do primeiro com o terceiro -> " + b);
        System.out.println("O terceiro elevado ao cubo ->" + c);
    }
}
