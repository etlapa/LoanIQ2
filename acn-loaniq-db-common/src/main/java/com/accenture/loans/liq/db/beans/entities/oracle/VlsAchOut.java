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
@Table(name = "VLS_ACH_OUT")
public class VlsAchOut {

    @Id
    @Column(name = "ACH_RID_ACH")
    private String achRidAch;

    @Column(name = "ACH_CDE_ABA_NUM")
    private String achCdeAbaNum;
    @Column(name = "ACH_XID_ACCOUNT_NO")
    private String achXidAccountNo;
    @Column(name = "ACH_TSP_REC_CREATE")
    private Date achTspRecCreate;
    @Column(name = "ACH_CDE_QUEUE_STAT")
    private String achCdeQueueStat;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ACH_PID_FACILITY")
    private VlsFacilityEntity facility;

    @Override
    public String toString() {
        return ToStringBuilder.reflectionToString(this, ToStringStyle.SHORT_PREFIX_STYLE);
    }
}
