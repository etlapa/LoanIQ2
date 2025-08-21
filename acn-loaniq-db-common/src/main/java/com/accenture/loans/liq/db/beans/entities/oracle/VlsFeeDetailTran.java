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
@Table(name = "VLS_FEE_DETAIL_TRAN")
public class VlsFeeDetailTran {

    @Id
    @Column(name = "FDT_RID_FEE_DETAIL")
    private String fdtRidFeeDetail;

    @Column(name = "FDT_AMT_AMOUNT")
    private BigDecimal fdtAmtAmount;
    @Column(name = "FDT_CDE_OWNER_TYPE")
    private String fdtCdeOwnerType;
    @Column(name = "FDT_RID_PORT_POS")
    private String fdtRidPortPos;
    @Column(name = "FDT_RID_OWNER")
    private String fdtRidOwner;
    @Column(name="FDT_CDE_FEE_TYPE")
    private String fdtCdeFeeType;

    @Override
    public String toString() {
        return ToStringBuilder.reflectionToString(this, ToStringStyle.SHORT_PREFIX_STYLE);
    }
}
