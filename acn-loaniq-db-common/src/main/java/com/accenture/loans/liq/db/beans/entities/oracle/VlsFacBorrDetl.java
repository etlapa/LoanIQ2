package com.accenture.loans.liq.db.beans.entities.oracle;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table(name = "VLS_FAC_BORR_DETL")
public class VlsFacBorrDetl {

    @Id
    @Column(name = "FBD_RID_BORR_DETLS")
    private String fbdRidBorrDetls;

    @Column(name = "FBD_IND_PRIM_BORR")
    private String fbdIndPrimBorr;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "FBD_PID_FACILITY")
    private VlsFacilityEntity facility;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "FBD_RID_DEAL_BORR")
    private VlsDealBorrower dealBorrower;

}
