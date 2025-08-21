package com.accenture.liq.fxrates.execution;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.core.BatchStatus;
import org.springframework.batch.core.JobExecution;
import org.springframework.batch.core.listener.JobExecutionListenerSupport;
import org.springframework.stereotype.Component;

@Component(value = "fxRateBatchListener")
public class FXRateBatchListener extends JobExecutionListenerSupport {

    private static final Logger LOGGER = LoggerFactory.getLogger(FXRateBatchListener.class);

    @Override
    public void beforeJob(JobExecution jobExecution) {
        LOGGER.info("Starting FX Rate Update Application!!");
    }

    @Override
    public void afterJob(JobExecution jobExecution) {
        BatchStatus status = jobExecution.getStatus();
        if (status == BatchStatus.COMPLETED) {
            LOGGER.info("FX Rate Update Application Completed!!");
        }
        else if (status == BatchStatus.FAILED) {
            LOGGER.info("FX Rate Update Application Failed With Error Code 5");
        }
    }
}
