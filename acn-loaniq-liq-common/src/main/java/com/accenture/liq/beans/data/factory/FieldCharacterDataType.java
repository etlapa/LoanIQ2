package com.accenture.liq.beans.data.factory;

public class FieldCharacterDataType extends FieldProcessor {

    @Override
    public String process(String fieldValue, String sizeStr) {
        return process(fieldValue, sizeStr, false);
    }

    @Override
    public String process(String fieldValue, String sizeStr, boolean defaultValue) {
        String finalValue = null;
        Double sizeDouble = Double.parseDouble(sizeStr);
        int size = sizeDouble.intValue();
        if (size == 0) {
            finalValue = "";// Suppress the field in output
        } else {
            if (fieldValue == null) {
                finalValue = rightPad("", size, " ");
            } else {
                fieldValue = quickFix(fieldValue, size);
                finalValue = rightPad(fieldValue, size).substring(0, size);
            }
        }
        return finalValue;
    }

    /**
     * Temporary solution for boolean issue
     * 
     * @param fieldValue
     * @param size
     * @return "Y" or "N"
     */
    private String quickFix(String fieldValue, int size) {
        if (size == 1 && (fieldValue.toLowerCase().equals("false") || fieldValue.toLowerCase().equals("true"))) {
            if (fieldValue.toLowerCase().equals("false")) {
                fieldValue = "N";
            } else {
                fieldValue = "Y";
            }
        }
        return fieldValue;
    }
}
