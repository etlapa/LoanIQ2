package com.accenture.loans.liq.db.beans.entities.oracle;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

@Entity
@Table(name = "VLS_COLLAT_HOLDING")
public class VlsCollatHolding {
    @Id
    @Column(name = "COH_RID_COL_HOLD")
    private String cohRidColHold;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "COH_RID_OUTSTANDNG")
    private VlsOutstandingEntity outstanding;

    @OneToOne(fetch = FetchType.LAZY, mappedBy = "collateralHolding")
    private VlsCollHldgAddr collatHoldingAddress;

    @OneToOne
    @JoinColumn(name = "COH_RID_COL_ITEM", referencedColumnName = "TEX_RID_OWNER")
    private VlsTableExtEntity tableExt;

    public String getCohRidColHold() {
        return cohRidColHold;
    }

    public void setCohRidColHold(String cohRidColHold) {
        this.cohRidColHold = cohRidColHold;
    }

    public VlsOutstandingEntity getOutstanding() {
        return outstanding;
    }

    public void setOutstanding(VlsOutstandingEntity outstanding) {
        this.outstanding = outstanding;
    }

    public VlsCollHldgAddr getCollatHoldingAddress() {
        return collatHoldingAddress;
    }

    public void setCollatHoldingAddress(VlsCollHldgAddr collatHoldingAddress) {
        this.collatHoldingAddress = collatHoldingAddress;
    }

    @Override
    public String toString() {
        return ToStringBuilder.reflectionToString(this, ToStringStyle.SHORT_PREFIX_STYLE);
    }
}
