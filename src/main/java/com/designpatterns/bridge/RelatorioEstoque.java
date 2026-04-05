package com.designpatterns.bridge;

public class RelatorioEstoque extends Relatorio {
    public RelatorioEstoque(IExportacao iExportacao) {
        super(iExportacao);
    }

    @Override
    public String gerar() {
        return "Relatório de Estoque - " + iExportacao.exportar();
    }
}
