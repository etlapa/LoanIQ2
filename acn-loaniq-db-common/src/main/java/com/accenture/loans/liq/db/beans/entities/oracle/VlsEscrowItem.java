package com.accenture.loans.liq.db.beans.entities.oracle;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.accenture.loans.liq.db.beans.entities.oracle.abstracts.TlsEscrowItem;

@Entity
@Table(name = "VLS_ESCROW_ITEM")
public class VlsEscrowItem extends TlsEscrowItem {
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ESI_RID_ESCRW_ACCT")
    private VlsEscrowAccount escrowAccount;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ESI_CID_CUST_ID")
    private VlsCustomerEntity customer;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ESI_RID_OUTSTANDNG")
    private VlsOutstandingEntity outstanding;

    @Override
    public String toString() {
        return ToStringBuilder.reflectionToString(this, ToStringStyle.SHORT_PREFIX_STYLE);
    }
}
