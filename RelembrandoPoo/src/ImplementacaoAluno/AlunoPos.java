package ImplementacaoAluno;

public class AlunoPos extends Aluno{
    private String tema;

    public AlunoPos(){
    }

    public AlunoPos(String nome, int ra, String tema){
        super(nome, ra);
        this.tema = tema;
    }
}
