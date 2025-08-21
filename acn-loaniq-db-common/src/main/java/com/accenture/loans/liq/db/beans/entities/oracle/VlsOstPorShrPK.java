package com.accenture.loans.liq.db.beans.entities.oracle;

import java.io.Serializable;
import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Embeddable;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;

import lombok.Data;

@Data
@Embeddable
public class VlsOstPorShrPK implements Serializable {
    /**
     * 
     */
    private static final long serialVersionUID = -6370732562743767942L;

    @Column(name = "OFS_CID_LENDER")
    private String ofsCidLender;
    @Column(name = "OFS_AMT_CHARGE_OFF")
    private BigDecimal ofsAmtChargeOff;
    @Column(name = "OFS_AMT_INT_AP_PR")
    private BigDecimal ofsAmtIntApPr;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "OFS_RID_OUTSTANDNG")
    private VlsOutstandingEntity outstanding;
}
