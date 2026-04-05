package com.designpatterns.bridge;

public class ExportacaoPdf implements IExportacao {
    @Override
    public String exportar() {
        return "Pdf exportado";
    }
}
