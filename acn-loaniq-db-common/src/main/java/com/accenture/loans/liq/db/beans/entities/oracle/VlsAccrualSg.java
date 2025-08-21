package com.accenture.loans.liq.db.beans.entities.oracle;

import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import lombok.Data;

@Data
@Entity
@Table(name = "VLS_ACCRUAL_SG")
public class VlsAccrualSg {

    @Id
	@Column(name = "ASG_RID_ACCRUAL_SG")
    private String asg_rid_accrual_sg;
    @Column(name = "ASG_RID_OWNER")
    private String asg_rid_owner;
    @Column(name = "ASG_RID_CUS_SVC_GR")
    private String asg_rid_cus_svc_gr;
    @Column(name = "ASG_AMT_ACCRUAL")
    private BigDecimal asg_amt_accrual;
    @Column(name = "ASG_AMT_ACR_ADJ")
    private BigDecimal asg_amt_acr_adj;
    @Column(name = "ASG_AMT_ACR_CRUMB")
    private BigDecimal asg_amt_acr_crumb;
    @Column(name = "ASG_TSP_REC_UPDATE")
    private Date asg_tsp_rec_update;
    @Column(name = "ASG_TSP_REC_CREATE")
    private Date asg_tsp_rec_create;
    @Column(name = "ASG_UID_REC_CREATE")
    private String asg_uid_rec_create;
    @Column(name = "ASG_UID_REC_UPDATE")
    private String asg_uid_rec_update;
    @Column(name = "ASG_CID_LENDER")
    private String asg_cid_lender;
    @Column(name = "ASG_IND_HOST_BANK")
    private String asg_ind_host_bank;
    @Column(name = "ASG_AMT_PR_CYC_ADJ")
    private BigDecimal asg_amt_pr_cyc_adj;
    @Column(name = "ASG_AMT_PROJ_EOC")
    private BigDecimal asg_amt_proj_eoc;
    @Column(name = "ASG_RID_ORIG_BKT")
    private String asg_rid_orig_bkt;
    @Column(name = "ASG_AMT_ACR_YST")
    private BigDecimal asg_amt_acr_yst;
    @Column(name = "ASG_AMT_ACR_TDY")
    private BigDecimal asg_amt_acr_tdy;
    @Column(name = "ASG_UID_LAST_ACCRL")
    private String asg_uid_last_accrl;
    @Column(name = "ASG_TSP_LAST_ACCRL")
    private Date asg_tsp_last_accrl;
    @Column(name = "ASG_AMT_MANUAL_ADJ")
    private BigDecimal asg_amt_manual_adj;
    @Column(name = "ASG_AMT_MIN_ACCR")
    private BigDecimal asg_amt_min_accr;
    @Column(name = "ACC_CDE_OWNER_TYPE")
    private String acc_cde_owner_type;
    @Column(name = "ACC_RID_OWNER")
    private String acc_rid_owner;
    @Column(name = "CONVERSION_RATE")
    private String conversion_rate;
    @Column(name = "ASG_AMT_LST_AJ_ACR_EXT")
    private BigDecimal asg_amt_lst_aj_acr_ext;
    @Column(name = "ASG_AMT_LST_AJ_PRI_EXT")
    private BigDecimal asg_amt_lst_aj_pri_ext;

    @Override
    public String toString() {
        return ToStringBuilder.reflectionToString(this, ToStringStyle.SHORT_PREFIX_STYLE);
    }
}
