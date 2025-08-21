package com.accenture.liq.pi.repository;

import java.lang.invoke.MethodHandles;

import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.stereotype.Component;

import com.accenture.liq.pi.beans.InvoicePaymentRow;
import com.accenture.liq.pi.enums.InvoicePaymentEnum;
import com.accenture.liq.pi.enums.InvoiceTypeEnum;
import com.accenture.liq.utils.LoanIQScriptLoader;
import com.accenture.loans.liq.db.service.LoanIQJdbcLoader;

@Component
public class InvoicePaymentJdbc {
    private static final Logger LOGGER = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());
    private static final String GET_INVOICE_PAYMENT = "getInvoicePayment";

    @Autowired
    private LoanIQScriptLoader loanIQScriptLoader;

    @Autowired
    private LoanIQJdbcLoader loanIQJdbcLoader;

    @Autowired
    private DataSource dataSource;

    public InvoicePaymentRow readInvoice(String alias) {
        loanIQJdbcLoader.setDataSource(dataSource);

        String sql = loanIQScriptLoader.getSQLByName(GET_INVOICE_PAYMENT);
        sql = sql.replace("?", "'" + alias + "'");

        InvoicePaymentRow invoicePaymentRow = null;

        try {
            invoicePaymentRow = (InvoicePaymentRow) loanIQJdbcLoader.queryForObject(sql, (rs, n) -> {

                String invoiceTypeStr = rs.getString(InvoicePaymentEnum.INVOICE_TYPE.getColumnName()).trim()
                        .toUpperCase();
                InvoiceTypeEnum invoiceType = InvoiceTypeEnum.valueOf(invoiceTypeStr);

                InvoicePaymentRow dto = new InvoicePaymentRow();

                dto.setInvoiceType(invoiceType);
                dto.setInvoiceId(rs.getString(InvoicePaymentEnum.INVOICE_ID.getColumnName()));
                dto.setInvoiceAmount(rs.getBigDecimal(InvoicePaymentEnum.INVOICE_AMOUNT.getColumnName()));
                dto.setRemIntr(rs.getString(InvoicePaymentEnum.REM_INSTR.getColumnName()));
                dto.setCurrency(rs.getString(InvoicePaymentEnum.CURRENCY.getColumnName()));
                dto.setDeal(rs.getString(InvoicePaymentEnum.DEAL.getColumnName()));

                return dto;
            });
        } catch (EmptyResultDataAccessException e) {
            LOGGER.debug("No data was found for alias: [{}]", alias);
        }

        return invoicePaymentRow;
    }
}
