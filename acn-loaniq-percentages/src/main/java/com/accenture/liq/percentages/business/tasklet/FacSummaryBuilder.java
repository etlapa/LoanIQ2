package com.accenture.liq.percentages.business.tasklets;

import static com.accenture.liq.constants.Constants.MATH_CONTEXT;
import static com.accenture.liq.constants.Constants.MAX_MINUTES;

import java.lang.invoke.MethodHandles;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.core.StepContribution;
import org.springframework.batch.core.scope.context.ChunkContext;
import org.springframework.batch.core.step.tasklet.Tasklet;
import org.springframework.batch.repeat.RepeatStatus;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.accenture.liq.percentages.beans.entities.FlatFileBaseData;
import com.accenture.liq.percentages.boostrap.InterfaceConfig;
import com.accenture.liq.percentages.repository.oracle.ReportRepository;

@Component
public class FacSummaryBuilder implements Tasklet, InitializingBean {
    private static final Logger LOGGER = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());

    private static final int HUNDRED_PERCENT = 100;

    private static final boolean ROUND_OFF_ENABLE = false;

    @Value("${app.batch.threads}")
    private int THREADS;

    @Autowired
    private ReportRepository reportRepository;

    @Autowired
    private InterfaceConfig interfaceConfig;

    @Override
    public void afterPropertiesSet() throws Exception {
    }

    @Override
    public RepeatStatus execute(StepContribution arg0, ChunkContext arg1) throws Exception {

        LOGGER.debug("Starting FacSummaryBuilder tasklet...");

        calculatePercentages();

        removeZeroPercentages();

        return RepeatStatus.FINISHED;
    }

    private void removeZeroPercentages() {
        reportRepository.removeZeroPercentages(interfaceConfig.getInterfaceId());
    }

    private void calculatePercentages() throws InterruptedException {
        calculatePercentagesNoRoundOff();

        ExecutorService executorService = Executors.newFixedThreadPool(THREADS);

        Iterable<FlatFileBaseData> facilities = reportRepository.getSumPerFacilities(interfaceConfig.getInterfaceId());
        facilities.forEach(facility -> executorService.execute(() -> {
            // Percentages are rounded off
            LOGGER.debug("calculatePercentages for facility: [{}]", facility);
            calculatePercentages(facility);
            addBorrowerRecord(facility);
        }));

        executorService.shutdown();
        executorService.awaitTermination(MAX_MINUTES, TimeUnit.MINUTES);

    }

    private void calculatePercentagesNoRoundOff() {
        if (!ROUND_OFF_ENABLE) {
            reportRepository.calculatePercentages(interfaceConfig.getInterfaceId());
        }
    }

    private void addBorrowerRecord(FlatFileBaseData facility) {
        String dealId = facility.getDealId();
        String facilityId = facility.getFacilityId();
        reportRepository.addBorrowerFacility(dealId, facilityId, interfaceConfig.getInterfaceId());
    }

    private void calculatePercentages(FlatFileBaseData facility) {
        if (ROUND_OFF_ENABLE) {
            String facilityId = facility.getFacilityId();
            BigDecimal total = facility.getAmount();

            List<FlatFileBaseData> lenders = reportRepository.getFacilitiesToCalculate(facilityId,
                    interfaceConfig.getInterfaceId());

            LOGGER.debug("getFacilitiesToCalculate with facilityId: [{}]", facilityId, lenders.size());

            lenders.forEach(lender -> {
                String lenderId = lender.getBwoeObrObligo();
                BigDecimal percentage = lender.getAmount().multiply(new BigDecimal(HUNDRED_PERCENT), MATH_CONTEXT)
                        .divide(total, MATH_CONTEXT);
                percentage = percentage.setScale(2, RoundingMode.HALF_DOWN);

                LOGGER.debug("calculatePercentage with total: [{}], facilityId: [{}], lenderId: [{}], percentage: [{}]",
                        total, facilityId, lenderId, percentage);

                reportRepository.calculatePercentage(facilityId, lenderId, percentage,
                        interfaceConfig.getInterfaceId());
            });
        }
    }
}
