package com.accenture.liq.parallel;

import java.lang.invoke.MethodHandles;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.core.configuration.annotation.StepScope;
import org.springframework.batch.item.support.AbstractItemStreamItemWriter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.accenture.liq.utils.ReportFormatter;

@Component
@StepScope
public class WriterToFile<U> extends AbstractItemStreamItemWriter<U> {
    private static final Logger LOGGER = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());

    @Autowired
    private ReportFormatter reportFormatter;

    @Autowired
    private WriterSingleton writer;

    private String output = "";

    @Override
    public void write(List<? extends U> items) throws Exception {
        output = "";
        items.forEach(item -> {
            LOGGER.debug("Adding item: [{}]", item);
            output += reportFormatter.toPlainRow(item);
            output += "\n";// ready for a new line
        });
        if (StringUtils.isNotBlank(output)) {
            writer.addToReport(output);
        }
    }
}
