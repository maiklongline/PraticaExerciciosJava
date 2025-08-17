package PraticaLogica;

import java.util.Scanner;

public class LojaDeTintas {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        System.out.print("Informe o tamanho em metros da área: ");
        int metros =ler.nextInt();

        // A cada 1 litro equivale 3 metros.
        double litros = metros /3.0;
            //Utilizando a classe Math.ceil, é possível definir com que haja um
        // arredondamento do valor anterior e transformado em inteiro
         int quantidadeLatas = (int) Math.ceil(litros / 18);
            //O valor de cada lata multiplicado pelo valor de cada lata.
         double valorFinal = quantidadeLatas * 80.0;

        System.out.println("Sua nota -------");
        System.out.println("A quantidade de latas necessárias para sua área: " + quantidadeLatas);
        System.out.println("O valor total é --> " + valorFinal);

    }
}
