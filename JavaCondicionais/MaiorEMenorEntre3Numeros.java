package JavaCondicionais;


import java.util.Scanner;

public class MaiorEMenorEntre3Numeros {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);

        System.out.println("Informe o primeiro número");
        int num1 = ler.nextInt();
        System.out.println("Informe o segundo número");
        int num2 = ler.nextInt();
        System.out.println("Informe o terceiro número");
        int num3 = ler.nextInt();

        int maior =num1;
        int menor = num1;

        /*if (num1 > num2 && num1 > num3){
            maior = num1;
        }else if (num2 > num1 && num2 > num3){
            maior = num2;
        } else if (num3 > num1 && num3 > num2) {
            maior = num3;
        }else{
            System.out.println("Os números são iguais.");
        }

        if (num1 < num2 && num1 < num3){
            menor = num1;
        }else if (num2 < num1 && num2 < num3){
            menor = num2;
        }else if (num3 < num1 && num3 < num2){
            menor = num3;
        }else{
            System.out.println("Os números são iguais.");
        }*/
        //Abaixo a reformulação do código acima.
        //O motivo é eu preciso comparar os números entre eles não sobre 0, que seria
        //de primeira instância iniciar com o primeiro valor, podendo já ser comparado na sequência.

        if (num2 > maior ) {
            maior = num2;
        }
        if(num3 > maior){
            maior = num3;
        }
        if (num2 < menor) {
            menor = num2;
        }
        if (num3 < menor){
            menor = num3;
        }

        System.out.println("Classificação:");
        System.out.println("O número maior: "+ maior);
        System.out.println("O número menor: "+menor);

    }
}
