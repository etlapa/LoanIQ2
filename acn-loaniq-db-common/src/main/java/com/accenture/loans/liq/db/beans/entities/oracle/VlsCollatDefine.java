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
@Table(name = "VLS_COLLAT_DEFINE")
public class VlsCollatDefine {
    @Id
    @Column(name = "COE_RID_COL_DEFINE")
    private String coeRidColDefine;

    @Column(name = "COE_CDE_PRI_COL_TY")
    private String coeCdePriColTy;

    @Override
    public String toString() {
        return ToStringBuilder.reflectionToString(this, ToStringStyle.SHORT_PREFIX_STYLE);
    }
}
