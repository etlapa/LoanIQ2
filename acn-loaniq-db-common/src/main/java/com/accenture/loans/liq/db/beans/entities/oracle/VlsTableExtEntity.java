package com.accenture.loans.liq.db.beans.entities.oracle;

import java.math.BigDecimal;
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
@Table(name = "VLS_TABLE_EXT")
public class VlsTableExtEntity {
    @Id
    @Column(name = "TEX_RID_TABLE_EXT")
    private String texRidTableExt;

    @Column(name = "TEX_NME_POTEN_COL")
    private String texNmePotenCol;
    @Column(name = "TEX_TXT_VALUE")
    private String texTxtValue;
    @Column(name = "TEX_CDE_OWNER_TYPE")
    private String texCdeOwnerType;
    @Column(name = "TEX_DTE_VALUE")
    private Date txtDteValue;
    @Column(name = "TEX_INT_VALUE")
    private Integer texIntValue;
    @Column(name = "TEX_RTO_VALUE")
    private BigDecimal texRtoValue;
    @Column(name = "TEX_IND_VALUE")
    private String texIndValue;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "TEX_RID_OWNER", referencedColumnName = "SCI_RID_ITEM")
    private VlsScheduleItem scheduleItem;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "TEX_RID_OWNER", referencedColumnName = "SCH_RID_SCHEDULE", insertable = false, updatable = false)
    private VlsSchedule schedule;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "TEX_RID_OWNER", insertable = false, updatable = false)
    private VlsOutstandingEntity outstanding;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "TEX_RID_OWNER", insertable = false, updatable = false)
    private VlsCustomerEntity customer;

    @Override
    public String toString() {
        return ToStringBuilder.reflectionToString(this, ToStringStyle.SHORT_PREFIX_STYLE);
    }
}
