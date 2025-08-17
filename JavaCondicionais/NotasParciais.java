package JavaCondicionais;

import java.util.Scanner;

public class NotasParciais {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        System.out.println("Informe as suas duas notas:");
        int nota1 = ler.nextInt();
        int nota2 = ler.nextInt();

        int media = (nota1 + nota2) /2;

        if (media == 10) {
            System.out.println("APROVADO COM DISTINÇÃO");
        }else if (media >= 7){
            System.out.println("APROVADO");
        }else{
            System.out.println("REPROVADO");
        }
    }
}
