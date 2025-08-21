package com.accenture.liq.nacha.utils;

public class LeftStringPadding extends StringPadding {

    private static final String FORMAT_START = "%1$";
    private static final String FORMAT_END = "s";

    public String padSpaces(String inputString, int totalLength) {
        return String.format(FORMAT_START + totalLength + FORMAT_END, inputString);
    }

    public String padZeros(String inputString, int totalLength) {
        char space = ' ';
        char zero = '0';
        return String.format(FORMAT_START + totalLength + FORMAT_END, inputString).replace(space, zero);
    }

}
