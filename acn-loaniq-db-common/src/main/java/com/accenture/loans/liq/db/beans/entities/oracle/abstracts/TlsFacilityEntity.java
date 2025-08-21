package com.accenture.loans.liq.db.beans.entities.oracle.abstracts;

import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.Column;
import javax.persistence.Id;
import javax.persistence.MappedSuperclass;

@MappedSuperclass
public abstract class TlsFacilityEntity {
    @Id
    @Column(name = "FAC_PID_FACILITY")
    private String facPidFacility;

    @Column(name = "FAC_CDE_BRANCH")
    private String facCdeBranch;
    @Column(name = "FAC_CDE_PROC_AREA")
    private String facCdeProcArea;
    @Column(name = "FAC_IND_MULTI_CURR")
    private String facIndMultiCurr;
    @Column(name = "FAC_DTE_TERM_FAC")
    private Date facDteTermFac;
    @Column(name = "FAC_CDE_FAC_TYPE")
    private String facCdeFacType;
    @Column(name = "FAC_DTE_EXPIRY")
    private Date facDteExpiry;
    @Column(name = "FAC_CDE_CURRENCY")
    private String facCdeCurrency;
    @Column(name = "FAC_AMT_GLOBL_CURR")
    private BigDecimal facAmtGloblCurr;
    @Column(name = "FAC_AMT_GLOBL_ORIG")
    private BigDecimal facAmtGloblOrig;
    @Column(name = "FAC_TSP_REC_CREATE")
    private Date facTspRecCreate;
    @Column(name = "FAC_DTE_EFFECTIVE")
    private Date facDteEffective;
    @Column(name = "FAC_DTE_FINAL_MAT")
    private Date facDteFinalMat;
    @Column(name = "FAC_DTE_AMRT_MTRTY")
    private Date facDteAmrtMtrty;
    @Column(name = "FAC_CDE_PERFORMING")
    private String facCdePerforming;
    @Column(name = "FAC_RID_COLLAT_DEF")
    private String facRidCollatDef;
    @Column(name = "FAC_TSP_REC_UPDATE")
    private Date facTspRecUpdate;
    @Column(name = "FAC_CDE_FL_GL_MAP")
    private String facCdeFlMap;
}
