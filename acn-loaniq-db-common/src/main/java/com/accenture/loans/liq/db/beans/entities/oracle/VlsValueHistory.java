package com.accenture.loans.liq.db.beans.entities.oracle;

import java.util.Date;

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
@Table(name = "VLS_VALUE_HISTORY")
public class VlsValueHistory {
    @Id
    @Column(name = "VAH_RID_VAL_HIST")
    private String vahRidValHist;

    @Column(name = "VAH_DTE_START")
    private Date vahDteStart;
    @Column(name = "VAH_DTE_END")
    private Date vahDteEnd;
    @Column(name = "VAH_CDE_VALUE_TYPE")
    private String vahCdeValueType;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "VAH_RID_OWNER")
    private VlsOstRates outstandingRates;

    @Override
    public String toString() {
        return ToStringBuilder.reflectionToString(this, ToStringStyle.SHORT_PREFIX_STYLE);
    }
}
