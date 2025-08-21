package com.accenture.loans.liq.db.beans.entities.oracle;

import java.util.List;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.accenture.loans.liq.db.beans.entities.oracle.abstracts.TlsEscrowAccount;

@Entity
@Table(name = "VLS_ESCROW_ACCOUNT")
public class VlsEscrowAccount extends TlsEscrowAccount {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ESA_RID_OUTSTANDNG")
    private VlsOutstandingEntity outstanding;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "escrowAccount")
    private List<VlsEscrowItem> escrowItems;

    @Override
    public String toString() {
        return ToStringBuilder.reflectionToString(this, ToStringStyle.SHORT_PREFIX_STYLE);
    }
}
