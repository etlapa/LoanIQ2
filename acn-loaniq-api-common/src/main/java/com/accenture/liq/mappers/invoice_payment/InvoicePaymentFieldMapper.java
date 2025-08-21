package com.accenture.liq.mappers.invoice_payment;

import com.accenture.liq.mappers.LiqXmlMapper;
import com.accenture.liq.mappers.enums.LiqDtdEnum;

public class InvoicePaymentFieldMapper extends LiqXmlMapper<InvoicePaymentBean> {

    public InvoicePaymentFieldMapper(InvoicePaymentBean invoicePaymentBean) {
        super(invoicePaymentBean, LiqDtdEnum.INVOICE_PAYMENT);
    }

    public String buildQuery() {
        return this.writeValueAsString();
    }

    /**
     * 
     */
    private static final long serialVersionUID = -4892935954959945490L;

    @Override
    public boolean isValid() {
        return this.getLiqXmlRequest() != null;
    }
}
