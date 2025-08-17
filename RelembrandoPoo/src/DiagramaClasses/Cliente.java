package DiagramaClasses;

public class Cliente {
    private String nome;
    private Endereco endereco;

    public Cliente(){ //este construtor tem a utilidade de quando eu estiver criando um objeto
        //não ser necessário informar dados na hora da criação.
    }

    public Cliente(String nome, Endereco endereco){
        this.nome = nome;
        this.endereco = endereco;
    }

    public String getNome(){
        return nome;
    }
    //é necessário incluir parâmetros, pois ao incluímos numa instâcia é preciso substituir o this.nome.
    public void setNome(String nome){
        this.nome= nome;
    }
    public Endereco getEndereco() {
        return endereco;
    }

    public void setEndereco(Endereco endereco) {
        this.endereco = endereco;
    }

    public String toString(){
        //Se usar o super.toString() neste caso é possível que estarei referenciando a classe object
        //isso não é útil, preciso buscar os atributos do método toString pertencente a classe endereço.
        return "Nome do cliente: " + nome + endereco.toString();
    }
}
