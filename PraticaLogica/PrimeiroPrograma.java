package PraticaLogica;

public class PrimeiroPrograma {
    public static void main(String[] args) {
        //declaração de variáveis
        String nome = "Maikon";
        int idade = 20;
        double altura = 1.67;
        char sexo = 'M';
        int Nota1 = 10;
        int Nota2 = 8;
        int Nota3 = 6;
        //soma das notas e a divisão pela quantidade das notas
        int mediaDasNotas = (Nota1 + Nota2 + Nota3) /3;
        //A saída das variáveis
        System.out.println("Seu nome: "+nome+" \nsua idade:"+idade+" \naltura:"+altura+" \nsexo:"+sexo+
                "\nSua media final: "+mediaDasNotas);

    }
}
