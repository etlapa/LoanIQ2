package com.accenture.liq.utils;

import java.lang.invoke.MethodHandles;
import java.lang.reflect.Field;
import java.math.BigDecimal;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.accenture.liq.beans.data.annotations.FieldFormat;
import com.accenture.liq.beans.data.requirements.FieldType;

public class LoanIQUtils {
    private static final Logger LOGGER = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());

    public static boolean isNumericField(Field field) {
        boolean isNumeric = false;
        if (field.getAnnotation(FieldFormat.class) != null) {
            FieldFormat annotation = field.getAnnotation(FieldFormat.class);
            FieldType fieldType = annotation.fieldType();
            if (fieldType.equals(FieldType.NUMERIC)) {
                isNumeric = true;
            }
        }
        return isNumeric;
    }

    public static String readBigDecimal(BigDecimal amount) {
        return (amount != null) ? amount.toPlainString() : null;
    }

    public static BigDecimal parseBigDecimal(String amount) {
        BigDecimal newAmount = null;

        if (StringUtils.isNotBlank(amount)) {
            try {
                newAmount = new BigDecimal(amount);
            } catch (NumberFormatException e) {
                LOGGER.error("Error trying to parse [{}] as BigDecimal", amount);
                LOGGER.error("error: [{}]", e.getMessage());
            }
        }

        return newAmount;
    }
    
    /**
     * Checks if the API returned success=true
     *
     * @param response
     * @return boolean Whether the API call returned success=true.
     */
    public static boolean isAPICallSuccessful(String response) {
        boolean success = false;
        String regex = "success=\"true\"";
        Pattern p = Pattern.compile(regex, Pattern.MULTILINE);
        Matcher m = p.matcher(response);
        if (m.find()) {
            success = true;
        }
        else {
            success = false;
        }
        return success;
    }
}
