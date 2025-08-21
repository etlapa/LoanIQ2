package com.accenture.liq.percentages.boostrap;

import java.util.ArrayList;
import java.util.List;

import org.springframework.batch.core.Job;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import com.accenture.liq.integration.config.BatchIntegrator;

@Primary
@Component
public class SetupBatchImpl extends BatchIntegrator {

    @Qualifier("facilityJob")
    @Autowired
    private Job facilityJob;

    @Override
    protected List<Job> getJobsToExecute() {
        List<Job> jobs = new ArrayList<>();

        jobs.add(facilityJob);

        return jobs;
    }
}
