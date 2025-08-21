package com.accenture.liq.beans.data.factory;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.time.format.DateTimeParseException;

import org.apache.commons.lang3.StringUtils;

public class FieldDateDataType extends FieldProcessor {

    private static final String DEFAULT_VALUE = "19000101";
    private static final String BLANK_VALUE = "        ";
    private static final String BASIC_ISO_DATE_PATTERN = "^\\d{4}(0?[1-9]|1[012])(0?[1-9]|[12][0-9]|3[01])$";
    private static final String BASIC_DASH_ISO_DATE_PATTERN = "^\\d{4}-(0?[1-9]|1[012])-(0?[1-9]|[12][0-9]|3[01])$";
    private static final String LOCALIZED_DASH_ISO_DATE_PATTERN = "^(0?[1-9]|[12][0-9]|3[01])-[a-zA-Z]{3}-\\d{4}$";
    private static final String DATE_TIME_PATTERN = "^(\\d{4})-(\\d{2})-(\\d{2}) (\\d{2}):(\\d{2}):(\\d{2}).(\\d{1})$";
    // ISO8601, e.g., 2017-02-15T16:21:45-06:00, 2017-02-25T13:26:29Z.
    // Caveat : Doesn't support omission of colons, dashes, year-week-dayOfWeek,
    // or ordinal(day-of-year) dates.
    // Assumes valid dates: 31 Feb 2017 (2017-02-31T) would fail to match this
    // pattern.
    private static final String ISO_8601_SUBSET_PATTERN = "^(?:[1-9]\\d{3}-(?:(?:0[1-9]|1[0-2])-(?:0[1-9]|1\\d|2[0-8])|(?:0[13-9]|1[0-2])-(?:29|30)|(?:0[13578]|1[02])-31)|(?:[1-9]\\d(?:0[48]|[2468][048]|[13579][26])|(?:[2468][048]|[13579][26])00)-02-29)T(?:[01]\\d|2[0-3]):[0-5]\\d:[0-5]\\d(?:\\.\\d{1,9})?(?:Z|[+-][01]\\d:[0-5]\\d)$";
    private static final String FORMAT_PATTERN = "dd-MMM-uuuu";
    private static final int EXPECTED_INPUT_LENGTH = 11;

    @Override
    public String process(String fieldValue, String sizeStr) {
        return process(fieldValue, sizeStr, false);
    }

    @Override
    public String process(String fieldValue, String sizeStr, boolean defaultValue) throws DateTimeParseException {
        String finalValue = null;
        LocalDate localDate = null;
        if (StringUtils.isBlank(fieldValue) && defaultValue) {
            finalValue = DEFAULT_VALUE;
        } else if (StringUtils.isBlank(fieldValue)) {
            finalValue = BLANK_VALUE;
        } else if (fieldValue.matches(BASIC_ISO_DATE_PATTERN)) {
            finalValue = fieldValue;
        } else if (fieldValue.matches(BASIC_DASH_ISO_DATE_PATTERN)) {
            localDate = LocalDate.parse(fieldValue, DateTimeFormatter.ISO_LOCAL_DATE);
        } else if (fieldValue.matches(DATE_TIME_PATTERN)) {
            String[] dates = fieldValue.split(" ");
            if (dates.length == 2 && StringUtils.isNotBlank(dates[0])) {
                localDate = LocalDate.parse(dates[0], DateTimeFormatter.ISO_LOCAL_DATE);
            } else if (defaultValue) {
                finalValue = DEFAULT_VALUE;
            }
        } else if (fieldValue.matches(LOCALIZED_DASH_ISO_DATE_PATTERN)) {
            int lenCheck = fieldValue.length();
            if (lenCheck < EXPECTED_INPUT_LENGTH) {
                fieldValue = "0".concat(fieldValue);
            }
            DateTimeFormatter formatter = new DateTimeFormatterBuilder().parseCaseInsensitive()
                    .appendPattern(FORMAT_PATTERN).toFormatter();
            localDate = LocalDate.parse(fieldValue, formatter);
        } else if (fieldValue.matches(ISO_8601_SUBSET_PATTERN)) {
            localDate = LocalDate.parse(fieldValue, DateTimeFormatter.ISO_DATE_TIME);
        } else {
            localDate = LocalDate.parse(fieldValue);
        }
        if (null != localDate) {
            finalValue = localDate.format(DateTimeFormatter.BASIC_ISO_DATE);
        }
        return finalValue;
    }

}
