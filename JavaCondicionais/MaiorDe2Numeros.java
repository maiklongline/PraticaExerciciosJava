package JavaCondicionais;

import java.util.Scanner;

public class MaiorDe2Numeros {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);

        System.out.println("Informe dois números");
        int num1 = ler.nextInt();
        int num2 = ler.nextInt();

        int maior = 0;
        if (num1 > num2){
            maior = num1;
        }else{
            maior = num2;
        }

        System.out.println("O maior número é: " + maior);
    }
}
