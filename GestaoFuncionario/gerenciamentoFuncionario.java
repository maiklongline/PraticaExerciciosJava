package GestaoFuncionario;

import java.util.Scanner;

public class gerenciamentoFuncionario {

    static Scanner  ler = new Scanner(System.in);
    public static void main(String[] args) {
        Funcionario func1 = new Funcionario("Maikon" , 2445,5,'M');
        func1.calcularReajuste();
        func1.folhaPagamento();

        Funcionario funcH = new Funcionario("Jhoni" , 12 , 24,1 , 'M');
        funcH.calcularReajuste();
        funcH.folhaPagamento();



    }












}
