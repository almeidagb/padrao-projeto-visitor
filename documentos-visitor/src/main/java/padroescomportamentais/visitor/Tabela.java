package padroescomportamentais.visitor;

public class Tabela implements ElementoDocumento {

    private int linhas;
    private int colunas;

    public Tabela(int linhas, int colunas) {
        this.linhas = linhas;
        this.colunas = colunas;
    }

    public int getLinhas() {
        return linhas;
    }

    public int getColunas() {
        return colunas;
    }

    public String aceitar(Visitor visitor) {
        return visitor.exibirTabela(this);
    }

}
