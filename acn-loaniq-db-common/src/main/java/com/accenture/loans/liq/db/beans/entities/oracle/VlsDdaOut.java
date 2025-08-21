package com.accenture.loans.liq.db.beans.entities.oracle;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import lombok.Data;

@Data
@Entity
@Table(name = "VLS_DDA_OUT")
public class VlsDdaOut {

    @Id
    @Column(name = "DDA_RID_DDA")
    private String ddaRidDda;

    @Column(name = "DDA_CDE_QUEUE_STAT")
    private String ddaCdeQueueStat;

    @Override
    public String toString() {
        return ToStringBuilder.reflectionToString(this, ToStringStyle.SHORT_PREFIX_STYLE);
    }
}
