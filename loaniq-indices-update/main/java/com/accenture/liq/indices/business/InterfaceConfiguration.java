package com.accenture.liq.indices.business;

import org.apache.commons.io.FilenameUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.accenture.liq.constants.Constants;

@Component
public class InterfaceConfiguration {
    private String inputFilePath;
    private String outputFileNamePrefix;

    @Autowired
    private Constants constants;

    public String getInputFilePath() {
        if (inputFilePath == null) {
            inputFilePath = constants.INPUT_FOLDER + constants.PROPERTY_XML_SOURCE_FILE_PATH;
        }
        return inputFilePath;
    }

    public String getOutputFileNamePrefix() {
        if (outputFileNamePrefix == null) {
            outputFileNamePrefix = constants.OUTPUT_FOLDER
                    + FilenameUtils.removeExtension(constants.PROPERTY_TXT_EXPORT_FILE_PATH);
        }
        return outputFileNamePrefix;
    }
}
