package padroescomportamentais.visitor;

public interface Visitor {

    String exibirParagrafo(Paragrafo paragrafo);
    String exibirTabela(Tabela tabela);
    String exibirImagem(Imagem imagem);

}
