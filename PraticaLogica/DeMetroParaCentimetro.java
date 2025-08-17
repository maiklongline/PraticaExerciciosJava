package PraticaLogica;

import java.util.Scanner;

public class DeMetroParaCentimetro {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        System.out.println("informe o valor em metros:");
        int metros = ler.nextInt();

        double centimetros = metros * 100;
        System.out.println("O valor em centímetros é: " + centimetros);
    }
}
