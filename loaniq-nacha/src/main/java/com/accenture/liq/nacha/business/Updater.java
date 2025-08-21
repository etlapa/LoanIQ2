package com.accenture.liq.nacha.business;

import static com.accenture.liq.constants.Constants.MAX_MINUTES;

import java.lang.invoke.MethodHandles;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.accenture.liq.nacha.enums.AccountType;
import com.accenture.liq.nacha.format.NachaEntryDetailRecord;
import com.accenture.liq.nacha.repository.AchRepository;
import com.accenture.liq.nacha.repository.DdaRepository;
import com.accenture.loans.liq.db.beans.entities.oracle.VlsAchOut;
import com.accenture.loans.liq.db.beans.entities.oracle.VlsDdaOut;

@Component
public class Updater {

    private static final Logger LOGGER = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());
    private static final String STATUS_DELV = "DELV";

    @Autowired
    private AchRepository achRepository;
    @Autowired
    private DdaRepository ddaRepository;

    @Value("${app.batch.threads}")
    private int API_THREADS;

    public void updateStatus(Map<String, List<NachaEntryDetailRecord>> requestedData) {
        try {
            runThreads(requestedData);
        }
        catch (InterruptedException e) {
            LOGGER.error("Error was found trying to update VLS_ACH_OUT and VLS_DDA_OUT");
        }
    }

    private void runThreads(Map<String, List<NachaEntryDetailRecord>> requestedData) throws InterruptedException {
        ExecutorService executorService = Executors.newFixedThreadPool(API_THREADS);

        for (Map.Entry<String, List<NachaEntryDetailRecord>> entry : requestedData.entrySet()) {
            List<NachaEntryDetailRecord> list = entry.getValue();
            list.forEach(record -> executorService.execute(() -> updateStatus(record)));
        }

        executorService.shutdown();
        executorService.awaitTermination(MAX_MINUTES * 10, TimeUnit.MINUTES);
    }

    private void updateStatus(NachaEntryDetailRecord record)throws RuntimeException {
        if (record.getType().equals(AccountType.ACH)) {
            String id = record.getId();
            VlsAchOut row = achRepository.findById(id).orElseThrow(() -> new RuntimeException("Could not get it."));
            row.setAchCdeQueueStat(STATUS_DELV);
            LOGGER.debug("Updating Ach with ID: [{}]", id);
            achRepository.save(row);
        }
        else if (record.getType().equals(AccountType.DDA)) {
            String id = record.getId();
            VlsDdaOut row = ddaRepository.findById(id).orElseThrow(() -> new RuntimeException("Could not get it."));
            row.setDdaCdeQueueStat(STATUS_DELV);
            LOGGER.debug("Updating Dda with ID: [{}]", id);
            ddaRepository.save(row);
        }
    }

}
