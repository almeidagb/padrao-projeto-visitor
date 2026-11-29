package padroescomportamentais.visitor;

public class Paragrafo implements ElementoDocumento {

    private String texto;

    public Paragrafo(String texto) {
        this.texto = texto;
    }

    public String getTexto() {
        return texto;
    }

    public String aceitar(Visitor visitor) {
        return visitor.exibirParagrafo(this);
    }

}
