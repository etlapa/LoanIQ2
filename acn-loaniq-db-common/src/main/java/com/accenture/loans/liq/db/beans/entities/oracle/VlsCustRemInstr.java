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
@Table(name = "VLS_CUST_REM_INSTR")
public class VlsCustRemInstr {
    @Id
    @Column(name = "CRI_RID_REM_INSTR")
    private String criRidRemInstr;
    @Column(name = "CRI_XID_DDA_ACCT")
    private String criXidddaAcct;
    @Column(name = "CRI_CDE_ABA_NUM")
    private String criCdeAbaNum;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CRI_CID_CUST_ID")
    private VlsCustomerEntity customer;

    @Override
    public String toString() {
        return ToStringBuilder.reflectionToString(this, ToStringStyle.SHORT_PREFIX_STYLE);
    }
}
