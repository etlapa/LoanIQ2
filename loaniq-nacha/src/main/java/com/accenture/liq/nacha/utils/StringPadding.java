package com.accenture.liq.nacha.utils;

public abstract class StringPadding {

    protected static final String FORMAT_START = "%1$";
    protected static final String FORMAT_END = "s";

    public abstract String padSpaces(String inputString, int totalLength);

    public abstract String padZeros(String inputString, int totalLength);

}
