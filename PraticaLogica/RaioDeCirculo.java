package PraticaLogica;

import java.util.Scanner;

public class RaioDeCirculo {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        System.out.println("Qual o raio do círculo:");
        int raio = ler.nextInt();

        int diametro = 2 * raio;
        double circuferencia = Math.PI;
        double areDoCirculo = circuferencia * (raio * raio);

        System.out.println("A área do círculo é: " + areDoCirculo);
    }
}
