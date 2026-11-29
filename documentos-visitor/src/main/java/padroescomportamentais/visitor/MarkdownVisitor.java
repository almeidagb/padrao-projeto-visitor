package padroescomportamentais.visitor;

public class MarkdownVisitor implements Visitor {

    public String exportar(ElementoDocumento elemento) {
        return elemento.aceitar(this);
    }

    @Override
    public String exibirParagrafo(Paragrafo paragrafo) {
        return paragrafo.getTexto();
    }

    @Override
    public String exibirTabela(Tabela tabela) {
        return "| Tabela (" + tabela.getLinhas() + "x" + tabela.getColunas() + ") |";
    }

    @Override
    public String exibirImagem(Imagem imagem) {
        return "![" + imagem.getDescricao() + "](" + imagem.getCaminho() + ")";
    }

}
