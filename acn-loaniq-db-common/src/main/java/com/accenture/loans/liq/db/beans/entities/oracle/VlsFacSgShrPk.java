package com.accenture.loans.liq.db.beans.entities.oracle;

import java.io.Serializable;
import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Embeddable;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import lombok.Data;

@Data
@Embeddable
public class VlsFacSgShrPk implements Serializable {
    /**
    * 
    */
    private static final long serialVersionUID = 5032427792332928198L;

    @Column(name = "FST_CID_LENDER")
    private String fstCidLender;
    @Column(name = "FST_PID_FACILITY")
    private String fstPidFacility;
    @Column(name = "FST_AMT_GROSS")
    private BigDecimal fstAmtGross;
    @Column(name = "FST_IND_HOST_BANK")
    private String fstIndHostBank;
    @Column(name = "FST_RID_LENDER_SG")
    private String fstRidLenderSg;
    @Column(name = "FST_PID_DEAL")
    private String fstPidDeal;

    @Override
    public String toString() {
        return ToStringBuilder.reflectionToString(this, ToStringStyle.SHORT_PREFIX_STYLE);
    }
}
