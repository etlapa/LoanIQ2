package com.accenture.loans.liq.db.beans.entities.oracle.abstracts;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.Column;
import javax.persistence.Id;
import javax.persistence.MappedSuperclass;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import org.hibernate.annotations.NaturalId;
import lombok.Data;

@Data
@MappedSuperclass
public abstract class TlsOutstanding implements Serializable {
    /**
     * 
     */
    private static final long serialVersionUID = 778447362569260635L;

    @Id
    @Column(name = "OST_RID_OUTSTANDNG")
    private String ostRidOutstanding;

    @Column(name = "OST_DTE_EXPIRY_ENT")
    private Date ostDteExpiryEnt;
    @Column(name = "OST_CDE_OUTSTD_TYP")
    private String ostCdeOutstdTyp;
    @Column(name = "OST_IND_ELG_98")
    private String ostIndElg98;
    @Column(name = "OST_TSP_REC_CREATE")
    private Date ostTspRecCreate;
    @Column(name = "OST_IND_DONT_MAIL")
    private String ostIndDontMail;
    @Column(name = "OST_IND_DONT_PRNT")
    private String ostIndDontPrint;
    @Column(name = "OST_NUM_BILL_DAYS")
    private Integer ostNumBillDays;
    @Column(name = "OST_AMT_ORIGINAL")
    private BigDecimal originalAmount;
    @Column(name = "OST_AMT_BANK_NET")
    private BigDecimal ostAmtBankNet;
    @Column(name = "OST_AMT_CURRENT")
    private BigDecimal ostAmtCurrent;
    @Column(name = "OST_CDE_PERF_STAT")
    private String ostCdePerfStat;
    @Column(name = "OST_CDE_LOAN_PURP")
    private String ostCdeLoanPurp;
    @Column(name = "OST_RID_COLLAT_DEF")
    private String ostRidCollatDef;
    @Column(name = "OST_DTE_EFFECTIVE")
    private Date ostDteEffective;
    @Column(name = "OST_CDE_RISK_TYPE")
    private String ostCdeRiskType;
    @Column(name = "OST_TSP_REC_UPDATE")
    private Date ostTspRecUpdate;
    @Column(name = "OST_DTE_PAID_DOWN")
    private Date ostDtePaidDown;
    @Column(name = "OST_CDE_GL_CLASS")
    private String ostCdeGlClass;
    @Column(name = "OST_NME_ALIAS")
    private String ostNmeAlias;
    @Column(name = "OST_CDE_ACR_PERIOD")
    private String ostCdeAcrPeriod;
    @Column(name = "OST_CDE_REPR_FREQ")
    private String ostCdeReprFreq;
    @NaturalId
    @Column(name = "OST_CDE_CURRENCY")
    private String ostCdeCurrency;
    @Column(name = "OST_CDE_PRICE_OPT")
    private String ostCdePriceOpt;
    @Column(name = "OST_IND_INC_XMLBIL")
    private String ostIndIncXmlbil;
    @Column(name = "OST_AMT_SCH_DISC")
    private BigDecimal ostAmtSchDisc;
    @Column(name = "OST_DTE_REPRICING")
    private Date ostDteRepricing;
    @Column(name = "OST_CDE_OB_ST_CTG")
    private String ostCdeObStCtg;
    @Column(name = "OST_CDE_OBJ_STATE")
    private String ostCdeObjState;

    @Override
    public String toString() {
        return ToStringBuilder.reflectionToString(this, ToStringStyle.SHORT_PREFIX_STYLE);
    }
}
