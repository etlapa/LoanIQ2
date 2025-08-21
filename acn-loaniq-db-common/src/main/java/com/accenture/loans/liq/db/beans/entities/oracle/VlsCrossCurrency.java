package com.accenture.loans.liq.db.beans.entities.oracle;

import java.io.Serializable;
import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import org.hibernate.annotations.NaturalId;

import lombok.Data;

@Data
@Entity
@Table(name = "VLS_CROSS_CURRENCY")
public class VlsCrossCurrency implements Serializable {
    /**
     * 
     */
    private static final long serialVersionUID = -6467178491478600610L;

    @Id
    @Column(name = "CRC_RID_CROSS_CURR")
    private String crcRidCrossCurr;

    @Column(name = "CRC_CDE_FUND_DESK")
    private String crcCdeFundDesk;
    @NaturalId
    @Column(name = "CRC_CDE_CURRENCY")
    private String crcCdeCurrency;
    @Column(name = "CRC_AMT_EXCHG_RATE")
    private BigDecimal crcAmtExchgRate;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CRC_CDE_CURRENCY", referencedColumnName = "OST_CDE_CURRENCY", insertable = false, updatable = false)
    private VlsOutstandingEntity outstanding;

    @Override
    public String toString() {
        return ToStringBuilder.reflectionToString(this, ToStringStyle.SHORT_PREFIX_STYLE);
    }
}
