package com.accenture.loans.liq.db.beans.entities.oracle;

import java.math.BigDecimal;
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

import lombok.Data;

@Data
@Entity
@Table(name = "VLS_GL_ENTRY")
public class VlsGlEntry {
    @Id
    @Column(name = "GLE_RID_GL_ENTRY")
    private String cleRidGlEntry;

    @Column(name = "GLE_CDE_GL_SHTNAME")
    private String gleCdeGlShtName;
    @Column(name = "GLE_CDE_GL_ACCOUNT")
    private String gleCdeGlAccount;
    @Column(name = "GLE_CDE_BUS_TRAN")
    private String gleCdeBusTran;
    @Column(name = "GLE_CDE_SEC_TYPE")
    private String gleCdeSecType;
    @Column(name = "GLE_CDE_ACCTG_OPER")
    private String gleCdeAcctgOper;
    @Column(name = "GLE_DTE_POSTING")
    private Date gleDtePosting;
    @Column(name = "GLE_AMT_ENTRY")
    private BigDecimal gleAmtEntry;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "GLE_RID_OUTSTANDNG", referencedColumnName = "OST_RID_OUTSTANDNG")
    private VlsOutstandingEntity outstanding;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "GLE_PID_FACILITY")
    private VlsFacilityEntity facility;

    @Override
    public String toString() {
        return ToStringBuilder.reflectionToString(this, ToStringStyle.SHORT_PREFIX_STYLE);
    }
}
