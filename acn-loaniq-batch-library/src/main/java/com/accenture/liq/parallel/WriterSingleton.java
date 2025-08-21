package com.accenture.liq.parallel;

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
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.accenture.liq.constants.Constants;

@Component
public class WriterSingleton {
    private static final Logger LOGGER = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());

    @Autowired
    private Constants constants;

    public void addToReport(String row) {
        StringBuilder sb = new StringBuilder();
        sb.append(constants.OUTPUT_FOLDER);
        sb.append(constants.PROPERTY_TXT_EXPORT_FILE_PATH);

        Path filePath = Paths.get(sb.toString());

        LOGGER.debug("WriterSingleton.addToReport...");

        try (OutputStream writer = new BufferedOutputStream(Files.newOutputStream(filePath, StandardOpenOption.CREATE,
                StandardOpenOption.APPEND, StandardOpenOption.APPEND))) {
            writer.write(row.getBytes(), 0, row.getBytes().length);
            LOGGER.debug("WriterSingleton.addToReport completed!");
        } catch (IOException ioe) {
            LOGGER.debug("Writing temporary file failed. See log for details.", ioe.getLocalizedMessage());
        }

    }
}
