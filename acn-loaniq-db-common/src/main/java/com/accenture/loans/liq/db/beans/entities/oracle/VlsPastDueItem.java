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
@Table(name = "VLS_PAST_DUE_ITEM")
public class VlsPastDueItem {
    @Id
    @Column(name = "PDI_RID_ITEM")
    private String pdiRidItem;

    @Column(name = "PDI_DSC_OWNER_TYPE")
    private String pdiDscOwnerType;
    @Column(name = "PDI_CDE_OWNER_TYPE")
    private String pdiCdeOwnerType;
    @Column(name = "PDI_AMT_PAST_DUE")
    private BigDecimal pdiAmtPastDue;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "PDI_RID_OWNER")
    private VlsOutstandingEntity outstanding;

    @Override
    public String toString() {
        return ToStringBuilder.reflectionToString(this, ToStringStyle.SHORT_PREFIX_STYLE);
    }
}
