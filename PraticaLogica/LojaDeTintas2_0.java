package PraticaLogica;

import java.security.CodeSource;
import java.util.Scanner;

public class LojaDeTintas2_0 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        System.out.print("Informe o tamanho em metros da área: ");
        int metros =ler.nextInt();

        // A cada 1 litro equivale 6 metros.
        double litros = (metros /6.0) * 1.10;
        //Utilizando a classe Math.ceil, é possível definir com que haja um
        // arredondamento do valor anterior e transformado em inteiro
        int quantidadeLatas = (int) Math.ceil(litros / 18);
        //cálculo para saber a quantidade de galões precisos e arredondamento necessário.
        int quantidadeGaloes = (int) Math.ceil(litros / 3.6);

        double valorLatas = quantidadeLatas * 80.0;
        double valorGaloes = quantidadeGaloes * 25.0;


        // Caso seja necessário, ter latas e galões juntos.
        int misturaLatas = (int)(litros / 18);
        System.out.println(misturaLatas);
        double faltaTinta = litros - (misturaLatas * 18);
        int misturaGaloes = (int) Math.ceil(litros / 3.6);

//        System.out.println(faltaTinta);
//        System.out.println(misturaGaloes);

        //O valor de cada um.
        double valorFinal = (misturaLatas * 80.0) + (misturaGaloes * 25.0);

        System.out.printf("Caso compre somente latas o valor fica -> R$%.2f%n ", valorLatas);
        System.out.printf("Caso compre somente galoes o valor fica -> R$%.2f%n ", valorGaloes);

        System.out.printf("O valor total a ser pago é -> R$%.2f" , valorFinal);
    }

}
