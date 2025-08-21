package com.accenture.liq.constants;

import java.math.MathContext;
import java.time.format.DateTimeFormatter;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Constants {
    public static final String ROOT_PACKAGE = "com.accenture.liq";

    /**
     * Max min per thread execution
     */
    public static final long MAX_MINUTES = 3;

    /**
     * , RoundingMode.HALF_EVEN
     */
    public static final MathContext MATH_CONTEXT = new MathContext(10);

    public final String HOST_NAME;
    public final Integer PORT_NUMBER;

    public final String INPUT_FOLDER;
    public final String OUTPUT_FOLDER;
    public final String PROPERTY_XML_SOURCE_FILE_PATH;
    public final String PROPERTY_TXT_EXPORT_FILE_PATH;
    /**
     * Just an alias from PROPERTY_XML_SOURCE_FILE_PATH
     */
    public final String SOURCE_FILE_PATH;

    public final String DELIMITER;

    public final DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("N");

    public Constants(@Value("${loan.iq.hostname}") String hostName, @Value("${loan.iq.portnumber}") Integer portNumber,
            @Value("${loan.iq.source.input.file:}") String fileSource,
            @Value("${loan.iq.source.output.file}") String fileExport,
            @Value("${loan.iq.source.input.folder:}") String inputFolder,
            @Value("${loan.iq.source.output.folder}") String outputFolder,
            @Value("${loan.iq.report.delimiter}") String delimiter) {
        HOST_NAME = hostName;
        PORT_NUMBER = portNumber;

        PROPERTY_XML_SOURCE_FILE_PATH = fileSource;
        SOURCE_FILE_PATH = PROPERTY_XML_SOURCE_FILE_PATH;
        PROPERTY_TXT_EXPORT_FILE_PATH = fileExport;
        INPUT_FOLDER = inputFolder;
        OUTPUT_FOLDER = outputFolder;

        DELIMITER = delimiter;
    }

    public boolean isPropertiesLoaded() {
        return StringUtils.isNotBlank(HOST_NAME) && PORT_NUMBER != null;
    }
}
