package com.accenture.liq.indices.constants;

import java.util.HashMap;
import java.util.Map;

public class IndicesConstants {
	private Map<String,String> baseRateCodes;
	private Map<String,String[]> baseRateRepricing;
	
	private static final String[] FREQUENCY_NONE = new String[]{""};
	private static final String[] FREQUENCY_NIGHT = new String[]{"1D"};
	private static final String[]FREQUENCY_DAY = new String[]{"1D","2D","3D","4D","5D","6D"};
	private static final String[] FREQUENCY_7_DAY = new String[]{"12M"};
	private static final String[] FREQUENCY_14_DAY = new String[]{"12M"};
	private static final String[] FREQUENCY_WEEK = new String[]{"7D","8D","9D","10D","11D","12D","13D","14D","15D","16D",
			"17D","18D","19D","20D","21D","22D","23D","24D","25D","26D","27D","28D","29D"};
	private static final String[] FREQUENCY_1_MONTH = new String[]{"30D,1M"};
	private static final String[] FREQUENCY_2_MONTH = new String[]{"2M"};
	private static final String[] FREQUENCY_3_MONTH = new String[]{"3M"};
	private static final String[] FREQUENCY_6_MONTH = new String[]{"6M"};
	private static final String[] FREQUENCY_9_MONTH = new String[]{"9M"};
	private static final String[] FREQUENCY_12_MONTH = new String[]{"12M"};
	private static final String[] FREQUENCY_1_MONTH_NO_DAYS = new String[]{"12M"};
	private static final String CODE_TWO = "00002";
	private static final String CODE_THREE = "00003";
	private static final String CODE_FOUR = "00004";
	private static final String CODE_THIRTEEN = "00013";
	private static final String CODE_FOURTEEN = "00014";
	private static final String CODE_FIFTEEN = "00015";
	private static final String CODE_SIXTEEN = "00016";
	private static final String CODE_SEVENTEEN = "00017";
	private static final String CODE_EIGHTTEEN = "00018";
	private static final String CODE_NINETEEN = "00019";
	private static final String CODE_TWENTY = "00020";
	private static final String CODE_TWENTY_ONE = "00021";
	private static final String CODE_TWENTY_TWO = "00022";
	private static final String CODE_TWENTY_THREE = "00023";
	private static final String CODE_SEVENTY_EIGHT = "00078";
	private static final String CODE_NINETY_FIVE = "00095";
	private static final String CODE_NINETY_NINE = "00099";
	private static final String CODE_ONE_HUNDRED = "00100";
	private static final String CODE_ONE_HUNDRED_ONE = "00101";
	private static final String CODE_ONE_HUNDRED_TWO = "00102";
	private static final String CODE_ONE_HUNDRED_THREE = "00103";
	private static final String CODE_ONE_HUNDRED_FOUR = "00104";
	private static final String CODE_ONE_HUNDRED_FIVE = "00105";
	
	private static final String FTDR_INDEX = "FTDR Index";
	private static final String FDTR_INDEX = "FDTR Index";
	private static final String US00ON_INDEX = "US00O/N Index";
	private static final String US0001W_INDEX = "US0001W  Index";
	private static final String US0001M_INDEX = "US0001M Index";
	private static final String JY00SN_INDEX = "JY00S/N Index";
	private static final String JY0001W_INDEX = "JY0001W Index";
	private static final String JY0001M_INDEX = "JY0001M Index";
	private static final String BP00ON_INDEX = "BP00O/N Index";
	private static final String BP0001W_INDEX = "BP0001W Index";
	private static final String BP0001M_INDEX = "BP0001M Index";
	private static final String EE00ON_INDEX = "EE00O/N Index";
	private static final String EE0001M_INDEX = "EE0001M Index";
	private static final String SF00SN_INDEX = "SF00S/N Index";
	private static final String SF0001W_INDEX = "SF0001W Index";
	private static final String SF0001M_INDEX = "SF0001M Index";
	private static final String US0002M_EQUITY = "US0002M Equity";
	private static final String US0003M_INDEX = "US0003M Index";
	private static final String US0006M_INDEX = "US0006M Index";
	private static final String US0012M_INDEX = "US0012M Index";
	private static final String JY0002M_INDEX = "JY0002M Index";
	private static final String JY0003M_INDEX = "JY0003M Index";
	private static final String JY0006M_INDEX = "JY0006M Index";
	private static final String JY0012M_INDEX = "JY0012M Index";
	private static final String BP0002M_INDEX = "BP0002M Index";
	private static final String BP0003M_INDEX = "BP0003M Index";
	private static final String BP0006M_INDEX = "BP0006M Index";
	private static final String BP0012M_INDEX = "BP0012M Index";
	private static final String EE0002M_INDEX = "EE0002M Index";
	private static final String EE0003M_INDEX = "EE0003M Index";
	private static final String EE0006M_INDEX = "EE0006M Index";
	private static final String EE0012M_INDEX = "EE0012M Index";
	private static final String SF0002M_INDEX = "SF0002M Index";
	private static final String SF0003M_INDEX = "SF0003M Index";
	private static final String SF0006M_INDEX = "SF0006M Index";
	private static final String SF0012M_INDEX = "SF0012M Index";
	private static final String EUR001W_INDEX = "EUR001W Index";
	private static final String EUR002W_INDEX = "EUR002W Index";
	private static final String EUR001M_INDEX = "EUR001M Index";
	private static final String EUR002M_INDEX = "EUR002M Index";
	private static final String EUR003M_INDEX = "EUR003M Index";
	private static final String EUR006M_INDEX = "EUR006M Index";
	private static final String EUR009M_INDEX = "EUR009M Index";
	private static final String EUR012M_INDEX = "EUR012M Index";
	private static final String US00ON_CURNCY = "US00O/N Curncy";
	private static final String BP00ON_CURNCY = "BP00O/N Curncy";
	private static final String JY00SN_CURNCY = "JY00S/N Curncy";
	private static final String EE00ON_CURNCY = "EE00O/N Curncy";
	private static final String SF00SN_CURNCY = "SF00S/N Curncy";
	private static final String CB3_GOVT = "CB3 Govt";
	private static final String CB6_GOVT = "CB6 Govt";
	private static final String CB1_GOVT = "CB1 Govt";
	private static final String MTA12_INDEX = "12MTA Index";
	private static final String CMAT01Y_INDEX = "CMAT01Y Index";
	private static final String CMAT03Y_INDEX = "CMAT03Y Index";
	private static final String CMAT05Y_INDEX = "CMAT05Y Index";
	private static final String CMAT10Y_INDEX = "CMAT10Y Index";
	private static final String PRIMBB_INDEX = "PRIMBB Index";
	private static final String EONIA_INDEX = "EONIA Index";
	private static final String USB3MTA_INDEX = "USB3MTA Index";
	
	public IndicesConstants() {
		baseRateRepricing = createBaseRateRepricingMap();
		baseRateCodes = createBaseRateMap();
	}

	/**
    * @return Map<String,String[]>
    * 		Create the map between ticker and repricing frequency.
    */
	private static final Map<String,String[]> createBaseRateRepricingMap() {
		Map<String,String[]> output = new HashMap<String,String[]>();
		
		output.put(FTDR_INDEX, FREQUENCY_NONE);
		output.put(FDTR_INDEX, FREQUENCY_NONE);
		output.put(US00ON_INDEX , FREQUENCY_DAY);
		output.put(US0001W_INDEX, FREQUENCY_WEEK);
		output.put(US0001M_INDEX, FREQUENCY_1_MONTH);
		output.put(JY00SN_INDEX, FREQUENCY_NIGHT);
		output.put(JY0001W_INDEX, FREQUENCY_WEEK);
		output.put(JY0001M_INDEX, FREQUENCY_1_MONTH);
		output.put(BP00ON_INDEX, FREQUENCY_NIGHT);
		output.put(BP0001W_INDEX, FREQUENCY_WEEK);
		output.put(BP0001M_INDEX, FREQUENCY_1_MONTH);
		output.put(EE00ON_INDEX, FREQUENCY_NIGHT);
		output.put(EE0001M_INDEX, FREQUENCY_WEEK);
		output.put(SF00SN_INDEX, FREQUENCY_NIGHT);
		output.put(SF0001W_INDEX, FREQUENCY_WEEK);
		output.put(SF0001M_INDEX, FREQUENCY_1_MONTH);
		output.put(US0002M_EQUITY, FREQUENCY_2_MONTH);
		output.put(US0003M_INDEX, FREQUENCY_3_MONTH);
		output.put(US0006M_INDEX, FREQUENCY_6_MONTH);
		output.put(US0012M_INDEX, FREQUENCY_12_MONTH);
		output.put(JY0002M_INDEX, FREQUENCY_2_MONTH);
		output.put(JY0003M_INDEX, FREQUENCY_3_MONTH);
		output.put(JY0006M_INDEX, FREQUENCY_6_MONTH);
		output.put(JY0012M_INDEX, FREQUENCY_12_MONTH);
		output.put(BP0002M_INDEX, FREQUENCY_2_MONTH);
		output.put(BP0003M_INDEX, FREQUENCY_3_MONTH);
		output.put(BP0006M_INDEX, FREQUENCY_6_MONTH);
		output.put(BP0012M_INDEX, FREQUENCY_12_MONTH);
		output.put(EE0002M_INDEX, FREQUENCY_2_MONTH);
		output.put(EE0003M_INDEX, FREQUENCY_3_MONTH);
		output.put(EE0006M_INDEX, FREQUENCY_6_MONTH);
		output.put(EE0012M_INDEX, FREQUENCY_12_MONTH);
		output.put(SF0002M_INDEX, FREQUENCY_2_MONTH);
		output.put(SF0003M_INDEX, FREQUENCY_3_MONTH);
		output.put(SF0006M_INDEX, FREQUENCY_6_MONTH);
		output.put(SF0012M_INDEX, FREQUENCY_12_MONTH);
		output.put(EUR001W_INDEX, FREQUENCY_7_DAY);
		output.put(EUR002W_INDEX, FREQUENCY_14_DAY);
		output.put(EUR001M_INDEX, FREQUENCY_1_MONTH_NO_DAYS);
		output.put(EUR002M_INDEX, FREQUENCY_2_MONTH);
		output.put(EUR003M_INDEX, FREQUENCY_3_MONTH);
		output.put(EUR006M_INDEX, FREQUENCY_6_MONTH);
		output.put(EUR009M_INDEX, FREQUENCY_9_MONTH);
		output.put(EUR012M_INDEX, FREQUENCY_12_MONTH);
		output.put(US00ON_CURNCY, FREQUENCY_NIGHT);
		output.put(BP00ON_CURNCY, FREQUENCY_NIGHT);
		output.put(JY00SN_CURNCY, FREQUENCY_NIGHT);
		output.put(EE00ON_CURNCY, FREQUENCY_NIGHT);
		output.put(SF00SN_CURNCY, FREQUENCY_NIGHT);
		output.put(CB3_GOVT, FREQUENCY_NONE);
		output.put(CB6_GOVT, FREQUENCY_NONE);
		output.put(CB1_GOVT, FREQUENCY_NONE);
		output.put(MTA12_INDEX, FREQUENCY_NONE);
		output.put(CMAT01Y_INDEX, FREQUENCY_NONE);
		output.put(CMAT03Y_INDEX, FREQUENCY_NONE);
		output.put(CMAT05Y_INDEX, FREQUENCY_NONE);
		output.put(CMAT10Y_INDEX, FREQUENCY_NONE);
		output.put(PRIMBB_INDEX, FREQUENCY_NONE);
		output.put(EONIA_INDEX, FREQUENCY_NIGHT);
		output.put(USB3MTA_INDEX, FREQUENCY_NONE);
		
		return output;
	}
	
	/**
    * @return Map<String,String[]>
    * 		Create the map between ticker and base rate code.
    */
	private static final Map<String,String> createBaseRateMap() {
		Map<String,String> output = new HashMap<String,String>();
		output.put(FTDR_INDEX, CODE_TWO);
		output.put(FDTR_INDEX, CODE_THREE);
		output.put(US00ON_INDEX, CODE_FOUR);
		output.put(US0001W_INDEX, CODE_FOUR);
		output.put(US0001M_INDEX, CODE_FOUR);
		output.put(US00ON_INDEX, CODE_NINETY_NINE);
		output.put(US0001W_INDEX, CODE_ONE_HUNDRED);
		output.put(US0001M_INDEX, CODE_ONE_HUNDRED_ONE);
		output.put(US0001M_INDEX, CODE_ONE_HUNDRED_TWO);
		output.put(JY00SN_INDEX, CODE_FOUR);
		output.put(JY0001W_INDEX, CODE_FOUR);
		output.put(JY0001M_INDEX, CODE_FOUR);
		output.put(BP00ON_INDEX, CODE_FOUR);
		output.put(BP0001W_INDEX, CODE_FOUR);
		output.put(BP0001W_INDEX, CODE_FOUR);
		output.put(BP0001M_INDEX, CODE_FOUR);
		output.put(EE00ON_INDEX, CODE_FOUR);
		output.put(EE0001M_INDEX, CODE_FOUR);
		output.put(SF00SN_INDEX, CODE_FOUR);
		output.put(SF0001W_INDEX, CODE_FOUR);
		output.put(SF0001M_INDEX, CODE_FOUR);
		output.put(US0002M_EQUITY, CODE_FOUR);
		output.put(US0003M_INDEX, CODE_FOUR);
		output.put(US0006M_INDEX, CODE_FOUR);
		output.put(US0012M_INDEX, CODE_FOUR);
		output.put(US0003M_INDEX, CODE_ONE_HUNDRED_THREE);
		output.put(US0006M_INDEX, CODE_ONE_HUNDRED_FOUR);
		output.put(US0012M_INDEX, CODE_ONE_HUNDRED_FIVE);
		output.put(JY0002M_INDEX, CODE_FOUR);
		output.put(JY0003M_INDEX, CODE_FOUR);
		output.put(JY0006M_INDEX, CODE_FOUR);
		output.put(JY0012M_INDEX, CODE_FOUR);
		output.put(BP0002M_INDEX, CODE_FOUR);
		output.put(BP0003M_INDEX, CODE_FOUR);
		output.put(BP0006M_INDEX, CODE_FOUR);
		output.put(BP0012M_INDEX, CODE_FOUR);
		output.put(EE0002M_INDEX, CODE_FOUR);
		output.put(EE0003M_INDEX, CODE_FOUR);
		output.put(EE0006M_INDEX, CODE_FOUR);
		output.put(EE0012M_INDEX, CODE_FOUR);
		output.put(SF0002M_INDEX, CODE_FOUR);
		output.put(SF0003M_INDEX, CODE_FOUR);
		output.put(SF0006M_INDEX, CODE_FOUR);
		output.put(SF0012M_INDEX, CODE_FOUR);
		output.put(EUR001W_INDEX, CODE_SEVENTY_EIGHT);
		output.put(EUR002W_INDEX, CODE_SEVENTY_EIGHT);
		output.put(EUR001M_INDEX, CODE_SEVENTY_EIGHT);
		output.put(EUR002M_INDEX, CODE_SEVENTY_EIGHT);
		output.put(EUR003M_INDEX, CODE_SEVENTY_EIGHT);
		output.put(EUR006M_INDEX, CODE_SEVENTY_EIGHT);
		output.put(EUR009M_INDEX, CODE_SEVENTY_EIGHT);
		output.put(EUR012M_INDEX, CODE_SEVENTY_EIGHT);
		output.put(US00ON_CURNCY, CODE_THIRTEEN);
		output.put(BP00ON_CURNCY, CODE_THIRTEEN);
		output.put(JY00SN_CURNCY, CODE_THIRTEEN);
		output.put(EE00ON_CURNCY, CODE_THIRTEEN);
		output.put(SF00SN_CURNCY, CODE_THIRTEEN);
		output.put(CB3_GOVT, CODE_FOURTEEN);
		output.put(CB6_GOVT, CODE_SIXTEEN);
		output.put(CB1_GOVT, CODE_SEVENTEEN);
		output.put(MTA12_INDEX, CODE_EIGHTTEEN);
		output.put(CMAT01Y_INDEX, CODE_NINETEEN);
		output.put(CMAT03Y_INDEX, CODE_TWENTY);
		output.put(CMAT05Y_INDEX, CODE_TWENTY_ONE);
		output.put(CMAT10Y_INDEX, CODE_TWENTY_TWO);
		output.put(PRIMBB_INDEX, CODE_TWENTY_THREE);
		output.put(EONIA_INDEX, CODE_NINETY_FIVE);
		output.put(USB3MTA_INDEX, CODE_FIFTEEN);
		
		return output;
	}

	public Map<String, String> getBaseRateCodes() {
		return baseRateCodes;
	}

	public Map<String, String[]> getBaseRateRepricing() {
		return baseRateRepricing;
	}
}
