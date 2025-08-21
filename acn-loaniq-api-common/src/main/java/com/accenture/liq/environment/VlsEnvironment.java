package com.accenture.liq.environment;

import java.lang.invoke.MethodHandles;
import java.time.LocalDate;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.accenture.liq.utils.LoanIQScriptLoader;
import com.accenture.liq.utils.LoanIQService;

@Component
public class VlsEnvironment {
    private static final Logger LOGGER = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());

    private static final String CURRENT_BUSINESS_DATE = "CurrentBusinessDate";

    @Autowired
    private LoanIQScriptLoader loanIQScriptLoader;

    @Autowired
    private LoanIQService loanIQService;

    private LocalDate localDate = null;

    public LocalDate getCurrentBusinessDate() {

        if (localDate == null) {

            LOGGER.debug("Calling API to getCurrentBusinessDate");

            final String xqRequest = loanIQScriptLoader.getScriptByName(CURRENT_BUSINESS_DATE);
            String currentBusinessDate = loanIQService.getSingleValue(xqRequest, CURRENT_BUSINESS_DATE);

            if (StringUtils.isNotBlank(currentBusinessDate)) {
                String[] dateArray = currentBusinessDate.split("-");
                if (dateArray.length == 3) {
                    localDate = LocalDate.of(Integer.parseInt(dateArray[0]), Integer.parseInt(dateArray[1]),
                            Integer.parseInt(dateArray[2]));
                }
            }
        }

        return localDate;
    }

    public void resetCachedData() {
        localDate = null;
    }
}
