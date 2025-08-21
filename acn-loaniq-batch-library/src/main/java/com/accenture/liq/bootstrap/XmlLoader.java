package com.accenture.liq.bootstrap;

import java.io.IOException;
import java.lang.invoke.MethodHandles;
import java.nio.file.Path;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import javax.xml.xpath.XPathExpressionException;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.JobExecution;
import org.springframework.batch.core.JobParameter;
import org.springframework.batch.core.JobParameters;
import org.springframework.batch.core.JobParametersInvalidException;
import org.springframework.batch.core.configuration.annotation.EnableBatchProcessing;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.batch.core.repository.JobExecutionAlreadyRunningException;
import org.springframework.batch.core.repository.JobInstanceAlreadyCompleteException;
import org.springframework.batch.core.repository.JobRestartException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.ApplicationListener;
import org.springframework.context.event.ContextRefreshedEvent;
import org.springframework.stereotype.Component;

import com.accenture.liq.constants.Constants;
import com.accenture.liq.steps.SetupBatchBean;
import com.accenture.liq.utils.LoanIQScriptLoader;
import com.accenture.liq.utils.LoanIQService;

@Component
@EnableBatchProcessing
public class XmlLoader implements ApplicationListener<ContextRefreshedEvent> {
    private static final Logger LOGGER = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());

    @Autowired
    private LoanIQService loanIqService;
    @Autowired
    private SetupBatchBean setupBatchBean;
    @Autowired
    private Constants constants;
    @Autowired
    private LoanIQScriptLoader loanIQScriptLoader;
    private final Job job;
    private final JobLauncher jobLauncher;

    @Autowired
    XmlLoader(@Qualifier("processJob") Job job, JobLauncher jobLauncher) {
        this.job = job;
        this.jobLauncher = jobLauncher;
    }

    @Override
    public void onApplicationEvent(ContextRefreshedEvent arg0) {
        LOGGER.info("XML Loading started...");
        if (isAllSetup()) {
            startProcess();
        } else if (constants.isPropertiesLoaded()) {
            LOGGER.error("Something is wrong with properties");
        } else {
            LOGGER.error("Something is wrong with setupBatchBean");
        }
    }

    private void startProcess() {
        String scriptName = setupBatchBean.getInitialScript();
        if (scriptName == null) {
            launchJob();
        } else {
            String xqRequest = loanIQScriptLoader.getScriptByName(scriptName);
            if (StringUtils.isNotBlank(xqRequest)) {
                launchWithXQuery(xqRequest);
            } else {
                LOGGER.error("Invalid xq file [{}]!!!", scriptName);
            }
        }
    }

    private void launchWithXQuery(String xqRequest) {
        try {
            LOGGER.debug("Calling script: [{}]", xqRequest);
            LOGGER.info("Beans loaded succesfully");
            Path result = loanIqService.call(xqRequest);
            if (result != null) {
                launchJob();
            }
        } catch (XPathExpressionException | IOException e) {
            LOGGER.error("An error occur trying to call VLSAccrual script. [{}]", e.getMessage());
        }
    }

    private boolean isAllSetup() {
        return setupBatchBean.isValid() && constants.isPropertiesLoaded();
    }

    private void launchJob() {
        LOGGER.info("Starting processJob...");
        JobExecution jobExecution;
        try {
            jobExecution = jobLauncher.run(job, newExecution());
            jobExecution.stop();
            LOGGER.info("Stopping processJob...");
        } catch (JobExecutionAlreadyRunningException | JobRestartException | JobInstanceAlreadyCompleteException
                | JobParametersInvalidException e) {
            LOGGER.error("An error occur trying to start a job. [{}]", e.getMessage());
        }
    }

    private JobParameters newExecution() {
        Map<String, JobParameter> parameters = new HashMap<>();
        JobParameter parameter = new JobParameter(new Date());
        parameters.put("currentTime", parameter);
        return new JobParameters(parameters);
    }

}
