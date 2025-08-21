package com.accenture.liq.pi.beans;

import java.math.BigDecimal;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import com.accenture.liq.pi.enums.InvoiceTypeEnum;

import lombok.Data;

@Data
public class InvoicePaymentRow {

    private InvoiceTypeEnum invoiceType;
    private String invoiceId;
    private BigDecimal invoiceAmount;
    private BigDecimal invoiceTotalDetails;
    private String remIntr;
    private String currency;
    private String deal;
    private String effectiveDate;

    @Override
    public String toString() {
        return ToStringBuilder.reflectionToString(this, ToStringStyle.SHORT_PREFIX_STYLE);
    }
}
