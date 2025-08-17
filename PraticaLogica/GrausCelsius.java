package PraticaLogica;

import java.util.Scanner;

public class GrausCelsius {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        System.out.println("informe sua temperatura em graus");
        int celsius= ler.nextInt();

        double fahre = (celsius * 1.8) + 32;
        System.out.println("a conversão de fahrenheit para celsius é:" + fahre);
    }
}
