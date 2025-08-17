package JavaCondicionais;

import java.util.Scanner;

public class VerificacaoCaracter {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        System.out.println("--Verificação de letra--");
        System.out.println("Informe o carácter");
        char carac = ler.next().charAt(0);
        //O uso do char para comparações somente é possível com as aspas simples.
        //Já que é um tipo primitivo e como todos os exemplos de tipos primitivos
        // o uso dos sinais de comparação permitido como (==).

        //Agora se eu querer utilizar o .equals(), onde somente é permitido para classes como a String.
        //Somente funcionando para objetos este método.

        if (carac == 'f' || carac == 'F'){
            System.out.println("Sexo FEMININO");
        } else if (carac == 'm' || carac == 'M') {
            System.out.println("Sexo MASCULINO");
        }else{
            System.out.println("SEXO INVÁLIDO");
        }

    }
}
