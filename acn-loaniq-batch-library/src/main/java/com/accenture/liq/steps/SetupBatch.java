package com.accenture.liq.steps;

import org.springframework.batch.item.ItemProcessor;

import com.accenture.liq.config.BatchConfiguration;
import com.accenture.liq.steps.SetupBatchBean;

public interface SetupBatch<T, U> {

    SetupBatchBean setupBatchBean();

    BatchConfiguration<T, U> batchConfiguration();

    /**
     * The processor (what to do with the data)
     * 
     * @return
     */
    ItemProcessor<T, U> processor();
}
