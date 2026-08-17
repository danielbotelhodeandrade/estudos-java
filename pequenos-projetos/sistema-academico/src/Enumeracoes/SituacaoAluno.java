package Enumeracoes;

public enum SituacaoAluno {
    APROVADO("Aprovado"),
    REPROVADO("Reprovado"),
    EM_ANDAMENTO("Em andamento");

    private final String descricao;

    SituacaoAluno(String descricao) {
        this.descricao = descricao;
    }

    @Override
    public String toString() {
        return descricao;
    }
}