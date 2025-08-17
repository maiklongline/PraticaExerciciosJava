package PraticaLogica;

import java.sql.SQLOutput;
import java.util.Scanner;

public class NotasBimestrais {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        System.out.println("Informe as 4 notas: ");
        int nota1 = ler.nextInt();
        int nota2 = ler.nextInt();
        int nota3 = ler.nextInt();
        int nota4 = ler.nextInt();

        double media = (nota1 + nota2 + nota3 + nota4) / 4.0;
        System.out.println("Sua média é - " + media);
    }
}
