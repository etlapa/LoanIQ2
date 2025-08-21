package com.accenture.loans.liq.db.beans.entities.oracle;

import java.util.Date;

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
@Table(name = "VLS_CUST_RATING")
public class VlsCustRating {
    @Id
    @Column(name = "CRA_RID_CUST_RTG")
    private String craRidCustRtg;

    @Column(name = "CRA_CDE_EXTRTG_TYP")
    private String craCdeExtrtgTyp;
    @Column(name = "CRA_CDE_RTG_CURR")
    private String craCdeRtgCurr;
    @Column(name = "CRA_DTE_RATING_EFF")
    private Date craDteRatingEff;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CRA_CID_CUST_ID", referencedColumnName = "CUS_CID_CUST_ID")
    private VlsCustomerEntity customer;

    @Override
    public String toString() {
        return ToStringBuilder.reflectionToString(this, ToStringStyle.SHORT_PREFIX_STYLE);
    }
}
