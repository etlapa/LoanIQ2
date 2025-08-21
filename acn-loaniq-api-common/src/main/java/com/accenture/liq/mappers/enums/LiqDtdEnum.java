package com.accenture.liq.mappers.enums;

public enum LiqDtdEnum {
    RUN_X_QUERY("RunXQuery"), 
    UPDATE_ADDITIONAL_FIELDS("UpdateAdditionalFields"),
    INVOICE_PAYMENT("InvoicePayment");
    
    private String dtdName;

    private LiqDtdEnum(String dtdName) {
        this.dtdName = dtdName;
    }

    public String getDtdName() {
        return this.dtdName;
    }
}
