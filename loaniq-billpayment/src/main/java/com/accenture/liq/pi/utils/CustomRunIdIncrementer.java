package com.accenture.liq.pi.utils;

import java.util.Date;

import org.springframework.batch.core.JobParameters;
import org.springframework.batch.core.JobParametersBuilder;
import org.springframework.batch.core.launch.support.RunIdIncrementer;

/**
 * Updates the currentTime param to avoid the error: A job instance already
 * exists and is complete for parameters
 *
 */
public class CustomRunIdIncrementer extends RunIdIncrementer {
    @Override
    public JobParameters getNext(JobParameters parameters) {

        JobParameters params = (parameters == null) ? new JobParameters() : parameters;
        
        return super.getNext(new JobParametersBuilder(params).addDate("currentTime", new Date()).toJobParameters());
    }
}
