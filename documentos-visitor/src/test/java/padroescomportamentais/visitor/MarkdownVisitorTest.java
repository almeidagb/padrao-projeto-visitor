package padroescomportamentais.visitor;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MarkdownVisitorTest {

    @Test
    void deveExportarParagrafoMarkdown() {
        Paragrafo paragrafo = new Paragrafo("Relatório Mensal");

        MarkdownVisitor visitor = new MarkdownVisitor();
        assertEquals("Relatório Mensal", visitor.exportar(paragrafo));
    }

    @Test
    void deveExportarTabelaMarkdown() {
        Tabela tabela = new Tabela(3, 4);

        MarkdownVisitor visitor = new MarkdownVisitor();
        assertEquals("| Tabela (3x4) |", visitor.exportar(tabela));
    }

    @Test
    void deveExportarImagemMarkdown() {
        Imagem imagem = new Imagem("grafico.png", "Gráfico de Vendas");

        MarkdownVisitor visitor = new MarkdownVisitor();
        assertEquals("![Gráfico de Vendas](grafico.png)", visitor.exportar(imagem));
    }

}
