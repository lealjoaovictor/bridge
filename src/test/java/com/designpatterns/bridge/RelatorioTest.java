package com.designpatterns.bridge;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class RelatorioTest {
    @Test
    void deveGerarRelatorioVendasEmPdf() {
        Relatorio relatorio = new RelatorioVendas(new ExportacaoPdf());
        assertEquals("Relatório de Vendas - Pdf exportado", relatorio.gerar());
    }

    @Test
    void deveGerarRelatorioVendasEmCsv() {
        Relatorio relatorio = new RelatorioVendas(new ExportacaoCsv());
        assertEquals("Relatório de Vendas - Csv exportado", relatorio.gerar());
    }


    @Test
    void deveGerarRelatorioEstoqueEmPdf() {
        Relatorio relatorio = new RelatorioEstoque(new ExportacaoPdf());
        assertEquals("Relatório de Estoque - Pdf exportado", relatorio.gerar());
    }

    @Test
    void deveGerarRelatorioEstoqueEmCsv() {
        Relatorio relatorio = new RelatorioEstoque(new ExportacaoCsv());
        assertEquals("Relatório de Estoque - Csv exportado", relatorio.gerar());
    }

}
