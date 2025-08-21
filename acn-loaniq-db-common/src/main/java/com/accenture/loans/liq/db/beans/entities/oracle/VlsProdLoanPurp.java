package com.accenture.loans.liq.db.beans.entities.oracle;

import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.Table;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import lombok.Data;

@Data
@Entity
@Table(name = "VLS_PROD_LOAN_PURP")
public class VlsProdLoanPurp {

    @EmbeddedId
    private VlsProdLoanPurpPk pk;

    @Override
    public String toString() {
        return ToStringBuilder.reflectionToString(this, ToStringStyle.SHORT_PREFIX_STYLE);
    }
}
