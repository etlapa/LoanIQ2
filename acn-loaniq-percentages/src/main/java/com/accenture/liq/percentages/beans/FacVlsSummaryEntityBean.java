package com.accenture.liq.percentages.beans;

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

@Data
@Entity
@Table(name = "fac_summary")
public class FacVlsSummaryEntityBean {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column
    private Long id;
    @Column(name = "servicing_group_id")
    private String servicingGroupId;
    @Column
    private String lender;
    @Column
    private String facility;
    @Column
    private String sublimitId;
    @Column(name = "host_bank")
    private String hostBank;
    @Column
    private BigDecimal amount;
    @Column
    private BigDecimal percentage;

    public FacVlsSummaryEntityBean() {
    }

    public FacVlsSummaryEntityBean(String facility, String sublimitId) {
        this.facility = facility;
        this.sublimitId = sublimitId;
    }

    public FacVlsSummaryEntityBean(String lender, String facility, BigDecimal amount, String hostBank) {
        this.lender = lender;
        this.facility = facility;
        this.amount = amount;
        this.hostBank = hostBank;
    }

    public FacVlsSummaryEntityBean(String lender, String facility, BigDecimal amount, String hostBank,
            String servicingGroupId) {
        this.lender = lender;
        this.facility = facility;
        this.amount = amount;
        this.hostBank = hostBank;
        this.servicingGroupId = servicingGroupId;
    }

    public FacVlsSummaryEntityBean(String lender, String facility, BigDecimal amount) {
        this.lender = lender;
        this.facility = facility;
        this.amount = amount;
    }

    public FacVlsSummaryEntityBean(String lender, String facility, BigDecimal amount, BigDecimal percentage) {
        this.lender = lender;
        this.facility = facility;
        this.amount = amount;
        this.percentage = percentage;
    }

    public FacVlsSummaryEntityBean(Long id, String lender, String facility, BigDecimal amount, BigDecimal percentage) {
        this.id = id;
        this.lender = lender;
        this.facility = facility;
        this.amount = amount;
        this.percentage = percentage;
    }

    public FacVlsSummaryEntityBean(Long id, String lender, String facility, BigDecimal amount, BigDecimal percentage,
            String hostBank) {
        this.id = id;
        this.lender = lender;
        this.facility = facility;
        this.amount = amount;
        this.percentage = percentage;
        this.hostBank = hostBank;
    }

    public FacVlsSummaryEntityBean(String facility, String sublimitId, String lender, BigDecimal amount,
            String hostBank, BigDecimal percentage, String servicingGroupId) {
        this.servicingGroupId = servicingGroupId;
        this.lender = lender;
        this.facility = facility;
        this.sublimitId = sublimitId;
        this.hostBank = hostBank;
        this.amount = amount;
        this.percentage = percentage;
    }

    @Override
    public String toString() {
        return ToStringBuilder.reflectionToString(this, ToStringStyle.SHORT_PREFIX_STYLE);
    }
}
