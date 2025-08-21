package com.accenture.loans.liq.db.beans.entities.oracle;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

@Entity
@Table(name = "VLS_DEAL_BORROWER")
public class VlsDealBorrower {
    @Id
    @Column(name = "DBR_RID_DEAL_BORR")
    private String dbrRidDealBorr;

    @Column(name = "DBR_IND_PRIM_BORR")
    private String dbrIndPrimBorr;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "DBR_PID_DEAL")
    private VlsDealEntity deal;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "DBR_CID_CUST_ID")
    private VlsCustomerEntity customer;

    @Override
    public String toString() {
        return ToStringBuilder.reflectionToString(this, ToStringStyle.SHORT_PREFIX_STYLE);
    }
}
