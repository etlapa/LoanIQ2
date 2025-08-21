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
@Table(name = "VLS_ACCR_CYCLE_PMT")
public class VlsAccrCyclePmt {
    @Id
    @Column(name = "ACP_RID_ACR_CY_PMT")
    private String acpRidAcrCyPmt;
    @Column(name = "ACP_DTE_EFFECTIVE")
    private Date acpDteEffective;
    @Column(name = "ACP_CDE_OWNER_TYPE")
    private String acpCdeOwnerType;
    @Column(name = "ACP_CDE_OBJ_STATE")
    private String acpCdeObjState;
    @Column(name = "ACP_CDE_PMT_TYPE")
    private String acpCdePmtType;
    @Column(name = "ACP_AMT_PAYMENT")
    private BigDecimal acpAmtPayment;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ACP_RID_OWNER")
    private VlsOutstandingEntity outstanding;

    @Override
    public String toString() {
        return ToStringBuilder.reflectionToString(this, ToStringStyle.SHORT_PREFIX_STYLE);
    }
}
