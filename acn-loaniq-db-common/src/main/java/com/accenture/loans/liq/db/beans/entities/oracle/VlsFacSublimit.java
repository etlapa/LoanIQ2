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
@Table(name = "VLS_FAC_SUBLIMIT")
public class VlsFacSublimit {
    @Id
    @Column(name = "FSB_PID_SUBLIMIT")
    private String fsbPidSublimit;

    @Column(name = "FSB_AMT_GLOBL_CURR")
    private BigDecimal fsbAmtGloblCurr;
    @Column(name = "FSB_CDE_SUBLIM_CCY")
    private String fsbCdeSublimCcy;
    @Column(name = "FSB_DTE_EFFECTIVE")
    private Date fsbDteEffective;
    @Column(name = "FSB_DTE_EXPIRY")
    private Date fsbDteExpiry;
    @Column(name = "FSB_DTE_FINAL_MAT")
    private Date fsbDteFinalMat;
    @Column(name = "FSB_NME_SUBLIMIT")
    private String fsbNmeSublimit;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "FSB_PID_FACILITY")
    private VlsFacilityEntity facility;

    @Override
    public String toString() {
        return ToStringBuilder.reflectionToString(this, ToStringStyle.SHORT_PREFIX_STYLE);
    }
}
