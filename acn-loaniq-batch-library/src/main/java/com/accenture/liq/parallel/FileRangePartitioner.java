package com.accenture.liq.parallel;

import java.io.File;
import java.lang.invoke.MethodHandles;
import java.util.HashMap;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.core.partition.support.Partitioner;
import org.springframework.batch.item.ExecutionContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.accenture.liq.constants.Constants;
import com.accenture.liq.steps.SetupBatchBean;

@Component
public class FileRangePartitioner implements Partitioner {
    private static final Logger LOGGER = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());

    @Autowired
    private Constants constans;
    @Autowired
    private SetupBatchBean setupBatchBean;

    @Override
    public Map<String, ExecutionContext> partition(int gridSize) {
        Map<String, ExecutionContext> partitionMap = new HashMap<String, ExecutionContext>();
        File dir = new File(constans.INPUT_FOLDER + setupBatchBean.getTmpFolderName());
        File[] files = dir.listFiles();
        if (files != null) {
            for (int i = 0; i < files.length; i++) {
                ExecutionContext context = new ExecutionContext();
                context.putString("fileResource", files[i].toString());
                context.putString("name", "partition-" + i);
                partitionMap.put(files[i].getName(), context);
                LOGGER.debug("ExecutionContext created: [{}]", context);
            }
        }
        return partitionMap;
    }
}
