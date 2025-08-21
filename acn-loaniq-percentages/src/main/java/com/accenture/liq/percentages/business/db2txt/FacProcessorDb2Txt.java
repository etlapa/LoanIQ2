package com.accenture.liq.percentages.business.db2txt;

import org.springframework.batch.item.ItemProcessor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.accenture.liq.percentages.beans.FacVlsSummaryEntityBean;
import com.accenture.liq.percentages.beans.FacVlsTxtOutputBean;
import com.accenture.liq.utils.ReportFormatter;

@Component
public class FacProcessorDb2Txt implements ItemProcessor<FacVlsSummaryEntityBean, FacVlsTxtOutputBean> {

    @Autowired
    private FacRecordBuilderDb2Txt recordBuilderDb2Txt;

    @Autowired
    private ReportFormatter reportFormatter;

    @Override
    public FacVlsTxtOutputBean process(FacVlsSummaryEntityBean summaryEntityBean) throws Exception {

        FacVlsTxtOutputBean vlsTxtOutputBean = recordBuilderDb2Txt.process(summaryEntityBean);

        reportFormatter.process(vlsTxtOutputBean);

        return vlsTxtOutputBean;
    }
}
