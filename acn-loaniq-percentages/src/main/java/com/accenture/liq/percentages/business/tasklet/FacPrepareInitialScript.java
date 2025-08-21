package com.accenture.liq.percentages.business.tasklets;

import static com.accenture.liq.constants.Constants.MAX_MINUTES;

import java.lang.invoke.MethodHandles;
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

/**
 * 
 * @author BBVA
 */
@Component
public class FacPrepareInitialScript implements Tasklet, InitializingBean {
    private static final Logger LOGGER = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());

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
        LOGGER.debug("Loading initial script...");
        insertInitialData();
        return RepeatStatus.FINISHED;
    }

    private void insertInitialData() throws InterruptedException {
        reportRepository.addCommitmentShare(interfaceConfig.getInterfaceId());
        reportRepository.addCommitmentShareTerminated(interfaceConfig.getInterfaceId());
        reportRepository.addSellerParticipants(interfaceConfig.getInterfaceId());
        reportRepository.subtractSellers(interfaceConfig.getInterfaceId());
        reportRepository.addSellerParticipantsTerminated(interfaceConfig.getInterfaceId());
        reportRepository.subtractSellersTerminated(interfaceConfig.getInterfaceId());
        reportRepository.addBuyerParticipants(interfaceConfig.getInterfaceId());
        reportRepository.subtractBuyers(interfaceConfig.getInterfaceId());
        reportRepository.addBuyerParticipantsTerminated(interfaceConfig.getInterfaceId());
        reportRepository.subtractBuyersTerminated(interfaceConfig.getInterfaceId());
        reportRepository.calculateAmounts(interfaceConfig.getInterfaceId());
        removeUnnecesaryData();
    }

    private void removeUnnecesaryData() throws InterruptedException {
        reportRepository.removeUnnecesaryData(interfaceConfig.getInterfaceId());
        ExecutorService executorService = Executors.newFixedThreadPool(THREADS);
        Iterable<FlatFileBaseData> facilitiesToRemove = reportRepository
                .getFacilitiesToRemove(interfaceConfig.getInterfaceId());

        facilitiesToRemove.forEach(facility -> executorService.execute(() -> {
            String facilityId = facility.getFacilityId();
            String lender = facility.getBwoeObrObligo();
            reportRepository.removeFacilities(facilityId, lender, interfaceConfig.getInterfaceId());
            LOGGER.debug("Negative facility REMOVED!: [{}]", facility);
        }));

        executorService.shutdown();
        executorService.awaitTermination(MAX_MINUTES, TimeUnit.MINUTES);
    }
}
