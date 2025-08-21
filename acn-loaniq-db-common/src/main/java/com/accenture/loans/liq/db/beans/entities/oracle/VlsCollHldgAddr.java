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

@Entity
@Table(name = "VLS_COLL_HLDG_ADDR")
public class VlsCollHldgAddr {

    @Id
    @Column(name = "CHA_RID_ADDRESS")
    private String chaRidAddress;

    @Column(name = "CHA_ADR_CITY")
    private String chaAdrCity;
    @Column(name = "CHA_ADR_LINE_1")
    private String chaAdrLine1;
    @Column(name = "CHA_ADR_LINE_2")
    private String chaAdrLine2;
    @Column(name = "CHA_ADR_LINE_3")
    private String chaAdrLine3;
    @Column(name = "CHA_ADR_LINE_4")
    private String chaAdrLine4;
    @Column(name = "CHA_ADR_ZIP_CODE")
    private String chaAdrZipCode;
    @Column(name = "CHA_CDE_STATE")
    private String chaCdeState;
    @Column(name = "CHA_CDE_COUNTRY")
    private String chaCdeCountry;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CHA_RID_HOLDING")
    private VlsCollatHolding collateralHolding;

    public String getChaRidAddress() {
	return chaRidAddress;
    }

    public void setChaRidAddress(String chaRidAddress) {
	this.chaRidAddress = chaRidAddress;
    }

    public String getChaAdrCity() {
	return chaAdrCity;
    }

    public void setChaAdrCity(String chaAdrCity) {
	this.chaAdrCity = chaAdrCity;
    }

    public String getChaAdrLine1() {
	return chaAdrLine1;
    }

    public void setChaAdrLine1(String chaAdrLine1) {
	this.chaAdrLine1 = chaAdrLine1;
    }

    public String getChaAdrLine2() {
	return chaAdrLine2;
    }

    public void setChaAdrLine2(String chaAdrLine2) {
	this.chaAdrLine2 = chaAdrLine2;
    }

    public String getChaAdrLine3() {
	return chaAdrLine3;
    }

    public void setChaAdrLine3(String chaAdrLine3) {
	this.chaAdrLine3 = chaAdrLine3;
    }

    public String getChaAdrLine4() {
	return chaAdrLine4;
    }

    public void setChaAdrLine4(String chaAdrLine4) {
	this.chaAdrLine4 = chaAdrLine4;
    }

    public String getChaAdrZipCode() {
	return chaAdrZipCode;
    }

    public void setChaAdrZipCode(String chaAdrZipCode) {
	this.chaAdrZipCode = chaAdrZipCode;
    }

    public String getChaCdeState() {
	return chaCdeState;
    }

    public void setChaCdeState(String chaCdeState) {
	this.chaCdeState = chaCdeState;
    }

    public String getChaCdeCountry() {
	return chaCdeCountry;
    }

    public void setChaCdeCountry(String chaCdeCountry) {
	this.chaCdeCountry = chaCdeCountry;
    }

    @Override
    public String toString() {
	return ToStringBuilder.reflectionToString(this, ToStringStyle.SHORT_PREFIX_STYLE);
    }
}
