package duasClasses;

public class doisFuncio {
    public static void main(String[] args) {
       Funcionario funcio = new Funcionario("Joao", 1000);
       Gerente ge = new Gerente("val");

        System.out.println(funcio);
       //Tipo já definido no método.
       funcio.alterarSalario(ge , 2000);

        System.out.println(funcio);

        funcio.alterarSalario(null,2009);
        System.out.println(funcio);

    }
}
