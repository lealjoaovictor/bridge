package com.designpatterns.bridge;

abstract class Relatorio {
    IExportacao iExportacao;

    public Relatorio(IExportacao iExportacao) {
        this.iExportacao = iExportacao;
    }

    abstract String gerar();
}
