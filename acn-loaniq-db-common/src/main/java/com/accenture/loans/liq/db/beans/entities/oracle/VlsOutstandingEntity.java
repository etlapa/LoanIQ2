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
import com.accenture.loans.liq.db.beans.entities.oracle.abstracts.TlsOutstanding;

@Entity
@Table(name = "VLS_OUTSTANDING")
public class VlsOutstandingEntity extends TlsOutstanding {

    /**
     * 
     */
    private static final long serialVersionUID = -3183643215635540838L;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "outstanding")
    private List<VlsObjExtAtrEntity> extAttributes;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "outstanding")
    private List<VlsTableExtEntity> additionalStorage;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "outstanding")
    private List<VlsCustAddress> customerAddress;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "outstanding")
    private List<VlsTransitEventEntity> transitEvent;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "outstanding")
    private List<VlsBillObjAssoc> billObjectAssoc;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "outstanding")
    private List<VlsSchedule> abstractSchedule;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "outstanding")
    private List<VlsGlEntry> glEntry;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "outstanding")
    private List<VlsAccrualCycle> accrualCycle;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "pk.outstanding")
    private List<VlsOstPorShr> ostPortfolioShare;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "outstanding")
    private List<VlsAccrCyclePmt> accrualCyclePayment;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "outstanding")
    private List<VlsEventFeePymt> eventFeePayment;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "outstanding")
    private List<VlsPastDueItem> liqMNPastDueItem;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "outstanding")
    private List<VlsFacPrcInt> interestPricingExtract;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "outstanding")
    private List<VlsCollatHolding> collateralHolding;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "outstanding")
    private List<VlsEscrowAccount> escrowAccounts;

    @OneToOne(fetch = FetchType.LAZY)
    @PrimaryKeyJoinColumn
    private VlsCollatDefine collateralDefinition;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "OST_CDE_CURRENCY", referencedColumnName = "CRC_CDE_CURRENCY", insertable = false, updatable = false)
    private VlsCrossCurrency crossCurrency;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "outstanding")
    private List<VlsOstRates> ostRates;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "OST_PID_FACILITY")
    private VlsFacilityEntity facility;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "OST_CID_BORROWER")
    private VlsCustomerEntity customer;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "OST_RID_LCHG_RULE")
    private VlsLateChgRule liqMNLateChargeRule;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "OST_PID_DEAL")
    private VlsDealEntity deal;

    @Override
    public String toString() {
        return ToStringBuilder.reflectionToString(this, ToStringStyle.SHORT_PREFIX_STYLE);
    }
}
