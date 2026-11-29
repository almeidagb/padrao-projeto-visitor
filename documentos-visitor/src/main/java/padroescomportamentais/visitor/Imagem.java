package padroescomportamentais.visitor;

public class Imagem implements ElementoDocumento {

    private String caminho;
    private String descricao;

    public Imagem(String caminho, String descricao) {
        this.caminho = caminho;
        this.descricao = descricao;
    }

    public String getCaminho() {
        return caminho;
    }

    public String getDescricao() {
        return descricao;
    }

    public String aceitar(Visitor visitor) {
        return visitor.exibirImagem(this);
    }

}
