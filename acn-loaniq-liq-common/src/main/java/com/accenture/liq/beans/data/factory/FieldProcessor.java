package com.accenture.liq.beans.data.factory;

public abstract class FieldProcessor {

    abstract String process(String fieldValue, String sizeStr);

    abstract String process(String fieldValue, String sizeStr, boolean defaultValue);

    protected String rightPad(String stringValue, int stringSize) {
        return rightPad(stringValue, stringSize, null);
    }

    protected String leftPad(String stringValue, int stringSize) {
        return leftPad(stringValue, stringSize, null);
    }

    /**
     * 
     * @param stringValue
     * @param stringSize
     * @param newChar
     * @return right padded with newChar
     */
    protected String rightPad(String stringValue, int stringSize, String newChar) {
        StringBuilder padded = new StringBuilder(stringValue);
        int emptySpace = stringSize - stringValue.length();
        if (newChar == null) {
            newChar = " ";
        }
        if (emptySpace > 0) {
            for (int i = 0; i < emptySpace; i++) {
                padded.append(newChar);
            }
        }
        return padded.toString();
    }

    /**
     * @param stringValue
     * @param stringSize
     * @param newChar
     * @return left padded with newChar
     */
    protected String leftPad(String stringValue, int stringSize, String newChar) {
        StringBuilder padding = new StringBuilder("");
        if (newChar == null) {
            newChar = " ";
        }
        int emptySpace = stringSize - stringValue.length();
        if (emptySpace >= 0) {
            for (int i = 0; i < emptySpace; i++) {
                padding.append(newChar);
            }

        }
        padding.append(stringValue);
        return padding.toString();
    }

}
