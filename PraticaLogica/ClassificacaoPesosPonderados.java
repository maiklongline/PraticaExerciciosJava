package PraticaLogica;

import java.util.Scanner;

public class ClassificacaoPesosPonderados {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        System.out.println("Informe dois números inteiros ->");
        int num1 = ler.nextInt();
        int num2 = ler.nextInt();

        System.out.println("Informe um número decimal ->");
        double num3 = ler.nextDouble();

        int pesosPonderados = 2 + 3 + 5;

        double mediaPonderada = ((num1 * 2) + (num2 * 3) + (num3 * 5)) / pesosPonderados;
        double quadradoSoma = Math.pow(num1 + num3 , 2);

        double maior = 0,meio = 0, menor = 0;

        if (num1 > num2) {
            maior = num1;
        }else{
            maior = num2;
        }

        if (num3 > maior){
            maior = num3;
        }

        if (num1 < num2){
            menor = num1;
        }else{
            menor = num2;
        }

        if (num3 < menor){
            menor = num3;
        }

        if (num1 != maior && num1 != menor){
            meio = num1;
        }else if(num2 != maior && num2 != menor){
            meio = num2;
        }else{
            meio = num3;
        }


        System.out.println("A média ponderada é: " + mediaPonderada);
        System.out.println("O resultado do quadrado da soma: " + quadradoSoma);
        System.out.println("O maior número: " + maior);
        System.out.println("O número que não é considerado maior ou menor ->" + meio);
        System.out.println("O menor número: " + menor);

    }
}
