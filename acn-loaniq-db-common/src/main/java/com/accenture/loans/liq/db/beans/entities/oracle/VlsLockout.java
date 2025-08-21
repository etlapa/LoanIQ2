package com.accenture.loans.liq.db.beans.entities.oracle;

import java.util.Date;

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
@Table(name = "VLS_LOCKOUT")
public class VlsLockout {
    @Id
    @Column(name = "LKT_RID_LOCKOUT")
    private String lktRidLockout;

    @Column(name = "LKT_UID_REC_CREATE")
    private Date lktUidRedCreate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "LKT_RID_OWNER", referencedColumnName = "DEA_PID_DEAL")
    private VlsDealEntity deal;

    @Override
    public String toString() {
        return ToStringBuilder.reflectionToString(this, ToStringStyle.SHORT_PREFIX_STYLE);
    }
}
