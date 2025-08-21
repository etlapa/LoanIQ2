package com.accenture.liq.pi.business.tasklet;

import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.invoke.MethodHandles;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.core.StepContribution;
import org.springframework.batch.core.scope.context.ChunkContext;
import org.springframework.batch.core.step.tasklet.Tasklet;
import org.springframework.batch.repeat.RepeatStatus;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.accenture.liq.constants.Constants;
import com.accenture.liq.pi.utils.PILogger;

@Component
public class CreateReportTasklet implements Tasklet, InitializingBean {

    private static final Logger LOGGER = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());

    @Autowired
    private PILogger piLogger;

    @Autowired
    private Constants constants;

    @Override
    public void afterPropertiesSet() throws Exception {
    }

    @Override
    public RepeatStatus execute(StepContribution contribution, ChunkContext chunkContext) throws Exception {

        LOGGER.debug("Creating report...");

        createReport();

        return RepeatStatus.FINISHED;
    }

    private void createReport() {
        if (piLogger.containSuccess()) {
            writeReport("\n--------------------------- SUCCESS ---------------------------\n");
            writeReport(piLogger.getSuccessAsString());
        }
        if (piLogger.containFailures()) {
            writeReport("\n--------------------------- FAILURES ---------------------------\n");
            writeReport(piLogger.getFailuresAsString());
        }
    }

    private void writeReport(String message) {
        String fileNameReport = constants.PROPERTY_TXT_EXPORT_FILE_PATH;
        String outputRootFolder = constants.OUTPUT_FOLDER;
        Path filePath = Paths.get(outputRootFolder, fileNameReport);
        try (OutputStream writer = new BufferedOutputStream(Files.newOutputStream(filePath, StandardOpenOption.CREATE,
                StandardOpenOption.APPEND, StandardOpenOption.WRITE))) {
            byte data[] = message.getBytes();
            writer.write(data, 0, data.length);
        } catch (IOException ioe) {
            LOGGER.error("Writing report failed. {}", ioe.getLocalizedMessage());
        }
        LOGGER.info("::PI inbound interface complete::");
    }

}
