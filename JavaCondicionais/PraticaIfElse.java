package JavaCondicionais;

import java.util.Scanner;

public class PraticaIfElse {

    static Scanner ler = new Scanner(System.in);

    public static void main(String[] args) {
        // maior(ler);
        // negativoPositivo(ler);
        // sexo(ler);
        // vogalConsoante(null);
        // notas(0, 0);
        // maiorde3(0, 0, 0);
        // prod3(0, 0, 0);
        // numDecrescente(0, 0, 0);
        // nomeNota(ler);
        // saudacao(ler);
         organizacaoTabajara(ler);
        // impostoRenda(ler);
        // gestaoFuncionario(ler);
        // impostoDeRenda(ler);
        // conceitoNotas(0, 0);
//        conceitoNotas(0, 0);
    }

    // será usado de forma INTERNA o método. Não necessário o public
    static void maior(Scanner ler) {// ao definir o static preciso definir um parâmentro dentro do método e na
                                    // classe main também.
        System.out.println("informe um número");
        int num1 = ler.nextInt();
        System.out.println("informe um número");
        int num2 = ler.nextInt();

        if (num1 > num2) {
            System.out.println("é o maior: " + num1);
        } else {
            System.out.println("é o maior: " + num2);
        }
    }

    static void negativoPositivo(Scanner ler) {
        System.out.println("informe um número");
        int num1 = ler.nextInt();

        if (num1 < 0) {
            System.out.println("Negativo ");
        } else if (num1 > 0) {
            System.out.println("Positivo");
        }

    }

    static void sexo(Scanner ler) {

        System.out.println("Informe o sexo: ");
        String letra = ler.nextLine();

        if (letra.equals("f")) {
            System.out.println("Feminino");
        } else if (letra.equals("m")) {
            System.out.println("Masculino");
        } else {
            System.out.println("Sexo Inválido");
        }

    }

    static void vogalConsoante(String letra) {
        System.out.println("informe a letra");
        letra = ler.nextLine();

        if (letra.equals("a") || letra.equals("e") ||
                letra.equals("i") || letra.equals("o") || letra.equals("u")) {
            System.out.println("é uma vogal: " + letra);
        } else {
            System.out.println("Consoante: " + letra);
        }
    }

    static void notas(int num1, int num2) {
        System.out.println("informe a primeira nota: ");
        num1 = ler.nextInt();
        System.out.println("informe a primeira nota: ");
        num2 = ler.nextInt();

        int media = (num1 + num2) / 2;
        if (media == 10) {
            System.out.println("Aprovado com distinção");
        } else if (media >= 7) {
            System.out.println("Aprovado");
        } else {
            System.out.println("Reprovado");
        }
    }

    static void maiorde3(int num1, int num2, int num3) {

        System.out.println("Informe o número: ");
        num1 = ler.nextInt();
        System.out.println("Informe o número: ");
        num2 = ler.nextInt();
        System.out.println("Informe o número: ");
        num3 = ler.nextInt();

        if (num1 > num2 && num1 > num3) {// o uso o && faz com que não entre somente na primeira condição
            System.out.println("Maior: " + num1);
        } else if (num2 > num1 && num2 > num3) {
            System.out.println("maiorb: " + num2);
        } else if (num3 > num1 && num3 > num2) {
            System.out.println("maiorc: " + num3);
        }

        if (num1 < num2 && num1 < num3) {
            System.out.println("Menor: " + num1);
        } else if (num2 < num1 && num2 < num3) {
            System.out.println("menorb: " + num2);
        } else if (num3 < num1 && num3 < num2) {
            System.out.println("menorc: " + num3);
        }

    }

    static void prod3(double preco1, double preco2, double preco3) {
        System.out.println("informe  valor do primeiro produto: ");
        preco1 = ler.nextInt();
        System.out.println("informe  valor do segundo produto: ");
        preco2 = ler.nextInt();
        System.out.println("informe  valor do terceiro produto: ");
        preco3 = ler.nextInt();

        if (preco1 < preco2 && preco1 < preco3) {
            System.out.println("comprar o  produto no valor " + preco1 + "");
        } else if (preco2 < preco1 && preco2 < preco3) {
            System.out.println("comprar o  produto no valor " + preco2 + "");
        } else if (preco3 < preco1 && preco3 < preco2) {
            System.out.println("comprar o  produto no valor " + preco3 + "");
        }
    }

    static void numDecrescente(int num1, int num2, int num3) {
        System.out.println("informe os números");
        num1 = ler.nextInt();
        num2 = ler.nextInt();
        num3 = ler.nextInt();

        // armazenar os valores para ter uma forma de resultado melhor, apos todas as
        // condições;
        int maior = 0, meio = 0, menor = 0;
        if (num1 > num2 && num1 > num3) {
            maior = num1;
            if (num2 > num3) {
                meio = num2;
                menor = num3;
            } else {
                meio = num3;
                menor = num2;
            }
        } else if (num2 > num1 && num2 > num3) {
            maior = num2;
            if (num3 > num1) {
                meio = num3;
                menor = num1;
            } else {
                meio = num1;
                menor = num3;
            }
        } else if (num3 > num1 && num3 > num2) {
            maior = num3;
            if (num2 > num1) {
                meio = num2;
                menor = num1;
            } else {
                meio = num1;
                menor = num2;
            }
        }

        System.out.println("os números em ordem descreente são: 1: " + maior + ", " + meio + ", " + menor + "");
    }

    static void nomeNota(Scanner ler) {
        System.out.println("Informe o nome do aluno");
        String nome = ler.nextLine();
        System.out.println("informe as notas do aluno");
        int nota1 = ler.nextInt(); // evitar quebra na leitura
        System.out.println("informe as notas do aluno");
        int nota2 = ler.nextInt();
        System.out.println("informe as notas do aluno");
        int nota3 = ler.nextInt();
        ler.nextLine();

        int media = (nota1 + nota2 + nota3) / 3;
        String resultado = "";

        if (media >= 7) {
            resultado = "aprovado";
        } else if (media >= 5 && media < 7) {
            resultado = "Em recuperação";

        } else {
            resultado = "Reprovado";
        }

        System.out.println("Você foi " + resultado + ": " + nome + " suas notas são: " + nota1 + " , " + nota2 + ", "
                + nota3 + ". Sua média: " + media + "");
    }

    static void saudacao(Scanner ler) {
        System.out.println("informe o horário da mensagem:");
        System.out.println("M - Matutino");
        System.out.println("V - vespertino");
        System.out.println("N - noturno");

        String saudacao = ler.nextLine();

        if (saudacao.equalsIgnoreCase("M")) {
            System.out.println("Bom dia");
        } else if (saudacao.equalsIgnoreCase("V")) {
            System.out.println("Boa Tarde");
        } else if (saudacao.equalsIgnoreCase("N")) {
            System.out.println("Boa noite");
        } else {
            System.out.println("Formato inválido");
        }
    }

    static void organizacaoTabajara(Scanner ler) {
        System.out.println("Informe o salário do funcíonário a ser designado:");
        double salario = ler.nextDouble();

        double reaj = 0;

        double aumento;

        if (salario <= 280) {
            reaj = 0.2;

        } else if (salario >= 281 && salario <= 700) {
            reaj = 0.15;
        } else if (salario >= 701 && salario < 1500) {
            reaj = 0.1;
        } else if (salario >= 1500) {
            reaj = 0.05;
        }

        aumento = salario * reaj;
        double novoSalario = salario + aumento;

        System.out.println("salario: " + salario);
        System.out.println("salario com reajuste " + reaj * 100);
        System.out.println("Valor de aumento: " + aumento);
        System.out.println("Valor definitivo: " + novoSalario);

    }

    static void impostoRenda(Scanner ler) {
        System.out.println("Informe seu salário :");
        double salario = ler.nextDouble();

        double imp = 0;

        if (salario <= 2000) {
            imp = 0;
        } else if (salario > 2000 && salario <= 3500) {
            imp = 0.08;
        } else if (salario > 3500 && salario <= 5000) {
            imp = 0.18;
        } else if (salario > 5000) {
            imp = 0.27;
        }

        double percentualImposto = imp * salario;
        double novoSalario = salario - percentualImposto;

        System.out.println("salario: " + salario);
        System.out.println("imposto aplicado: " + imp * 100);
        System.out.printf("percentual do imposto: R$%.2f%n", percentualImposto);
        System.out.printf("salario ajustado: R$%.2f%n ", novoSalario);

    }

    static void gestaoFuncionario(Scanner ler) {
        System.out.println("Informe o nome do funcionário abaixo:");
        String nome1 = ler.nextLine();
        System.out.println("informe o salário do funcionário");
        double salario1 = ler.nextDouble();
        ler.nextLine();
        System.out.println("informe o tempo de serviço do funcionário:");
        int tempo1 = ler.nextInt();
        ler.nextLine();
        System.out.println("Informe o turno da funcionário: " + nome1);
        String turno1 = ler.nextLine();

        System.out.println("Informe o nome do funcionário abaixo:");
        String nome2 = ler.nextLine();
        System.out.println("informe o salário do funcionário");
            double salario2 = ler.nextDouble();
            ler.nextLine();
        System.out.println("informe o tempo de serviço do funcionário:");
        int tempo2 = ler.nextInt();
        ler.nextLine();
        System.out.println("Informe o turno da funcionário: " + nome2);
        String turno2 = ler.nextLine();

        System.out.println("Informe o nome do funcionário abaixo:");
        String nome3 = ler.nextLine();
        System.out.println("informe o salário do funcionário");
            double salario3 = ler.nextDouble();
            ler.nextLine();
        System.out.println("informe o tempo de serviço do funcionário:");
        int tempo3 = ler.nextInt();
        ler.nextLine();
        System.out.println("Informe o turno da funcionário: " + nome3);
        String turno3 = ler.nextLine();

        int antigo = 0, meio = 0, novo = 0;

        if (tempo1 > tempo2 && tempo1 > tempo3) {
            antigo = tempo1;
            if (tempo3 > tempo2) {
                meio = tempo3;
                novo = tempo2;
            } else {
                meio = tempo2;
                novo = tempo3;
            }
        } else if (tempo2 > tempo1 && tempo2 > tempo3) {
            antigo = tempo2;
            if (tempo3 > tempo1) {
                meio = tempo3;
                novo = tempo1;
            } else {
                meio = tempo1;
                novo = tempo3;
            }
        } else if (tempo3 > tempo1 && tempo3 > tempo2) {
            antigo = tempo3;
            if (tempo2 > tempo1) {
                meio = tempo2;
                novo = tempo1;
            } else {
                meio = tempo1;
                novo = tempo2;
            }
        }

        // Verificação de cada funcionário e saber a qual cada escolheu
        if (turno1.equalsIgnoreCase("m")) {
            System.out.println("Bom dia - " + nome1);
        } else if (turno1.equalsIgnoreCase("v")) {
            System.out.println("Boa tarde - " + nome1);
        } else if (turno1.equalsIgnoreCase("n")) {
            System.out.println("Boa noite - " + nome1);
        } else {
            System.out.println("Valor inválido");
        }
        if (turno2.equalsIgnoreCase("m")) {
            System.out.println("Bom dia - " + nome2);
        } else if (turno2.equalsIgnoreCase("v")) {
            System.out.println("Boa tarde - " + nome2);
        } else if (turno2.equalsIgnoreCase("n")) {
            System.out.println("Boa noite - " + nome2);
        } else {
            System.out.println("Valor inválido");
        }
        if (turno3.equalsIgnoreCase("m")) {
            System.out.println("Bom dia - " + nome3);
        } else if (turno3.equalsIgnoreCase("v")) {
            System.out.println("Boa tarde - " + nome3);
        } else if (turno3.equalsIgnoreCase("n")) {
            System.out.println("Boa noite - " + nome3);
        } else {
            System.out.println("Valor inválido");
        }

        double reaj = 0;
        if (salario1 <=280) {
            reaj = 0.2;
        }else if (salario1 >280 && salario1 <= 700) {
            reaj = 0.15;
        }else if (salario1 > 700 && salario1 <= 1500) {
            reaj = 0.1;
        }else {
            reaj= 0.05;
        }

        if (salario2 <= 280) {
            reaj=0.2;
        }else if (salario2 > 280 && salario2 <= 700) {
            reaj = 0.15;
        }else if (salario2 > 700 && salario2 <= 1500) {
            reaj = 0.1;
        }else{
            reaj = 0.05;
        }

        if (salario3 <= 280) {
            reaj=0.2;
        }else if (salario3> 280 && salario3 <= 700) {
            reaj = 0.15;
        }else if (salario3 > 700 && salario3<= 1500) {
            reaj = 0.1;
        }else{
            reaj = 0.05;
        }

        double aumento1 = salario1 * reaj;
        double aumento2 = salario2 * reaj;
        double aumento3 = salario3 * reaj;

        double novoSalario1 = aumento1 + salario1;
        double novoSalario2 = aumento2 + salario2;
        double novoSalario3 = aumento3 + salario3;


        System.out.printf("Funcionários: %s (%d anos) , %s (%d anos) , %s (%d anos) %n%n", nome1, antigo, nome2, meio,
                nome3, novo);
        System.out.printf("Turno definido: %s (%s) , %s (%s) , %s (%s) %n%n ", nome1, turno1, nome2, turno2,
                nome3, turno3);
        //Funcionário 1
        System.out.printf("Salário antes do reajuste:  %s R$%.2f%n ", nome1 , salario1);
        System.out.println("Reajuste: " + reaj * 100);
        System.out.printf("Aumento do reajuste: R$%.2f%n ", aumento1);
        System.out.printf("Novo salário com reajuste: R$%.2f%n%n ", novoSalario1);
        //Funcionário 2
        System.out.printf("Salário antes do reajuste:  %s R$%.2f%n ", nome2 , salario2);
        System.out.println("Reajuste: " + reaj * 100);
        System.out.printf("Aumento do reajuste: R$%.2f%n ", aumento2);
        System.out.printf("Novo salário com reajuste: R$%.2f%n ", novoSalario2);
        //Funcionário 3
        System.out.printf("Salário antes do reajuste:  %s R$%.2f%n ", nome3, salario3);
        System.out.println("Reajuste: " + reaj * 100);
        System.out.printf("Aumento do reajuste: R$%.2f%n ", aumento3);
        System.out.printf("Novo salário com reajuste: R$%.2f%n ", novoSalario3);
    


    }

    static void impostoDeRenda(Scanner ler){
        System.out.println("Informe o valor da sua hora:");
            int valorHora = ler.nextInt();
        System.out.println("Informe o horas trabalhadas no mês: ");
            int  horasTrabalhadas= ler.nextInt();

        double salarioBruto = valorHora * horasTrabalhadas;

        double isento = 0;

        if (salarioBruto <= 900) {
            isento = 0;
        }else if (salarioBruto > 900 && salarioBruto <= 1500) {
            isento = 0.05;
        }else if (salarioBruto > 1500 && salarioBruto <= 2500) {
            isento = 0.1;
        }else{
            isento = 0.2;
        }

        double sindicato = salarioBruto * 0.03;
        double fgts = salarioBruto * 0.11;
        double inss = salarioBruto * 0.1;
        // salario bruto subtraido, do total dos descontos;
        double salarioLiquido = salarioBruto -(sindicato + isento + inss);

        System.out.println("Salário calculado: R$"+ salarioBruto);
        System.out.println("IR calculado: "+ isento );
        System.out.println("INSS: "+ inss );
        System.out.println("FGTS -  "+ fgts);
        System.out.println("Salário aplicado -  "+ salarioLiquido );

    }

    static  void conceitoNotas(double nota1 , double nota2){
        System.out.println("Informe sua nota:");
        nota1 = ler.nextDouble();
        nota2 = ler.nextDouble();

        double media = (nota1 + nota2) / 2;

        String conceito = "";



        if (media < 4) {
            conceito = "E";
        }else if (media > 4 && media <= 6 ) {
            conceito ="D"; 
        }else if (media > 6 && media <= 7.5) {
            conceito ="C";
        }else if (media > 7.5 && media <= 9) {
            conceito = "B";
        }else if (media > 9 && media <= 10){
            conceito = "A";
        }

        // uso do 'ou (||)' para verificar qual conceito é igual a qualquer um dos valores
        if (conceito.equals("A") || conceito.equals("B") || conceito.equals("C")){
            System.out.println("Está aprovado");
        }else if (conceito.equals("D") || conceito.equals("E")){
            System.out.println("Está reprovado");
        }

        if (media > 10){
            System.out.println("Valores inválidos");
        }else{
            System.out.printf("notas correpondentes: nota 1 -%.2f, nota 2 -%.2f%n média- %.2f%n conceito correspondente- %s"
                    , nota1, nota2, media,conceito);
        }


        //no switch case cada caso deve equivaler, a somente uma variavel de cada vez
//       switch (conceito) {
//        case "A":
//            case "B":
//           case "C":
//            System.out.printf("notas correpondentes: nota 1 -%d, nota 2 -%d%n média- %.2f%n conceito correspondente- %s%n"
//                    , nota1, nota2, media,conceito);
//                 System.out.println(" Está aprovado");
//             break;
//           case "D":
//           case "E":
//             System.out.printf("notas correpondentes: nota 1 -%d, nota 2 -%d%n média- %.2f%n conceito correspondente- %s"
//                     , nota1, nota2, media,conceito);
//             System.out.println(" Está Reprovado");
//         default:
//             break;
//       }
    }
}
