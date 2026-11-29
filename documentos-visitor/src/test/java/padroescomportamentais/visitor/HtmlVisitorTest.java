package padroescomportamentais.visitor;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class HtmlVisitorTest {

    @Test
    void deveExportarParagrafoHtml() {
        Paragrafo paragrafo = new Paragrafo("Relatório Mensal");

        HtmlVisitor visitor = new HtmlVisitor();
        assertEquals("<p>Relatório Mensal</p>", visitor.exportar(paragrafo));
    }

    @Test
    void deveExportarTabelaHtml() {
        Tabela tabela = new Tabela(3, 4);

        HtmlVisitor visitor = new HtmlVisitor();
        assertEquals("<table rows='3' cols='4'></table>", visitor.exportar(tabela));
    }

    @Test
    void deveExportarImagemHtml() {
        Imagem imagem = new Imagem("grafico.png", "Gráfico de Vendas");

        HtmlVisitor visitor = new HtmlVisitor();
        assertEquals("<img src='grafico.png' alt='Gráfico de Vendas'/>", visitor.exportar(imagem));
    }

}
