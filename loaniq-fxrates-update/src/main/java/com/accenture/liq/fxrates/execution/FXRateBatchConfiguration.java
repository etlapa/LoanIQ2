package com.accenture.liq.fxrates.execution;

import java.nio.charset.StandardCharsets;

import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.configuration.annotation.JobBuilderFactory;
import org.springframework.batch.core.configuration.annotation.StepBuilderFactory;
import org.springframework.batch.core.launch.support.RunIdIncrementer;
import org.springframework.batch.item.ItemWriter;
import org.springframework.batch.item.file.FlatFileItemWriter;
import org.springframework.batch.item.file.transform.PassThroughLineAggregator;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.FileSystemResource;

import com.accenture.liq.constants.Constants;

@Configuration
public class FXRateBatchConfiguration {

    private final JobBuilderFactory jobBuilderFactory;
    private final StepBuilderFactory stepBuilderFactory;

    public FXRateBatchConfiguration(JobBuilderFactory jobBuilderFactory, StepBuilderFactory stepBuilderFactory) {
        this.jobBuilderFactory = jobBuilderFactory;
        this.stepBuilderFactory = stepBuilderFactory;
    }

    @Bean(name = "fxRateBatchWriter")
    public ItemWriter<String> writer(Constants constants) {
        FlatFileItemWriter<String> writer = new FlatFileItemWriter<>();
        writer.setLineAggregator(new PassThroughLineAggregator<>());
        writer.setLineSeparator(System.lineSeparator());
        writer.setShouldDeleteIfExists(true);
        writer.setEncoding(StandardCharsets.UTF_8.name());
        writer.setResource(new FileSystemResource(constants.OUTPUT_FOLDER.concat(constants.PROPERTY_TXT_EXPORT_FILE_PATH)));
        writer.setFooterCallback(footer -> {
            footer.write("FX Rate Update Complete.");
            footer.write(System.lineSeparator());
            footer.write("Succeeded: " + FXRateProcessor.getPassedRecords() + "\nFailed: "
                    + FXRateProcessor.getFailedResult());
        });
        return writer;
    }

    @Bean(name = "fxRateStepOne")
    public Step fxRateStepOne(@Qualifier("fxRateBatchReader") FXRateFileReader reader,
            @Qualifier("fxRateBatchProcessor") FXRateProcessor processor,
            @Qualifier("fxRateBatchWriter") ItemWriter<String> writer) {
        return stepBuilderFactory.get("fxRateStepOne").<String, String>chunk(10).reader(reader).processor(processor)
                .writer(writer).build();
    }

    @Bean(name = "fxRateBatchJob")
    public Job fxRateBatchJob(@Qualifier("fxRateStepOne") Step fxRateStepOne,
            @Qualifier("fxRateBatchListener") FXRateBatchListener listener) {
        return jobBuilderFactory.get("fxRateBatchJob").incrementer(new RunIdIncrementer()).listener(listener)
                .flow(fxRateStepOne).end().build();
    }

}
