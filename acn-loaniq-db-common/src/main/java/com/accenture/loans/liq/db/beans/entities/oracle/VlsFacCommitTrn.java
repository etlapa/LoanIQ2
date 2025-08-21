package com.accenture.loans.liq.db.beans.entities.oracle;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

@Entity
@Table(name = "VLS_FAC_COMMIT_TRN")
public class VlsFacCommitTrn {
    @Id
    @Column(name = "FTR_RID_COMMIT_TRN")
    private String ftrRidCommitTrn;

    @Column(name = "FTR_AMT_COMMITMENT")
    private BigDecimal ftrAmtCommitment;
    @Column(name = "FTR_DTE_EFFECTIVE")
    private Date ftrDteEffective;
    @Column(name="FTR_CDE_OBJ_STATE")
    private String ftrCdeObjState;
    
    @OneToMany(fetch = FetchType.LAZY, mappedBy = "commitmentTransaction")
    private List<VlsProductEvent> productEvent;

    @Override
    public String toString() {
        return ToStringBuilder.reflectionToString(this, ToStringStyle.SHORT_PREFIX_STYLE);
    }
}
