package com.accenture.loans.liq.db.beans.entities.oracle;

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
@Table(name = "VLS_SCHEDULE_ITEM")
public class VlsScheduleItem {

    @Id
    @Column(name = "SCI_RID_ITEM")
    private String sciRidItem;

    @Column(name = "SCI_DTE_ACT_DUE")
    private Date sciDteActDue;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "SCI_RID_SCHEDULE", referencedColumnName = "SCH_RID_SCHEDULE")
    private VlsSchedule schedule;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "scheduleItem")
    private List<VlsTableExtEntity> extAttributes;

    @Override
    public String toString() {
        return ToStringBuilder.reflectionToString(this, ToStringStyle.SHORT_PREFIX_STYLE);
    }
}
