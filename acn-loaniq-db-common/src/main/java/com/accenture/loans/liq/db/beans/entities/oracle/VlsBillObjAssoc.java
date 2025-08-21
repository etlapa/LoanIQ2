package com.accenture.loans.liq.db.beans.entities.oracle;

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
@Table(name = "VLS_BILL_OBJ_ASSOC")
public class VlsBillObjAssoc {
    @Id
    @Column(name = "BOA_RID_BILL_ASSOC")
    private String boaRidBillAssoc;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "BOA_RID_OBJECT", referencedColumnName = "OST_RID_OUTSTANDNG")
    private VlsOutstandingEntity outstanding;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "BOA_RID_BTH", referencedColumnName = "BTH_RID_BILL")
    private VlsBillTextHdr persistentBill;

    @Override
    public String toString() {
        return ToStringBuilder.reflectionToString(this, ToStringStyle.SHORT_PREFIX_STYLE);
    }
}
