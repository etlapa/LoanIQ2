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
@Table(name = "VLS_PRODUCT_EVENT")
public class VlsProductEvent {

    @Id
    @Column(name = "PRE_RID_PROD_EVENT")
    private String preRidProdEvent;

    @Column(name = "PRE_DTE_EFFECTIVE")
    private Date preDteEffective;
    @Column(name = "PRE_CDE_EVENT_TYPE")
    private String preCdeEventType;
    @Column(name = "PRE_TXT_EVENT_CMT")
    private String preTxtEventCmt;
    @Column(name = "PRE_CDE_PROD_TYPE")
    private String preCdeProdType;
    @Column(name = "PRE_TSP_REC_UPDATE")
    private Date preTspRecUpdate;
    @Column(name = "PRE_TSP_REC_CREATE")
    private Date preTspRecCreate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "PRE_PID_PRODUCT_ID", referencedColumnName = "FAC_PID_FACILITY")
    private VlsFacilityEntity facility;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "PRE_RID_OWNER", referencedColumnName = "FTR_RID_COMMIT_TRN")
    private VlsFacCommitTrn commitmentTransaction;

    @Override
    public String toString() {
        return ToStringBuilder.reflectionToString(this, ToStringStyle.SHORT_PREFIX_STYLE);
    }
}
