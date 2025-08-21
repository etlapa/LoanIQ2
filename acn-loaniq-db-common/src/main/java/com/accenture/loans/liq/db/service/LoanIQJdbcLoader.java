package com.accenture.loans.liq.db.service;

import java.lang.invoke.MethodHandles;

import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import com.accenture.liq.utils.LoanIQScriptLoader;

@Component
public class LoanIQJdbcLoader extends JdbcTemplate {
    private static final Logger LOGGER = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());

    @Autowired
    private LoanIQScriptLoader loanIQScriptLoader;

    public LoanIQJdbcLoader(DataSource dataSource) {
        super(dataSource);
    }

    public void execSQL(String script) {
        String caller = Thread.currentThread().getStackTrace()[2].getMethodName();
        String sql = loanIQScriptLoader.getSQLByName(script);
        LOGGER.debug("executing [{}]...", caller);
        // LOGGER.debug("[{}]", sql.replace("\r\n", " "));
        execute(sql);
    }
}
