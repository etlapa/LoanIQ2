package com.accenture.liq.nacha.format;

import java.util.HashMap;
import java.util.Map;

public class PEPConstants {

    public static final Integer BLOCK_SIZE = 10;
    public static final String TOTAL_CREDIT_ENTRY_DOLLAR_AMOUNT = "000000000000";
    public static final Map<String, String> COMPANY_ID_LIST = new HashMap<>();
    static{
        COMPANY_ID_LIST.put("00077", "L062001186");
        COMPANY_ID_LIST.put("00092", "M062001186");
    }
    public static final String DEFAULT_DFI_ID = "06200118";

}
