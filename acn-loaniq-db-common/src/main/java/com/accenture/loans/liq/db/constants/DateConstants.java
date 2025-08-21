package com.accenture.loans.liq.db.constants;

import java.lang.invoke.MethodHandles;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.annotation.PostConstruct;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.accenture.liq.utils.LoanIQDateUtils;
import com.accenture.loans.liq.db.repository.EnvironmentRepository;

import lombok.Data;

@Data
@Component
public class DateConstants {
    private static final Logger LOGGER = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());
    private static final String DEFAULT_DATE_FORMAT = "MM-dd-yyyy";

    private Date currentBusinessDate;
    private Date firstDayOfMonth;
    private Date firstDayOfYear;
    private List<Date> daysOfMonth;

    @Autowired
    private EnvironmentRepository envRepository;

    @PostConstruct
    public void initIt() throws Exception {
        LOGGER.debug("Prepared to call getCurrentBusinessDate at DateConstants");

        String currentBusinessDateStr = envRepository.getCurrentBusinessDate();

        currentBusinessDate = LoanIQDateUtils.strToTime(currentBusinessDateStr, DEFAULT_DATE_FORMAT);

        if (currentBusinessDate != null) {
            LocalDate currentDate = LoanIQDateUtils.asLocalDate(currentBusinessDate);
            firstDayOfMonth = LoanIQDateUtils.asDate(currentDate.withDayOfMonth(1));
            firstDayOfYear = LoanIQDateUtils.asDate(currentDate.withDayOfYear(1));
            daysOfMonth = createDaysOfMonth();
        }
    }

    private List<Date> createDaysOfMonth() {
        List<Date> daysOfMonth = new ArrayList<>();
        if (firstDayOfMonth.equals(currentBusinessDate)) {
            daysOfMonth.add(currentBusinessDate);
        }
        else if (LoanIQDateUtils.getDiffInDays(firstDayOfMonth, currentBusinessDate) > 0) {
            Date currentDay = firstDayOfMonth;
            daysOfMonth.add(currentDay);
            while (LoanIQDateUtils.getDiffInDays(currentDay, currentBusinessDate) > 0) {
                currentDay = LoanIQDateUtils.addDays(currentDay, 1);
                daysOfMonth.add(currentDay);
            }
        }
        return daysOfMonth;
    }

    @Override
    public String toString() {
        return ToStringBuilder.reflectionToString(this, ToStringStyle.SHORT_PREFIX_STYLE);
    }
}
