package com.accenture.loans.liq.db.beans.entities.oracle;

import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import lombok.Data;

@Data
@Entity
@Table(name = "VLS_BILL_TEXT_HDR")
public class VlsBillTextHdr {
    @Id
    @Column(name = "BTH_RID_BILL")
    private String bthRidBill;

    @Column(name = "BTH_DTE_PREPARED")
    private Date bthDtePrepared;
    @Column(name = "BTH_AMT_INT_DUE")
    private BigDecimal bthAmtIntDue;
    @Column(name = "BTH_DTE_BILL_DUE")
    private Date bthDteBillDue;

    @Override
    public String toString() {
        return ToStringBuilder.reflectionToString(this, ToStringStyle.SHORT_PREFIX_STYLE);
    }
}
