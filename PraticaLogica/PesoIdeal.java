package PraticaLogica;

import java.util.Scanner;

public class PesoIdeal {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        System.out.println("Informe sua altura:");
        double altura = ler.nextDouble();
        System.out.println("Informe seu sexo:");
        char sexo = ler.next().charAt(0); //leitura via teclado, para esse tipo de dado(char).

        System.out.println("Informe seu peso");
        double peso = ler.nextDouble();

        double pesoIdealHomem = (72.7 * altura) - 58;
        double pesoIdealMulher = (62.1 * altura) - 44.7;

        System.out.println("Sua altura: "+altura);
        System.out.println("Seu sexo: "+sexo);
        System.out.println("Peso ideal para homem: "+pesoIdealHomem);
        System.out.println("Peso ideal para mulher: "+pesoIdealMulher);
    }
}
