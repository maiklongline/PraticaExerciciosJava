package DiagramaClasses;

public class principal {
    public static void main(String[] args) {
        //Uso da hierarquia, preciso primeiro instanciar Endereço, pois não há como
        // eu incluir o cliente sem ter um endereço definido antes;
        Endereco end = new Endereco("guarau" , 21);
        Cliente cli = new Cliente("Maikon" , end);

        System.out.println(cli.toString());
    }
}
