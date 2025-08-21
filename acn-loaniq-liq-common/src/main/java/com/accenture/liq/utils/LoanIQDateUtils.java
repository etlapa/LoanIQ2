package com.accenture.liq.utils;

import java.lang.invoke.MethodHandles;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.LocalDate;
import java.time.Period;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LoanIQDateUtils {
    private static final Logger LOGGER = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());
    private static final String DEFAULT_DATE_FORMAT = "yyyy-MM-dd";
    private static final String FORMAT_PATTERN = "dd-MMM-uuuu";
    private static final String FORMAT_TO_EXTRACT = "(([0-9])|([0-2][0-9])|([3][0-1]))\\-(Jan|Feb|Mar|Apr|May|Jun|Jul|Aug|Sep|Oct|Nov|Dec)\\-\\d{4}";

    public static Date strToTime(String dateStr) {
        return strToTime(dateStr, DEFAULT_DATE_FORMAT);
    }

    public static Date strToTime(String dateStr, String patternIn) {
        SimpleDateFormat sdf = new SimpleDateFormat(patternIn);
        if (StringUtils.isNotBlank(dateStr)) {
            try {
                return sdf.parse(dateStr);
            } catch (ParseException e) {
                LOGGER.warn("An error occured trying to parse [{}] to date in format [{}]. Error: [{}]", dateStr,
                        patternIn, e.getMessage());
            }
        }
        return null;
    }

    public static String asISO8601(Date date) {
        String dateStr = null;
        if (date != null) {
            SimpleDateFormat sdf = new SimpleDateFormat(DEFAULT_DATE_FORMAT);
            dateStr = sdf.format(date);
        }
        return dateStr;
    }

    public static String asBasicISO(Date inputDate) {
        return (inputDate != null) ? inputDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDate()
                .format(DateTimeFormatter.BASIC_ISO_DATE) : null;
    }

    public static Date asDate(LocalDate localDate) {
        Date firstDayOfMonth = null;
        if (localDate != null) {
            firstDayOfMonth = Date.from(localDate.atStartOfDay(ZoneId.systemDefault()).toInstant());
        }
        return firstDayOfMonth;
    }

    public static LocalDate asLocalDate(Date date) {
        LocalDate localDate = null;
        if (date != null) {
            localDate = date.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        }
        return localDate;
    }

    public static Integer getDiffInMonths(Date initialDate, Date finalDate) {
        return getDiffTimeFrame(initialDate, finalDate, ChronoUnit.MONTHS);
    }

    public static Integer getDiffInDays(Date initialDate, Date finalDate) {
        return getDiffTimeFrame(initialDate, finalDate, ChronoUnit.DAYS);
    }

    public static Integer getDiffTimeFrame(Date initialDate, Date finalDate, ChronoUnit unit) {
        Integer total = null;
        if (unit.equals(ChronoUnit.MONTHS)) {
            Period period = readPeriod(initialDate, finalDate);
            total = Math.toIntExact(period.toTotalMonths());
        } else if (unit.equals(ChronoUnit.DAYS)) {
            Period period = readPeriod(initialDate, finalDate);
            total = Math.toIntExact(period.getDays());
        }
        return total;
    }

    private static Period readPeriod(Date initialDate, Date finalDate) {
        Period period = null;
        if (initialDate != null && finalDate != null) {
            ZoneId defaultZoneId = ZoneId.systemDefault();

            Instant initialInstant = initialDate.toInstant();
            LocalDate initLocalDate = initialInstant.atZone(defaultZoneId).toLocalDate();

            Instant finalInstant = finalDate.toInstant();
            LocalDate finalLocalDate = finalInstant.atZone(defaultZoneId).toLocalDate();

            period = Period.between(initLocalDate, finalLocalDate);
        }
        return period;
    }

    /**
     * Short-way to add/subtract days to a date
     * 
     * @param dateIn
     *            - Input date to operate in format yyyy-MM-dd
     * @param days
     *            - Number of days to add/subtract
     * @return
     */
    public static String addDaysToDate(String dateIn, int days) {
        return addDaysToDate(dateIn, days, DEFAULT_DATE_FORMAT, DEFAULT_DATE_FORMAT);
    }

    /**
     * Returns a date in the required string format
     * 
     * @param dateIn
     *            - Date to operate
     * @param days
     *            - Number of days to add/subtract
     * @param patterIn
     *            - Input date format pattern
     * @param patternOut
     *            - Output date format pattern
     * @return
     */
    public static String addDaysToDate(String dateIn, int days, String patterIn, String patternOut) {
        String output = null;
        try {
            SimpleDateFormat sdf = new SimpleDateFormat(patternOut);
            Calendar c = Calendar.getInstance();
            Date date = strToTime(dateIn, patterIn);
            c.setTime(date);
            c.add(Calendar.DATE, days); // Adding n-days
            output = sdf.format(c.getTime());
        } catch (NullPointerException e) {
            LOGGER.error("Error trying to addDaysToDate: [{}]", e.getMessage());
        }
        return output;
    }

    public static Date addDays(Date dateIn, int days) {
        Calendar c = Calendar.getInstance();
        c.setTime(dateIn);
        c.add(Calendar.DATE, days); // Adding n-days
        return c.getTime();
    }

    public static List<LocalDate> extractDatesFromString(String comments) {
        List<LocalDate> datesFound = new ArrayList<>();

        if (StringUtils.isNotEmpty(comments)) {
            Pattern patternToExtract = Pattern.compile(FORMAT_TO_EXTRACT);
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern(FORMAT_PATTERN);
            Matcher m = patternToExtract.matcher(comments);
            List<String> matches = new ArrayList<>();

            while (m.find()) {
                matches.add(m.group());// whole group
            }

            matches.forEach(dateFound -> {
                LOGGER.debug("Date found [{}] in string [{}]", dateFound, comments);
                LocalDate localDate = LocalDate.parse(dateFound, formatter);
                datesFound.add(localDate);
            });
        }

        return datesFound;
    }
}
