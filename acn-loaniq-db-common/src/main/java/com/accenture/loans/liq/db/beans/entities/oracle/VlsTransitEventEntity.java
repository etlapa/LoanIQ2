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
@Table(name = "VLS_TRANSIT_EVENT")
public class VlsTransitEventEntity {
    @Id
    @Column(name = "TRE_RID_TRAN_EVENT")
    private String treRidTranEvent;

    @Column(name = "TRE_CDE_ACTION")
    private String treCdeAction;
    @Column(name = "TRE_DTE_EFFECTIVE")
    private Date treDteEffective;
    @Column(name = "TRE_CDE_TIP_TYPE")
    private String treCdeTipType;
    @Column(name = "TRE_TXT_COMMENT")
    private String treTxtComment;
    @Column(name = "TRE_TSP_REC_CREATE")
    private Date treTspRecCreate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "TRE_RID_TIP")
    private VlsOstTranEntity ostTransaction;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "TRE_RID_OBJECT", referencedColumnName = "OST_RID_OUTSTANDNG")
    private VlsOutstandingEntity outstanding;

    @Override
    public String toString() {
        return ToStringBuilder.reflectionToString(this, ToStringStyle.SHORT_PREFIX_STYLE);
    }
}
