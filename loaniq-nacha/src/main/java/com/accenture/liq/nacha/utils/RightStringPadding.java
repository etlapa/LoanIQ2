package com.accenture.liq.nacha.utils;

public class RightStringPadding extends StringPadding {

    public String padSpaces(String inputString, int totalLength) {
        return String.format(FORMAT_START + "-" + totalLength + FORMAT_END, inputString);
    }

    public String padZeros(String inputString, int totalLength) {
        char space = ' ';
        char zero = '0';
        return String.format(FORMAT_START + "-" + totalLength + FORMAT_END, inputString).replace(space, zero);
    }

}
