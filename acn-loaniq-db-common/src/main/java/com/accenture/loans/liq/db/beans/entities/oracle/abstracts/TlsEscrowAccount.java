package com.accenture.loans.liq.db.beans.entities.oracle.abstracts;

import javax.persistence.Column;
import javax.persistence.Id;
import javax.persistence.MappedSuperclass;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import lombok.Data;

@Data
@MappedSuperclass
public abstract class TlsEscrowAccount {
    @Id
    @Column(name = "ESA_RID_ESCRW_ACCT")
    private String esaRidEscrwAcct;

    @Override
    public String toString() {
        return ToStringBuilder.reflectionToString(this, ToStringStyle.SHORT_PREFIX_STYLE);
    }
}
