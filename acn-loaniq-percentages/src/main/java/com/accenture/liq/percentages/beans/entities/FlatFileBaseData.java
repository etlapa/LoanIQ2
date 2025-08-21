package com.accenture.liq.percentages.beans.entities;

import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import lombok.Data;

//TODO: rename class
@Data
@Entity
@Table(name = "ACN_PERCEN_BASE_DATA")
public class FlatFileBaseData {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "FFBD_ID")
    private Long ffbdId;

    // This is the lender
    @Column(name = "BWOE_OBR_OBLIGO")
    private String bwoeObrObligo;
    @Column(name = "HOST_BANK_IND")
    private String hostBankInd;
    @Column(name = "DEAL_ID")
    private String dealId;
    @Column(name = "FACILITY_ID")
    private String facilityId;
    @Column(name = "SUBLIMIT_ID")
    private String sublimitIdd;
    @Column(name = "OUTSTANDING_ID")
    private String outstandingId;

    // TO calculate percentages
    @Column(name = "AMOUNT")
    private BigDecimal amount;
    @Column(name = "PERCENTAGE")
    private BigDecimal percentage;
    @Column(name = "PARTICIPANT")
    private String participant;

    // Data Business Object
    @Column(name = "BWOE_F_USED_BALANCE")
    private BigDecimal bwoeFUsedBalance;
    @Column(name = "BWOE_F_COMM_BALANCE")
    private BigDecimal bwoeFCommBalance;
    @Column(name = "BWOE_F_AVAILABILITY")
    private BigDecimal bwoeFAvailability;
    @Column(name = "BWOE_C_ORIG_DISC_AMT")
    private BigDecimal bwoeCOrigDiscAmt;
    @Column(name = "BWOE_C_CURR_UNEARN_DISC_AMT")
    private BigDecimal bwoeCCurrUnearnDiscAmt;
    @Column(name = "BWOE_C_PRIN_PAST_DUE")
    private BigDecimal bwoeCPrinPastDue;
    @Column(name = "BWOE_C_CPR_BILL_PERIOD")
    private String bwoeCCprBillPeriod;
    @Column(name = "BWOE_OBN_NET_BOOK_BAL")
    private BigDecimal bwoeObnNetBookBal;
    @Column(name = "BWOE_OBN_PRS_BILL_PERIOD")
    private String bwoeObnPrsBillPeriod;
    @Column(name = "BWOE_OBN_CAS_RATE")
    private BigDecimal bwoeObnCasRate;
    @Column(name = "BWOE_OBN_CPS_PRIME_NO")
    private String bwoeObnCpsPrimeNo;
    @Column(name = "BWOE_OBN_CPS_FLOOR")
    private BigDecimal bwoeObnCpsFloor;
    @Column(name = "BWOE_OBN_CPS_CEILING")
    private BigDecimal bwoeObnCpsCeiling;

    @Column(name = "INTERFACE_ID")
    private String interfaceId;

    public FlatFileBaseData(String dealId, String facilityId, BigDecimal amount) {
        this.dealId = dealId;
        this.facilityId = facilityId;
        this.amount = amount;
    }

    public FlatFileBaseData(String facilityId, String lender) {
        this.bwoeObrObligo = lender;
        this.facilityId = facilityId;
    }

    public FlatFileBaseData(String lender, BigDecimal amount) {
        this.amount = amount;
        this.bwoeObrObligo = lender;
    }

    public FlatFileBaseData(String bwoeObrObligo, String hostBankInd, String dealId, String facilityId,
            String sublimitIdd, String outstandingId, BigDecimal amount, BigDecimal percentage) {
        this.bwoeObrObligo = bwoeObrObligo;
        this.hostBankInd = hostBankInd;
        this.dealId = dealId;
        this.facilityId = facilityId;
        this.sublimitIdd = sublimitIdd;
        this.outstandingId = outstandingId;
        this.amount = amount;
        this.percentage = percentage;
    }

    @Override
    public String toString() {
        return ToStringBuilder.reflectionToString(this, ToStringStyle.SHORT_PREFIX_STYLE);
    }
}
