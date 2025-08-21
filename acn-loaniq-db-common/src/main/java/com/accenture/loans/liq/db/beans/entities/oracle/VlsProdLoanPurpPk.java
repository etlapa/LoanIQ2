package com.accenture.loans.liq.db.beans.entities.oracle;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Embeddable;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import lombok.Data;

@Data
@Embeddable
public class VlsProdLoanPurpPk implements Serializable {

    /**
     * 
     */
    private static final long serialVersionUID = 3156689562572736345L;

    @Column(name = "PLP_CDE_LOAN_PURP")
    private String plpCdeLoanPurp;
    @Column(name = "PLP_CDE_PROD_TYPE")
    private String plpCdeProdType;
    @Column(name = "PLP_PID_PRODUCT_ID")
    private String plpPidProductId;

    @Override
    public String toString() {
        return ToStringBuilder.reflectionToString(this, ToStringStyle.SHORT_PREFIX_STYLE);
    }
}
