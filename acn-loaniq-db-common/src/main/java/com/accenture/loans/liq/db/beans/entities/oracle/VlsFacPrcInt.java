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
@Table(name = "VLS_FAC_PRC_INT")
public class VlsFacPrcInt {
    @Id
    @Column(name = "FPI_RID_FAC_PR_INT")
    private String fpiRidFacPrInt;

    @Column(name = "FPI_TXT_FORMULA")
    private String fpiTxtFormula;
    @Column(name = "FPI_PCT_RATE")
    private BigDecimal fpePctRate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "FPI_CDE_PRC_OPTION")
    private VlsOutstandingEntity outstanding;

    @Override
    public String toString() {
        return ToStringBuilder.reflectionToString(this, ToStringStyle.SHORT_PREFIX_STYLE);
    }
}
