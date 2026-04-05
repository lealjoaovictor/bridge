package com.designpatterns.bridge;

public class ExportacaoCsv implements IExportacao {
    @Override
    public String exportar() {
        return "Csv exportado";
    }
}
