package com.accenture.liq.nacha.old_classes;

import java.math.BigDecimal;
import java.math.MathContext;

public interface LoanIqConstants {

    public static final char SPACE = ' ';
    final BigDecimal ZERO_BD = new BigDecimal("0");
    public static final String ZERO = "0";
    public static final String FILE_SEPARATOR = System.getProperty("file.separator");
    public static final String DATE_PATTERN_MMDDYY = "MMddyy";
    public static final String DATE_PATTERN_MMDDYYYY_WITH_SLASHES = "MM/dd/yyyy";
    public static final MathContext MATH_CONTEXT = new MathContext(14);

}
