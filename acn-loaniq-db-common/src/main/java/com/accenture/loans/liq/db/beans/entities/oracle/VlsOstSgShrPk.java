package com.accenture.loans.liq.db.beans.entities.oracle;

import java.io.Serializable;
import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Embeddable;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import lombok.Data;

@Data
@Embeddable
public class VlsOstSgShrPk implements Serializable {
    /**
    * 
    */
    private static final long serialVersionUID = 5032427792332928198L;

    @Column(name = "OSS_CID_LENDER")
    private String ossCidLender;
    @Column(name = "OSS_AMT_GROSS")
    private BigDecimal ossAmtGross;
    @Column(name = "OSS_IND_HOST_BANK")
    private String ossIndHostBank;
    @Column(name = "OSS_RID_LENDER_SG")
    private String ossRidLenderSg;

    public VlsOstSgShrPk(String ossCidLender, BigDecimal ossAmtGross) {
        this.ossCidLender = ossCidLender;
        this.ossAmtGross = ossAmtGross;
    }

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "OSS_RID_OUTSTANDNG")
    private VlsOutstandingEntity outstanding;

    @Override
    public String toString() {
        return ToStringBuilder.reflectionToString(this, ToStringStyle.SHORT_PREFIX_STYLE);
    }
}
