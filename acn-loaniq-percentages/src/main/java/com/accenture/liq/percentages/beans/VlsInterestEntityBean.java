package com.accenture.liq.percentages.beans;

import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import lombok.Data;

@Data
@Entity
@Table(name = "interest")
public class VlsInterestEntityBean {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column
    private Long id;
    @Column
    private String lender;
    @Column(name = "servicing_group_id")
    private String servicingGroupId;
    @Column
    private String outstanding;
    @Column
    private String facility;
    @Column(name = "current_amount")
    private BigDecimal currentAmount;
    @Column(name = "host_bank")
    private String hostBank;
    @Column(name = "original_amount")
    private BigDecimal originalAmount;
    @Column
    private BigDecimal percentage;
    @Column(name = "proportional_amount")
    private BigDecimal proportionalAmount;
    @Column(name = "paid_down_date")
    private Date paidDownDate;
    @Column(name = "expiry_date")
    private Date expiryDate;
    @Column
    private String state1;
    @Column
    private String state2;
    @Column
    private String type;
    @Column
    private Integer participant;

    public VlsInterestEntityBean() {
    }

    public VlsInterestEntityBean(String outstanding) {
        this.outstanding = outstanding;
    }

    public VlsInterestEntityBean(String lender, String facility) {
        this.lender = lender;
        this.facility = facility;
    }

    public VlsInterestEntityBean(String facility, String lender, String hostBank, BigDecimal percentage) {
        this.facility = facility;
        this.lender = lender;
        this.hostBank = hostBank;
        this.percentage = percentage;
    }

    @Override
    public String toString() {
        return ToStringBuilder.reflectionToString(this, ToStringStyle.SHORT_PREFIX_STYLE);
    }
}
