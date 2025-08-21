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
@Table(name = "VLS_ACCRUAL_CYCLE")
public class VlsAccrualCycle {
    @Id
    @Column(name = "ACC_RID_ACR_CYCLE")
    private String accRidAcrCycle;
    @Column(name = "ACC_CDE_OWNER_TYPE")
    private String accCdeOwnerType;
    @Column(name = "ACC_DTE_CYCLE_END")
    private Date accDteCycleEnd;
    @Column(name = "ACC_AMT_ACCRUAL")
    private BigDecimal accAmtAccrual;
    @Column(name = "ACC_DTE_CYCLE_DUE")
    private Date accDteCycleDue;
    @Column(name = "ACC_AMT_ACR_PAID")
    private BigDecimal accAmtAcrPaid;
    @Column(name = "ACC_TSP_LAST_ACCRL")
    private Date accTspLastAccrl;
    @Column(name = "ACC_AMT_ACR_TDY")
    private BigDecimal accAmtAcrTdy;
    @Column(name = "ACC_DTE_CYCLE_STRT")
    private Date accDteCycleStrt;
    @Column(name = "ACC_AMT_PR_CYC_ADJ")
    private BigDecimal accAmtPrCycAdj;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ACC_RID_OWNER")
    private VlsOutstandingEntity outstanding;

    @Override
    public String toString() {
        return ToStringBuilder.reflectionToString(this, ToStringStyle.SHORT_PREFIX_STYLE);
    }
}
