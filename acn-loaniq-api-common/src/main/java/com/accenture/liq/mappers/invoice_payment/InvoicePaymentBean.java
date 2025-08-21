package com.accenture.liq.mappers.invoice_payment;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement;

import lombok.Data;

@Data
@JacksonXmlRootElement(localName = "InvoicePayment")
public class InvoicePaymentBean {
    @JacksonXmlProperty(isAttribute = true)
    private String version;
    @JacksonXmlProperty(isAttribute = true, localName = "invoiceID")
    private String invoiceId;
    @JacksonXmlProperty(isAttribute = true)
    private String effectiveDate;
    @JacksonXmlProperty(isAttribute = true)
    private String paymentAmount;
    @JacksonXmlProperty(isAttribute = true)
    private String statusCode;
    @JacksonXmlProperty(isAttribute = true)
    private String invoicePaymentApplicationLogicRule;
    @JacksonXmlProperty(isAttribute = true)
    private String pastDueBillApplicationLogicRule;
    @JacksonXmlProperty(isAttribute = true)
    private String borrowerRemittanceInstruction;
    @JacksonXmlProperty(isAttribute = true)
    private String currency;

    public InvoicePaymentBean() {
        this.version = "1.0";
    }

    @Override
    public String toString() {
        return ToStringBuilder.reflectionToString(this, ToStringStyle.SHORT_PREFIX_STYLE);
    }
}
