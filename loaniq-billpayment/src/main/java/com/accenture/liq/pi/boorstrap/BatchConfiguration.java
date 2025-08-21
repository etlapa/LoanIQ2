package com.accenture.liq.pi.boostrap;

import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.configuration.annotation.EnableBatchProcessing;
import org.springframework.batch.core.configuration.annotation.JobBuilderFactory;
import org.springframework.batch.core.configuration.annotation.StepBuilderFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.accenture.liq.pi.business.tasklet.CreateReportTasklet;
import com.accenture.liq.pi.business.tasklet.InvoiceProcessingTasklet;
import com.accenture.liq.pi.utils.CustomRunIdIncrementer;

@Configuration
@EnableBatchProcessing
public class BatchConfiguration {

    @Autowired
    private JobBuilderFactory jobBuilderFactory;

    @Autowired
    private StepBuilderFactory stepBuilderFactory;

    @Autowired
    private InvoiceProcessingTasklet invoiceProcessingTasklet;

    @Autowired
    private CreateReportTasklet createReportTasklet;

    @Bean
    public Job customJob() {
        return jobBuilderFactory.get("customJob").incrementer(new CustomRunIdIncrementer()).start(invoiceProcessing())
                .next(createReport()).build();
    }

    private Step invoiceProcessing() {
        return stepBuilderFactory.get("invoiceProcessing").tasklet(invoiceProcessingTasklet).build();
    }

    private Step createReport() {
        return stepBuilderFactory.get("createReport").tasklet(createReportTasklet).build();
    }
}
