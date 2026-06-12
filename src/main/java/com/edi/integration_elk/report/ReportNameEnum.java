package com.edi.integration_elk.report;

public enum ReportNameEnum {
    REPORT_DAPEN_1("ReportDapen_1.jrxml"),
    BLANK_A4("Blank_A4.jrxml"),
    CLIENT_STATEMENT("ClientStatement.jrxml"),
    CLIENT_STATEMENT_02("ClientStatement02.jrxml"),
    CLIENT_STATEMENT_BALANCE("ClientStatementBalance.jrxml"),
    NEW_CS("NewCS.jrxml"),
    FORM_001("form-001.jrxml");

    private final String reportName;

    ReportNameEnum(String reportName) {
        this.reportName = reportName;
    }

    public String getReportName() {
        return reportName;
    }
}

