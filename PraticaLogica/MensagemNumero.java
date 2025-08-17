package PraticaLogica;

import java.util.Scanner;

public class MensagemNumero {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        System.out.println("O número:");
        int num = ler.nextInt();

        System.out.println("O número informado é: " + num);
    }
}
