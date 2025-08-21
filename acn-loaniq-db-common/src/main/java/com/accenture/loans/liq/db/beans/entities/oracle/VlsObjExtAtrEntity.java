package com.accenture.loans.liq.db.beans.entities.oracle;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.accenture.loans.liq.db.beans.entities.oracle.abstracts.TlsObjExtAtrEntity;

@Entity
@Table(name = "VLS_OBJ_EXT_ATR")
public class VlsObjExtAtrEntity extends TlsObjExtAtrEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "OEA_RID_OWNER", insertable = false, updatable = false)
    private VlsCustomerEntity customer;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "OEA_RID_OWNER", insertable = false, updatable = false)
    private VlsOutstandingEntity outstanding;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "OEA_RID_OWNER", insertable = false, updatable = false)
    private VlsOutstandingEntity facility;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "OEA_RID_OWNER", insertable = false, updatable = false)
    private VlsTaxReportingEntity taxReport;

    @Override
    public String toString() {
        return ToStringBuilder.reflectionToString(this, ToStringStyle.SHORT_PREFIX_STYLE);
    }
}
