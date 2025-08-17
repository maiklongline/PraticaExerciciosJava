package ImplementacaoAluno;

public class AlunoGraduacao extends Aluno {
    private String unidade;

    public AlunoGraduacao(){
    }

    public AlunoGraduacao(String nome, int ra, String unidade){
        super(nome, ra);
        this.unidade = unidade;
    }
}
