package com.accenture.loans.liq.db.beans.entities.oracle;

import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import lombok.Data;

@Data
@Entity
@Table(name = "VLS_TAX_REPORTING")
public class VlsTaxReportingEntity {

    @Id
    @Column(name = "TAX_RID_TAX_ID")
    private Long taxRidTaxId;

    @Column(name = "TAX_AMT_YTD_PAID")
    private BigDecimal taxAmtYtdPaid;
    @Column(name = "TAX_CDE_COUNTRY")
    private String taxCdeCountry;
    @Column(name = "TAX_CDE_STATE")
    private String taxCdeState;
    @Column(name = "TAX_TXT_FORM_CODE")
    private String taxTxtFormCode;
    @Column(name = "TAX_NME_FULL_NAME")
    private String taxNmeFullName;
    @Column(name = "TAX_ADR_CUST_LINE1")
    private String taxAdrCustLine1;
    @Column(name = "TAX_ADR_CUST_LINE2")
    private String taxAdrCustLine2;
    @Column(name = "TAX_ADR_CUST_CITY")
    private String taxAdrCustCity;
    @Column(name = "TAX_ADR_ZIP_CODE")
    private String taxAdrZipCode;
    @Column(name = "TAX_TSP_REC_CREATE")
    private Date taxTspRecCreate;

    @ManyToOne
    @JoinColumn(name = "TAX_NME_ALIAS_NAME", referencedColumnName = "OST_NME_ALIAS")
    private VlsOutstandingEntity outstanding;

    @OneToOne
    @JoinColumn(name = "TAX_CID_CUST_ID")
    private VlsCustomerEntity customer;

    @Override
    public String toString() {
        return ToStringBuilder.reflectionToString(this, ToStringStyle.SHORT_PREFIX_STYLE);
    }
}
