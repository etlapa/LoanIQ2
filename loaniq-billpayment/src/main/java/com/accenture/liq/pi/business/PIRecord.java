package com.accenture.liq.pi.business;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import com.accenture.liq.pi.enums.InvoiceTypeEnum;
import com.accenture.liq.pi.utils.PIConstants;

import lombok.Getter;
import lombok.Setter;

@Getter
public class PIRecord {

    private static final int IDENTIFIER_BEGIN_REGION_POS = 6;
    private static final int IDENTIFIER_END_REGION_POS = 16;
    private static final int SIGN_BEGIN_REGION_POS = 21;
    private static final int SIGN_END_REGION_POS = 22;
    private static final int DOLLARS_AMT_BEGIN_REGION_POS = 22;
    private static final int DOLLARS_AMT_END_REGION_POS = 31;
    private static final int CENTS_AMT_BEGIN_REGION_POS = 31;
    private static final int CENTS_AMT_END_REGION_POS = 33;
    private static final int EFF_DATE_BEGIN_REGION_POS = 69;
    private static final int EFF_DATE_END_REGION_POS = 75;
    private final String identifier;
    private final String sign;
    private final String effectiveDate;
    private final BigDecimal paymentAmount;
    @Setter
    private InvoiceTypeEnum invoiceType;

    public PIRecord(String theInputMessage) {
        this.identifier = theInputMessage.substring(IDENTIFIER_BEGIN_REGION_POS, IDENTIFIER_END_REGION_POS);
        this.sign = theInputMessage.substring(SIGN_BEGIN_REGION_POS, SIGN_END_REGION_POS);
        // format incoming date from mmddyy to mmddyyyy
        DateTimeFormatter inFormat = DateTimeFormatter.ofPattern(PIConstants.DATE_PATTERN_MMDDYY);
        DateTimeFormatter outFormat = DateTimeFormatter.ofPattern(PIConstants.DATE_PATTERN_MMDDYYYY_WITH_SLASHES);
        this.effectiveDate = LocalDate
                .parse(theInputMessage.substring(EFF_DATE_BEGIN_REGION_POS, EFF_DATE_END_REGION_POS), inFormat)
                .format(outFormat);
        String dollars = theInputMessage.substring(DOLLARS_AMT_BEGIN_REGION_POS, DOLLARS_AMT_END_REGION_POS);
        String cents = theInputMessage.substring(CENTS_AMT_BEGIN_REGION_POS, CENTS_AMT_END_REGION_POS);
        String amountStr = new StringBuilder(dollars).append(".").append(cents).toString();
        if (sign.equals("+")) {
            this.paymentAmount = new BigDecimal(amountStr);
        } else {
            amountStr = "-" + amountStr;
            this.paymentAmount = new BigDecimal(amountStr);
        }
    }

    @Override
    public String toString() {
        return ToStringBuilder.reflectionToString(this, ToStringStyle.SHORT_PREFIX_STYLE);
    }
}
