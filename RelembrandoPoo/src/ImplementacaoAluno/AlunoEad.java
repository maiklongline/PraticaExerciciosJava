package ImplementacaoAluno;

public class AlunoEad extends Aluno{
    private String polo;

    public AlunoEad(){
    }

    public AlunoEad(String nome, int ra, String polo){
        super(nome, ra);
        this.polo = polo;
    }
}
