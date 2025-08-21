package com.accenture.loans.liq.db.beans.entities.oracle;

import java.util.List;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.accenture.loans.liq.db.beans.entities.oracle.abstracts.TlsDealEntity;

@Entity
@Table(name = "VLS_DEAL")
public class VlsDealEntity extends TlsDealEntity {

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "deal")
    private List<VlsLockout> liqMNLockout;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "deal")
    private List<VlsDealBorrower> dealBorrower;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "deal")
    private List<VlsOutstandingEntity> outstanding;

    @Override
    public String toString() {
        return ToStringBuilder.reflectionToString(this, ToStringStyle.SHORT_PREFIX_STYLE);
    }
}
