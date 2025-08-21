package com.accenture.loans.liq.db.beans.entities.oracle;

import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import lombok.Data;

@Data
@Entity
@Table(name = "VLS_OST_RATES")
public class VlsOstRates {
    @Id
    @Column(name = "ORT_RID_MF_RATES")
    private String ortRidMfRates;

    @Column(name = "ORT_CDE_RATE_BASIS")
    private String ortCdeRateBasis;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "outstandingRates")
    private List<VlsValueHistory> valueHistoryRecord;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ORT_RID_OUTSTANDNG", insertable = false, updatable = false)
    private VlsOutstandingEntity outstanding;

    @Override
    public String toString() {
        return ToStringBuilder.reflectionToString(this, ToStringStyle.SHORT_PREFIX_STYLE);
    }
}
