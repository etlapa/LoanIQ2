package com.accenture.liq.config;

import java.lang.invoke.MethodHandles;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.core.ExitStatus;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.configuration.annotation.JobBuilderFactory;
import org.springframework.batch.core.configuration.annotation.StepBuilderFactory;
import org.springframework.batch.core.configuration.annotation.StepScope;
import org.springframework.batch.core.launch.support.RunIdIncrementer;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.batch.item.ItemReader;
import org.springframework.batch.item.ItemStreamReader;
import org.springframework.batch.item.support.AbstractItemStreamItemWriter;
import org.springframework.batch.item.xml.StaxEventItemReader;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.FileSystemResource;
import org.springframework.oxm.jaxb.Jaxb2Marshaller;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;

import com.accenture.liq.listener.JobCompletionNotificationListener;
import com.accenture.liq.parallel.FileRangePartitioner;
import com.accenture.liq.parallel.SplitSourceTasklet;
import com.accenture.liq.steps.SetupBatchBean;

@Configuration
public class BatchConfiguration<T, U> {
    private static final Logger LOGGER = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());

    @Value("${app.batch.chunkSize}")
    private int CHUNK_SIZE;
    @Value("${app.batch.partitions}")
    private int PARTITIONS;
    @Value("${app.batch.threads}")
    private int THREADS;

    @Autowired
    private JobBuilderFactory jobBuilderFactory;
    @Autowired
    private StepBuilderFactory stepBuilderFactory;
    @Autowired
    private SetupBatchBean setupBatchBean;
    @Autowired
    private ItemProcessor<T, U> itemProcessor;
    @Autowired
    private ItemReader<T> reader;

    @Autowired
    private SplitSourceTasklet<T> splitSourceTasklet;
    @Autowired
    private FileRangePartitioner partitioner;
    @Autowired
    private ThreadPoolTaskExecutor taskExecutor;

    @Autowired
    private AbstractItemStreamItemWriter<U> writeToFile;

    @Bean
    public Job processJob(JobCompletionNotificationListener listener) {
        return jobBuilderFactory.get("processJob").incrementer(new RunIdIncrementer()).listener(listener)
                .start(splitSource()).on(ExitStatus.FAILED.getExitCode()).stop().on(ExitStatus.COMPLETED.getExitCode())
                .to(masterStep()).build().build();
    }

    private Step splitSource() {
        return stepBuilderFactory.get("splitSource").tasklet(splitSourceTasklet).build();
    }

    private Step masterStep() {
        return stepBuilderFactory.get("masterStep").partitioner("partitionedStep", partitioner).step(partitionedStep())
                .gridSize(PARTITIONS).taskExecutor(taskExecutor).build();
    }

    @Bean
    public Step partitionedStep() {
        return stepBuilderFactory.get("partitionedStep").<T, U>chunk(CHUNK_SIZE).reader(reader).processor(itemProcessor)
                .writer(writeToFile).build();
    }

    @Bean
    protected ThreadPoolTaskExecutor taskExecutor() {
        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
        executor.setCorePoolSize(THREADS);
        executor.setThreadNamePrefix("taskExecutorThread");
        return executor;
    }

    /**
     * The reader (where the data comes from)
     * 
     * @return
     */
    @Bean
    @StepScope
    public ItemStreamReader<T> reader(@Value("#{stepExecutionContext[fileResource]}") String fileResource) {
        StaxEventItemReader<T> xmlFileReader = new StaxEventItemReader<>();
        FileSystemResource fileSystemResource = new FileSystemResource(fileResource);
        xmlFileReader.setResource(fileSystemResource);
        String rootNode = setupBatchBean.getRootNodeName();
        LOGGER.info("Reading XML with root node name: [{}]", rootNode);
        xmlFileReader.setFragmentRootElementName(rootNode);
        Jaxb2Marshaller studentMarshaller = new Jaxb2Marshaller();
        studentMarshaller.setClassesToBeBound(setupBatchBean.getInputClass());
        xmlFileReader.setUnmarshaller(studentMarshaller);
        return xmlFileReader;
    }
}
