package JavaCondicionais;

import java.util.Scanner;

public class VogalConsoante {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        System.out.println("O que é vogal ou consoante???");
        System.out.println("Digite a letra:");
        String letra = ler.next();

        if (letra.equalsIgnoreCase("a") || letra.equalsIgnoreCase("e") ||
        letra.equalsIgnoreCase("i") || letra.equalsIgnoreCase("o")||
        letra.equalsIgnoreCase("u")){
            //o uso do || permite que eu saiba qual a correta entre outras opções, que seria sempre
            //parar na que é verdadeira.
            //O .equals() só aceita um argumento, que seria só aceita uma String por vez.
            System.out.println("É uma vogal");
        }else{
            System.out.println("São consoantes");
        }

    }
}
