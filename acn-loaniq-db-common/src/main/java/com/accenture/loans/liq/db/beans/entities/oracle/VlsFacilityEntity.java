package com.accenture.loans.liq.db.beans.entities.oracle;

import java.util.List;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.PrimaryKeyJoinColumn;
import javax.persistence.Table;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.accenture.loans.liq.db.beans.entities.oracle.abstracts.TlsFacilityEntity;

@Entity
@Table(name = "VLS_FACILITY")
public class VlsFacilityEntity extends TlsFacilityEntity {

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "FAC_CDE_CURRENCY", referencedColumnName = "CRC_CDE_CURRENCY", insertable = false, updatable = false)
    private VlsCrossCurrency crossCurrency;

    @OneToOne(fetch = FetchType.LAZY)
    @PrimaryKeyJoinColumn
    private VlsCollatDefine collateralDefinition;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "facility")
    private List<VlsObjExtAtrEntity> extAttributes;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "facility")
    private List<VlsFacSublimit> facSublimit;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "facility")
    private List<VlsAchOut> outgoingAch;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "facility")
    private List<VlsGlEntry> glEntry;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "facility")
    private List<VlsFacBorrDetl> facilityBorrower;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "facility")
    private List<VlsProductEvent> productEvent;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "facility")
    private List<VlsOutstandingEntity> outstanding;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "FAC_PID_DEAL", referencedColumnName = "DEA_PID_DEAL")
    private VlsDealEntity deal;

    @Override
    public String toString() {
        return ToStringBuilder.reflectionToString(this, ToStringStyle.SHORT_PREFIX_STYLE);
    }
}
