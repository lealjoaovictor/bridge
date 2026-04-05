package com.designpatterns.bridge;

public class RelatorioVendas extends Relatorio {
    public RelatorioVendas(IExportacao iExportacao) {
        super(iExportacao);
    }

    @Override
    public String gerar() {
        return "Relatório de Vendas - " + iExportacao.exportar();
    }
}
