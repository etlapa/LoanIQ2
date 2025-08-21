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
public class VlsFacPrtShrPk implements Serializable {
    private static final long serialVersionUID = 2344488835460887654L;

    @Column(name = "FPS_CID_BUYER")
    private String fpsCidBuyer;
    @Column(name = "FPS_CID_SELLER")
    private String fpsCidSeller;
    @Column(name = "FPS_AMT_BOOKING")
    private BigDecimal fpsAmtBooking;

    public VlsFacPrtShrPk() {
    }

    public VlsFacPrtShrPk(String fpsCidSeller, BigDecimal fpsAmtBooking) {
        this.fpsCidSeller = fpsCidSeller;
        this.fpsAmtBooking = fpsAmtBooking;
    }

    public VlsFacPrtShrPk(BigDecimal fpsAmtBooking, String fpsCidBuyer) {
        this.fpsCidBuyer = fpsCidBuyer;
        this.fpsAmtBooking = fpsAmtBooking;
    }

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "FPS_PID_FACILITY")
    private VlsFacilityEntity facility;

    @Override
    public String toString() {
        return ToStringBuilder.reflectionToString(this, ToStringStyle.SHORT_PREFIX_STYLE);
    }
}
