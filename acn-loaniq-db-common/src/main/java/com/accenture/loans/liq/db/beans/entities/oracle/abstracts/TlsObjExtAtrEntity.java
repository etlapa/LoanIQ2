package com.accenture.loans.liq.db.beans.entities.oracle.abstracts;

import javax.persistence.Column;
import javax.persistence.Id;
import javax.persistence.MappedSuperclass;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import lombok.Data;

@Data
@MappedSuperclass
public abstract class TlsObjExtAtrEntity {
    @Id
    @Column(name = "OEA_RID_OB_EXT_ATR")
    private String oeaRidObExtAtr;
    @Column(name = "OEA_TXT_NAME")
    private String oeaTxtName;
    @Column(name = "OEA_TXT_VALUE")
    private String oeaTxtValue;
    @Column(name = "OEA_CDE_OWNER_TYPE")
    private String oeaCdeOwnerType;
    @Column(name = "OEA_RID_OWNER")
    private String oeaRidOwner;

    @Override
    public String toString() {
        return ToStringBuilder.reflectionToString(this, ToStringStyle.SHORT_PREFIX_STYLE);
    }
}
