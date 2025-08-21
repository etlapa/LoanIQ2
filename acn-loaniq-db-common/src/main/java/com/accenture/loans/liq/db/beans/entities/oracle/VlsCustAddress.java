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
@Table(name = "VLS_CUST_ADDRESS")
public class VlsCustAddress {

    @Id
    @Column(name = "ADR_RID_ADDRESS")
    private String adrRidAddress;

    @Column(name = "ADR_DSC_ADDRESS")
    private String adrDscAddress;

    @Column(name = "ADR_ADR_CITY")
    private String adrAdrCity;
    @Column(name = "ADR_ADR_LINE_1")
    private String adrAdrLine1;
    @Column(name = "ADR_ADR_LINE_2")
    private String adrAdrLine2;
    @Column(name = "ADR_ADR_LINE_3")
    private String adrAdrLine3;
    @Column(name = "ADR_ADR_LINE_4")
    private String adrAdrLine4;
    @Column(name = "ADR_ADR_ZIP_CODE")
    private String adrAdrZipCode;
    @Column(name = "ADR_CDE_STATE")
    private String adrCdeState;
    @Column(name = "ADR_CDE_COUNTRY")
    private String adrCdeCountry;
    @Column(name = "ADR_CDE_PROVINCE")
    private String adrCdeProvince;
    @Column(name = "ADR_PHN_GENERAL")
    private String adrPhnGeneral;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ADR_CID_CUST_ID", referencedColumnName = "OST_CID_BORROWER")
    private VlsOutstandingEntity outstanding;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ADR_CID_CUST_ID", referencedColumnName = "CUS_CID_CUST_ID", insertable = false, updatable = false)
    private VlsCustomerEntity customer;

    @Override
    public String toString() {
        return ToStringBuilder.reflectionToString(this, ToStringStyle.SHORT_PREFIX_STYLE);
    }
}
