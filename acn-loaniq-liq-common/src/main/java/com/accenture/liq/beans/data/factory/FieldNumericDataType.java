package com.accenture.liq.beans.data.factory;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.NumberFormat;

public class FieldNumericDataType extends FieldProcessor {

    final BigDecimal ZERO = BigDecimal.valueOf(Double.parseDouble("0"));

    @Override
    public String process(String fieldValue, String sizes) {
        return process(fieldValue, sizes, false);
    }

    @Override
    public String process(String fieldValue, String sizes, boolean defaultValue) throws NumberFormatException {
        if (fieldValue == null || fieldValue.trim().length() == 0) {
            fieldValue = "0";
        }
        String[] expectedLengths = sizes.split("\\.");
        int integerLength = Integer.parseInt(expectedLengths[0]);
        int significandLength = 0;
        if (expectedLengths.length > 1) {
            significandLength = Integer.parseInt(expectedLengths[1]);
        }
        BigDecimal theValue = BigDecimal.valueOf(Double.parseDouble(fieldValue));
        if (theValue.compareTo(ZERO) < 0) {
            integerLength--;
        }
        int totalLength = integerLength;
        if (significandLength > 0) {
            totalLength += (1 + significandLength);
        }
        StringBuilder theFormat = new StringBuilder();
        for (int i = 0; i < totalLength; i++) {
            theFormat.append("#");
        }
        for (int i = 0; i < integerLength; i++) {
            theFormat.append("0");
        }
        if (significandLength > 0) {
            theFormat.append(".");
            for (int i = 0; i < significandLength; i++) {
                theFormat.append("0");
            }
        }
        NumberFormat formatter = new DecimalFormat(theFormat.toString());
        formatter.setMinimumFractionDigits(significandLength);
        formatter.setMaximumFractionDigits(significandLength);
        formatter.setMinimumIntegerDigits(integerLength);
        formatter.setMaximumIntegerDigits(integerLength);
        formatter.setRoundingMode(RoundingMode.HALF_EVEN);
        return formatter.format(theValue);
    }

}
