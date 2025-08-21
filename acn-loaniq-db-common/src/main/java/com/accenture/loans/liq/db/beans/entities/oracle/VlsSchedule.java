package com.accenture.loans.liq.db.beans.entities.oracle;

import java.math.BigDecimal;
import java.util.Date;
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
@Table(name = "VLS_SCHEDULE")
public class VlsSchedule {
    @Id
    @Column(name = "SCH_RID_SCHEDULE")
    private String schRidSchedule;

    @Column(name = "SCH_CDE_OWNER_TYPE")
    private String schCdeOwnerType;
    @Column(name = "SCH_DTE_SCHEDULED")
    private Date scheDteScheduled;
    @Column(name = "SCH_CDE_BAL_TYPE")
    private String schCdeBalType;
    @Column(name = "SCH_AMT_MIN_MULT")
    private BigDecimal schAmtMinMult;
    @Column(name = "SCH_AMT_FIXED")
    private BigDecimal schAmtFixed;
    @Column(name = "SCH_DTE_AMORT_END")
    private Date schDteAmortEnd;
    @Column(name = "SCH_NUM_AMORT_PRDS")
    private Integer schNumAmortPrds;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "schedule")
    private List<VlsScheduleItem> scheduleItems;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "schedule")
    private List<VlsTableExtEntity> extAttributes;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "SCH_RID_OWNER", referencedColumnName = "OST_RID_OUTSTANDNG")
    private VlsOutstandingEntity outstanding;

    @Override
    public String toString() {
        return ToStringBuilder.reflectionToString(this, ToStringStyle.SHORT_PREFIX_STYLE);
    }
}
