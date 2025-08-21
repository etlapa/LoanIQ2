package com.accenture.loans.liq.db.beans.entities.oracle.abstracts;

import javax.persistence.Column;
import javax.persistence.Id;
import javax.persistence.MappedSuperclass;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import lombok.Data;

@Data
@MappedSuperclass
public abstract class TlsDealEntity {
    @Id
    @Column(name = "DEA_PID_DEAL")
    private String deaPidDeal;

    @Column(name = "DEA_CDE_EXPENSE")
    private String deaCdeExpense;
    @Column(name = "DEA_NME_ALIAS_NAME")
    private String deaNmeAliasName;
    @Column(name = "DEA_UID_REL_MANAGR")
    private String deaUidRelMangr;
    @Column(name = "DEA_IND_CRA")
    private String deaIndCra;

    @Override
    public String toString() {
        return ToStringBuilder.reflectionToString(this, ToStringStyle.SHORT_PREFIX_STYLE);
    }
}
