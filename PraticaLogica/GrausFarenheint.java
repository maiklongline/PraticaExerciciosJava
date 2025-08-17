package PraticaLogica;

import java.util.Scanner;

public class GrausFarenheint {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        System.out.println("informe sua temperatura em fahrenheit:");
        int fahre = ler.nextInt();

        int celsius = (5 * (fahre-32)/9);
        System.out.println("a conversão de fahrenheit para celsius é:" + celsius);
    }
}
