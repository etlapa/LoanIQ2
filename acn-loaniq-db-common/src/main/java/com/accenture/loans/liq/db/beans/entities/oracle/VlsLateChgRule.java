package com.accenture.loans.liq.db.beans.entities.oracle;

import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import lombok.Data;

@Data
@Entity
@Table(name = "VLS_LATE_CHG_RULE")
public class VlsLateChgRule {
    @Id
    @Column(name = "LCR_RID_RULE")
    private String lcrRidRule;

    @Column(name = "LCR_AMT_FLAT")
    private BigDecimal lcrAmtFlat;
    @Column(name = "LCR_PCT_BALANCE")
    private BigDecimal lcrPctBalance;
    @Column(name = "LCR_AMT_FLOOR")
    private BigDecimal lcrAmtFloor;
    @Column(name = "LCR_AMT_PSTDUE_FLR")
    private BigDecimal lcrAmtPstdueFlr;
    @Column(name = "LCR_IND_INT_BAL")
    private String lcrIndIntBal;
    @Column(name = "LCR_IND_PRINC_BAL ")
    private String lcrIndPrincBal;
    @Column(name = "LCR_IND_FEES_BAL")
    private String lcrIndFeesBal;
    @Column(name = "LCR_AMT_MIN_CHG")
    private BigDecimal lcrAmtMinChg;
    @Column(name = "LCR_AMT_MAX_CHG")
    private BigDecimal lcrAmtMaxChg;
    @Column(name = "LCR_NUM_GRACE_DAYS")
    private Integer lcrNumGraceDays;
    @Column(name = "LCR_CDE_CALC_BAL")
    private String lcrCdeCalcBal;
    @Column(name = "LCR_NUM_BILL_DAYS")
    private Integer lcrNumBillDays;
    @Column(name = "LCR_IND_ASSESS_MAT")
    private String lcrIndAssessMat;

    @Override
    public String toString() {
        return ToStringBuilder.reflectionToString(this, ToStringStyle.SHORT_PREFIX_STYLE);
    }
}
