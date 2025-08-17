package JavaCondicionais;

import java.util.Scanner;

public class MaiorEntre3Numeros {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        System.out.println("Informe o primeiro número");
        int num1 = ler.nextInt();
        System.out.println("Informe o segundo número");
        int num2 = ler.nextInt();
        System.out.println("Informe o terceiro número");
        int num3 = ler.nextInt();

        int maior = 0;
        if (num1 > num2 && num1 > num3){
            maior = num1;
        }else if (num2 > num1 && num2 > num3){
            maior = num2;
        }else if (num3 > num1 && num3 > num2){
            maior = num3;
        }else{
            System.out.println("São números iguais");
        }

        System.out.println("O número maior é: " + maior);
    }
}
