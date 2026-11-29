package padroescomportamentais.visitor;

public class HtmlVisitor implements Visitor {

    public String exportar(ElementoDocumento elemento) {
        return elemento.aceitar(this);
    }

    @Override
    public String exibirParagrafo(Paragrafo paragrafo) {
        return "<p>" + paragrafo.getTexto() + "</p>";
    }

    @Override
    public String exibirTabela(Tabela tabela) {
        return "<table rows='" + tabela.getLinhas() + "' cols='" + tabela.getColunas() + "'></table>";
    }

    @Override
    public String exibirImagem(Imagem imagem) {
        return "<img src='" + imagem.getCaminho() + "' alt='" + imagem.getDescricao() + "'/>";
    }

}
