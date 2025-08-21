package com.accenture.loans.liq.db.beans.entities.oracle;

import java.util.List;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.accenture.loans.liq.db.beans.entities.oracle.abstracts.TlsCustomerEntity;

@Entity
@Table(name = "VLS_CUSTOMER")
public class VlsCustomerEntity extends TlsCustomerEntity {

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "customer")
    private List<VlsOutstandingEntity> outstandings;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "customer")
    private List<VlsObjExtAtrEntity> extAttributes;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "customer")
    private List<VlsCustAddress> customerAddress;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "customer")
    private List<VlsCustRemInstr> remittanceInstructions;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "customer")
    private List<VlsCustRating> customerExternalRating;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "customer")
    private List<VlsTableExtEntity> additionalStorage;

    @Override
    public String toString() {
        return ToStringBuilder.reflectionToString(this, ToStringStyle.SHORT_PREFIX_STYLE);
    }
}
