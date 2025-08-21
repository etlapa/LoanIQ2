package com.accenture.liq.pi.enums;

public enum InvoicePaymentEnum {
    INVOICE_TYPE("BOA_CDE_OBJ_TYPE"), 
    INVOICE_ID("BTH_TXT_INVOICE_ID"), 
    INVOICE_AMOUNT("BOA_AMT_DUE"),
    REM_INSTR("REM_INSTR"),
    CURRENCY("BTH_CDE_CURRENCY"),
    DEAL("OST_PID_DEAL");

    private final String columnName;

    private InvoicePaymentEnum(String columnName) {
        this.columnName = columnName;
    }

    public String getColumnName() {
        return this.columnName;
    }
}
