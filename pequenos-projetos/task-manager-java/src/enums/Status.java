package enums;

public enum Status {
    NAO_ABERTA("Não aberta"),
    ABERTA("Aberta"),
    CONCLUIDA("Concluída");

    private String descricao;

    Status(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }
}
