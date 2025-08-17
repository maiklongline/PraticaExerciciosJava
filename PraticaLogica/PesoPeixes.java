package PraticaLogica;

import java.util.Scanner;

public class PesoPeixes {
    //preciso saber o peso, e o dado de uso um double.
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        System.out.println("Qual o peso dos peixes?");
        double peso = ler.nextDouble();

        double excesso = Math.max(0, 50); // A classe math garante que o excesso nunca
        // seja negativo, mesmo que o peso seja menor que 50.
        double multa = excesso * 4.0;

        System.out.println("Excesso de peso: " + excesso);
        System.out.println("Valor da multa: " + multa);
    }
}
