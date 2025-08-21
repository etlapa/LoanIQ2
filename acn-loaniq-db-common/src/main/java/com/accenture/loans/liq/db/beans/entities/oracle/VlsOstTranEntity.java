package com.accenture.loans.liq.db.beans.entities.oracle;

import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import lombok.Data;

@Data
@Entity
@Table(name = "VLS_OST_TRAN")
public class VlsOstTranEntity {
    @Id
    @Column(name = "OTR_RID_OST_TRAN")
    private String otrRidOstTran;

    @Column(name = "OTR_AMT_ACTUAL")
    private BigDecimal otrAmtActual;
    @Column(name = "OTR_AMT_REQUESTED")
    private BigDecimal otrAmtRequested;
    @Column(name = "OTR_DTE_RELEASE")
    private Date otrDteRealease;
    @Column(name = "OTR_CDE_OBJ_STATE")
    private String otrCdeObjState;
    @Column(name = "OTR_DTE_EFFECTIVE")
    private Date otrDteEffective;
    @Column(name = "OTR_CDE_TYPE")
    private String otrCdeType;

    @Override
    public String toString() {
        return ToStringBuilder.reflectionToString(this, ToStringStyle.SHORT_PREFIX_STYLE);
    }
}
