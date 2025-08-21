package com.accenture.liq.fxrates.execution;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

import org.springframework.batch.item.ItemProcessor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.accenture.liq.utils.LoanIQService;
import com.accenture.liq.utils.XMLWrapper;

@Component("fxRateBatchProcessor")
public class FXRateProcessor implements ItemProcessor<String, String> {

    @Autowired
    private LoanIQService loanIQService;

    private static int passedResult = 0;
    private static int failedResult = 0;
    private static final int INVALIDRECORDIDENTIFIER = 3;
    private static final int RATEVALUE = 14;
    private static final int ZERO = 0;
    private static final int ONE = 1;
    private static final int TWO = 2;
    private static final String USD = "USD";
    private static final String EOL = System.getProperty("line.separator");
    private static final Set<String> VALID_CURRENCY_CODES = new HashSet<>(Arrays.asList("AUD", "CAD", "CHF", "DKK",
            "EUR", "GBP", "HKD", "JPY", "MXN", "NOK", "NZD", "SEK", "SGD", "USD"));

    @Override
    public String process(String item) throws Exception {
        String[] fxRateParts = item.split(",");
        if (fxRateParts.length > INVALIDRECORDIDENTIFIER) {
            throw new IllegalAccessException("Invalid Record Found In FXRates");
        }
        String[] currencyCodes = fxRateParts[ZERO].split(" ");
        String firstCode = currencyCodes[ONE];
        String secondCode = currencyCodes[TWO];
        String date = fxRateParts[ONE].split(" ")[ONE];
        String[] spotRates = fxRateParts[TWO].split(" ")[ONE].split("/");
        BigDecimal firstRate = new BigDecimal(spotRates[ZERO]);
        BigDecimal secondRate = new BigDecimal(spotRates[ONE]);
        String currencyCode = secondCode.equalsIgnoreCase(USD) ? firstCode : secondCode;
        boolean invertedRate = secondCode.equalsIgnoreCase(USD);
        BigDecimal rate;
        if (!invertedRate) {
            rate = BigDecimal.ONE.divide(
                    firstRate.add(secondRate).divide(BigDecimal.valueOf(2L), RATEVALUE, RoundingMode.HALF_EVEN),
                    RATEVALUE, RoundingMode.HALF_EVEN);
        }
        else {
            rate = firstRate.add(secondRate).divide(BigDecimal.valueOf(2L), RATEVALUE, RoundingMode.HALF_EVEN);
        }
        if (!VALID_CURRENCY_CODES.contains(currencyCode)) {
            return null;
        }
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/uuuu");
        LocalDate formattedDate = LocalDate.parse(date, formatter);
        String convertedDate = formattedDate.format(DateTimeFormatter.ofPattern("uuuu-MM-dd"));
        String updateMessage = createUpdateMessage(currencyCode, convertedDate, rate.toPlainString());
        XMLWrapper response = loanIQService.callCustomApi(updateMessage);
        
        if (response.isSuccessResponse()) {
            passedResult++;
        }
        else {
            failedResult++;
        }
        return response.getXmlResponse();
    }

    /**
     * TODO: refactor this message
     *
     * @param currencyCode
     * @param convertedDate
     * @param rate
     * @return
     */
    private String createUpdateMessage(String currencyCode, String convertedDate, String rate) {
        rate = rate.substring(ZERO, Math.min(rate.length(), 8));
        StringBuilder message = new StringBuilder();
        message.append("<?xml version=\"1.0\" encoding=\"UTF-8\"?>").append(EOL);
        message.append("<!DOCTYPE UpdateCrossCurrency SYSTEM \"UpdateCrossCurrency.dtd\">").append(EOL);
        message.append("<UpdateCrossCurrency ").append(EOL);
        message.append("version=\"1.0\" ").append(EOL);
        message.append("currency=\"").append(currencyCode).append("\" ").append(EOL);
        message.append("fundingDesk=\"").append("USA").append("\" ").append(EOL);
        message.append("date=\"").append(convertedDate).append("\" ").append(EOL);
        message.append("rate=\"").append(rate).append("\">").append(EOL);
        message.append("</UpdateCrossCurrency>");
        return message.toString();
    }

    public static int getPassedRecords() {
        return passedResult;
    }

    public static int getFailedResult() {
        return failedResult;
    }

}
