package com.accenture.liq.percentages.boostrap;

import java.lang.reflect.Field;

import javax.persistence.EntityManagerFactory;

import org.springframework.batch.core.ExitStatus;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.configuration.annotation.JobBuilderFactory;
import org.springframework.batch.core.configuration.annotation.StepBuilderFactory;
import org.springframework.batch.core.launch.support.RunIdIncrementer;
import org.springframework.batch.core.step.tasklet.Tasklet;
import org.springframework.batch.item.ItemReader;
import org.springframework.batch.item.ItemWriter;
import org.springframework.batch.item.database.JpaPagingItemReader;
import org.springframework.batch.item.file.FlatFileItemWriter;
import org.springframework.batch.item.file.transform.BeanWrapperFieldExtractor;
import org.springframework.batch.item.file.transform.DelimitedLineAggregator;
import org.springframework.batch.item.file.transform.FieldExtractor;
import org.springframework.batch.item.file.transform.LineAggregator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.FileSystemResource;

import com.accenture.liq.constants.Constants;
import com.accenture.liq.percentages.beans.FacVlsSummaryEntityBean;
import com.accenture.liq.percentages.beans.FacVlsTxtOutputBean;
import com.accenture.liq.percentages.business.tasklets.FacPrepareInitialScript;
import com.accenture.liq.percentages.business.tasklets.FacSummaryBuilder;
import com.accenture.liq.percentages.business.tasklets.RemoveTmpBaseDataTasklet;
import com.accenture.liq.percentages.listener.FacJobCompletionNotificationListener;

@Configuration
public class FacBatchConfiguration {

    @Value("${app.batch.chunkSize}")
    private int CHUNK_SIZE;
    @Value("${app.batch.partitions}")
    private int PARTITIONS;
    @Value("${app.batch.threads}")
    private int THREADS;

    @Autowired
    private Constants constants;

    @Autowired
    private JobBuilderFactory jobBuilderFactory;

    @Autowired
    private StepBuilderFactory stepBuilderFactory;

    @Autowired
    private EntityManagerFactory entityManagerFactory;

    @Autowired
    private FacSummaryBuilder facSummaryBuilder;

    /**
     * This tasklet is created on each child project (ComplementaryDataTasklet)
     */
    @Autowired
    private Tasklet complementaryDataTasklet;

    @Autowired
    private RemoveTmpBaseDataTasklet temporaryDataTasklet;

    @Autowired
    private FacPrepareInitialScript facPrepareInitialScript;

    @Bean
    public Job percentagesJob(FacJobCompletionNotificationListener listener) {
        return jobBuilderFactory.get("percentagesJob").incrementer(new RunIdIncrementer()).listener(listener)
                .start(removeTemporaryData()).next(facInitial()).on(ExitStatus.FAILED.getExitCode()).stop()
                .on(ExitStatus.COMPLETED.getExitCode()).to(facStep2()).next(facStep3()).build().build();
    }

    public Step removeTemporaryData() {
        return stepBuilderFactory.get("removeTemporaryData").tasklet(temporaryDataTasklet).build();
    }

    @Bean
    public Step facInitial() {
        return stepBuilderFactory.get("facInitial").tasklet(facPrepareInitialScript).build();
    }

    /**
     * Calculate the percentages for the report
     * 
     * @return
     */
    @Bean
    public Step facStep2() {
        return stepBuilderFactory.get("facStep2").tasklet(facSummaryBuilder).build();
    }

    @Bean
    public Step facStep3() {
        return stepBuilderFactory.get("facStep3").tasklet(complementaryDataTasklet).build();
    }

    @Bean(destroyMethod = "")
    public ItemReader<FacVlsSummaryEntityBean> facReaderDB() {
        final JpaPagingItemReader<FacVlsSummaryEntityBean> reader = new JpaPagingItemReader<>();

        String query = "FROM FacVlsSummaryEntityBean";

        reader.setEntityManagerFactory(entityManagerFactory);
        reader.setQueryString(query);

        return reader;
    }

    /**
     * Writer (where to store the output data)
     * 
     * @return
     */
    @Bean
    public ItemWriter<FacVlsTxtOutputBean> facWriterTxt() {
        FlatFileItemWriter<FacVlsTxtOutputBean> txtFileWriter = new FlatFileItemWriter<>();

        StringBuilder sb = new StringBuilder();
        sb.append(constants.OUTPUT_FOLDER);
        sb.append(constants.PROPERTY_TXT_EXPORT_FILE_PATH);
        txtFileWriter.setResource(new FileSystemResource(sb.toString()));

        LineAggregator<FacVlsTxtOutputBean> lineAggregator = createLineAggregator();
        txtFileWriter.setLineAggregator(lineAggregator);

        return txtFileWriter;
    }

    private LineAggregator<FacVlsTxtOutputBean> createLineAggregator() {
        DelimitedLineAggregator<FacVlsTxtOutputBean> lineAggregator = new DelimitedLineAggregator<>();
        lineAggregator.setDelimiter(constants.DELIMITER);

        FieldExtractor<FacVlsTxtOutputBean> fieldExtractor = createFieldExtractor();
        lineAggregator.setFieldExtractor(fieldExtractor);

        return lineAggregator;
    }

    private FieldExtractor<FacVlsTxtOutputBean> createFieldExtractor() {
        BeanWrapperFieldExtractor<FacVlsTxtOutputBean> extractor = new BeanWrapperFieldExtractor<>();

        Field[] fields = FacVlsTxtOutputBean.class.getDeclaredFields();
        String[] fieldNames = new String[fields.length];
        for (int i = 0; i < fields.length; i++) {
            fieldNames[i] = fields[i].getName();
        }

        extractor.setNames(fieldNames);

        return extractor;
    }
}
