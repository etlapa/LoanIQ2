package com.accenture.liq.percentages.business.db2txt;

import org.springframework.stereotype.Component;

import com.accenture.liq.percentages.beans.FacVlsSummaryEntityBean;
import com.accenture.liq.percentages.beans.FacVlsTxtOutputBean;

@Component
public class FacRecordBuilderDb2Txt {
    public FacVlsTxtOutputBean process(FacVlsSummaryEntityBean summaryEntityBean) {
	FacVlsTxtOutputBean vlsTxtOutputBean = new FacVlsTxtOutputBean();

	vlsTxtOutputBean.setFacility(summaryEntityBean.getFacility());
	vlsTxtOutputBean.setLender(summaryEntityBean.getLender());
	if (summaryEntityBean.getAmount() != null) {
	    vlsTxtOutputBean.setAmount(summaryEntityBean.getAmount().toPlainString());
	}
	if (summaryEntityBean.getPercentage() != null) {
	    vlsTxtOutputBean.setPercentage(summaryEntityBean.getPercentage().toPlainString());
	}
	vlsTxtOutputBean.setHostBank(summaryEntityBean.getHostBank());
	return vlsTxtOutputBean;
    }
}
