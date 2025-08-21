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
public class VlsOstPrtShrPk implements Serializable {
    private static final long serialVersionUID = 2344488835460887654L;

    @Column(name = "OPS_CID_BUYER")
    private String opsCidBuyer;
    @Column(name = "OPS_CID_SELLER")
    private String opsCidSeller;
    @Column(name = "OPS_AMT_BOOKING")
    private BigDecimal opsAmtBooking;

    public VlsOstPrtShrPk() {
    }

    public VlsOstPrtShrPk(String opsCidSeller, BigDecimal opsAmtBooking) {
        this.opsCidSeller = opsCidSeller;
        this.opsAmtBooking = opsAmtBooking;
    }

    public VlsOstPrtShrPk(BigDecimal opsAmtBooking, String opsCidBuyer) {
        this.opsCidBuyer = opsCidBuyer;
        this.opsAmtBooking = opsAmtBooking;
    }

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "OPS_RID_OUTSTANDNG")
    private VlsOutstandingEntity outstanding;

    @Override
    public String toString() {
        return ToStringBuilder.reflectionToString(this, ToStringStyle.SHORT_PREFIX_STYLE);
    }
}
