package com.accenture.loans.liq.db.beans.entities.oracle;

import java.math.BigDecimal;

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
@Table(name = "VLS_EVENT_FEE_PYMT")
public class VlsEventFeePymt {
    @Id
    @Column(name = "EFP_RID_FEE_PAYMNT")
    private String efpRidFeePaymnt;

    @Column(name = "EFP_AMT_REQUESTED")
    private BigDecimal efpAmtRequested;
    @Column(name = "EFP_AMT_ACTUAL")
    private BigDecimal efpAmtActual;
    @Column(name = "EFP_AMT_WAIVED")
    private BigDecimal efpAmtWaived;
    @Column(name = "EFP_CDE_FEE_TYPE")
    private String efpCdeFeeType;
    @Column(name = "EFP_CDE_OBJ_STATE")
    private String efpCdeObjState;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "EFP_RID_OWNER", referencedColumnName = "OST_RID_OUTSTANDNG")
    private VlsOutstandingEntity outstanding;

    @Override
    public String toString() {
        return ToStringBuilder.reflectionToString(this, ToStringStyle.SHORT_PREFIX_STYLE);
    }
}
