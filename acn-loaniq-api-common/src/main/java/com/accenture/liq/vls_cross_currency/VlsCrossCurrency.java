package com.accenture.liq.vls_cross_currency;

import java.lang.invoke.MethodHandles;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;
import java.util.HashMap;

import org.apache.commons.beanutils.PropertyUtils;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.accenture.liq.utils.LoanIQScriptLoader;
import com.accenture.liq.utils.LoanIQService;

@Component
public class VlsCrossCurrency {
    private static final Logger LOGGER = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());

    private static final String CROSS_CURRENCY = "CROSS_CURRENCY";

    @Autowired
    private LoanIQService loanIQService;

    @Autowired
    private LoanIQScriptLoader loanIQScriptLoader;

    private HashMap<String, BigDecimal> exchangeRates = new HashMap<>();
    private static final String RATE = "rate";

    public BigDecimal getExchangeRate(String currency) {
        if (exchangeRates.get(currency) != null) {
            return exchangeRates.get(currency);
        }
        return readExchangeRate(currency);
    }

    public void applyCurrency(Object objectInstance, String fieldName, String currency) {
        String valueStr = null;
        try {
            Object value = PropertyUtils.getProperty(objectInstance, fieldName);
            if (value != null) {
                valueStr = value.toString();
            } else {
                valueStr = "";
            }
        } catch (IllegalAccessException | InvocationTargetException | NoSuchMethodException
                | IllegalArgumentException e) {
            LOGGER.error("Error trying to read getter from [{}]. [{}]", objectInstance.getClass().getName(),
                    e.getMessage());
        }

        if (StringUtils.isNotBlank(valueStr)) {
            try {
                BigDecimal accAmtAccrual = new BigDecimal(valueStr);
                if (accAmtAccrual.compareTo(new BigDecimal(0)) != 0) {
                    BigDecimal rateExchange = getExchangeRate(currency);
                    String calculatedValue = accAmtAccrual.multiply(rateExchange).toPlainString();
                    try {
                        PropertyUtils.setProperty(objectInstance, fieldName, calculatedValue);
                    } catch (IllegalAccessException | InvocationTargetException | NoSuchMethodException e) {
                        LOGGER.error("Error tryin to read getter. [{}]", e.getMessage());
                    }
                }
            } catch (NumberFormatException e) {
                LOGGER.error("Error trying to parse field [{}] with value [{}] into BigDecimal for an instance of [{}]",
                        fieldName, valueStr, objectInstance.getClass().getName());
            }
        }
    }

    private BigDecimal readExchangeRate(String currency) {
        String xqRequest = loanIQScriptLoader.getScriptByName(CROSS_CURRENCY, currency);
        BigDecimal exchangeRate = null;

        String rate = loanIQService.getSingleValue(xqRequest, RATE);

        if (rate != null) {
            exchangeRate = new BigDecimal(rate);
        }

        exchangeRates.put(currency, exchangeRate);

        return exchangeRate;
    }

}
