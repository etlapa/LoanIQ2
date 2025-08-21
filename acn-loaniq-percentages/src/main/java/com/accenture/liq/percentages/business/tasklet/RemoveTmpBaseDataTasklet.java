package com.accenture.liq.percentages.business.tasklets;

import org.springframework.batch.core.StepContribution;
import org.springframework.batch.core.scope.context.ChunkContext;
import org.springframework.batch.core.step.tasklet.Tasklet;
import org.springframework.batch.repeat.RepeatStatus;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.accenture.liq.percentages.boostrap.InterfaceConfig;
import com.accenture.liq.percentages.repository.oracle.ReportRepository;

@Component
public class RemoveTmpBaseDataTasklet implements Tasklet, InitializingBean {

    @Autowired
    private ReportRepository reportRepository;

    @Autowired
    private InterfaceConfig interfaceConfig;
    
    @Override
    public void afterPropertiesSet() throws Exception {
    }

    @Override
    public RepeatStatus execute(StepContribution contribution, ChunkContext chunkContext) throws Exception {

        reportRepository.truncateFacilityData();
        reportRepository.truncateSublimitData();
        reportRepository.truncateOutstandingData();
        reportRepository.truncateGeneralData();
        reportRepository.truncateMostRecentsDates();
        reportRepository.truncateCommonData();
        reportRepository.truncateBaseData(interfaceConfig.getInterfaceId());
        reportRepository.truncateGLEntry();
        reportRepository.truncateFacBOData();
        reportRepository.truncateOstBOData();

        return RepeatStatus.FINISHED;
    }

}
