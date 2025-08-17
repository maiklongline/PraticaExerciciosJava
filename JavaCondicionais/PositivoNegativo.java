package JavaCondicionais;

import java.util.Scanner;

public class PositivoNegativo {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        System.out.println("Informe um número:");
        int num = ler.nextInt();

        if (num > 0){
            System.out.println("Número positivo");
        }else if(num < 0){
            System.out.println("Número negativo");
        }else{
            System.out.println("Este número é o meio termo.");
        }


    }
}
