package com.accenture.loans.liq.db.beans.entities.oracle.abstracts;

import java.util.Date;
import javax.persistence.Column;
import javax.persistence.Id;
import javax.persistence.MappedSuperclass;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import lombok.Data;

@Data
@MappedSuperclass
public abstract class TlsCustomerEntity {
    @Id
    @Column(name = "CUS_CID_CUST_ID")
    private String cusCidCustId;
    @Column(name = "CUS_CDE_BRANCH")
    private String cusCdeBranch;
    @Column(name = "CUS_NME_SHORT_NAME")
    private String cusNmeShortName;
    @Column(name = "CUS_NME_FULL_NAME")
    private String cusNmeFullName;
    @Column(name = "CUS_TSP_REC_UPDATE")
    private Date cusTspRecUpdate;
    @Column(name = "CUS_CDE_CUST_DESC")
    private String cusCdeCustDesc;
    @Column(name = "CUS_CDE_PRIM_SIC")
    private String cusCdePrimSic;

    @Override
    public String toString() {
        return ToStringBuilder.reflectionToString(this, ToStringStyle.SHORT_PREFIX_STYLE);
    }
}
