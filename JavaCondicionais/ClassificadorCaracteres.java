package JavaCondicionais;

import java.util.Scanner;

public class ClassificadorCaracteres {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        System.out.println("Informe um carácter: (Letra, número ou carácter especial).");
        String caracter = ler.next();

        char c = caracter.charAt(0);
        //O uso do .charAt(), tem como função extrair o carácter da String.
        //Tive que fazer com que a nova variável recebesse o valor da String, pois seria a única maneira
        // com que fosse possível utilizar os métodos da classe Character.

        if (caracter.length() == 1) {
            if (Character.isLetter(c)){
                //O uso da classe Character, ajuda que haja uma certa classificação.
                System.out.println("Sua letra... ");
                if (caracter.equalsIgnoreCase("a") || (caracter.equalsIgnoreCase("e") ||
                        (caracter.equalsIgnoreCase("i") || (caracter.equalsIgnoreCase("o")
                                || (caracter.equalsIgnoreCase("u")))))) {
                    System.out.println("É UMA VOGAL");
                }else{
                    System.out.println("É UMA CONSOANTE");
                }
            } else if (Character.isDigit(c)) {
                System.out.println("É um número");
            }else{
                System.out.println("Símbolo especial");
            }
        }else{
            System.out.println("Digite somente um número!!!");
        }
    }
}

