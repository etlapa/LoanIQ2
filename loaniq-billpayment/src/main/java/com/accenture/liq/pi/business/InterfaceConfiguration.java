package com.accenture.liq.pi.business;

import org.apache.commons.io.FilenameUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import com.accenture.liq.constants.Constants;

@Component
public class InterfaceConfiguration {
    private String inputRootFolder;
    private String inputFileName;
    private String outputRootFolder;
    private String outputFileName;
    private String hostName;
    private int port;

    @Autowired
    private Constants constants;

    public String getInputRootFolder() {
        if (inputRootFolder == null && constants.isPropertiesLoaded()) {
            inputRootFolder = constants.INPUT_FOLDER;
        }
        return inputRootFolder;
    }

    public String getInputFileName() {
        if (inputFileName == null && constants.isPropertiesLoaded()) {
        	inputFileName = constants.PROPERTY_XML_SOURCE_FILE_PATH;
        }
        return inputFileName;
    }
    
    public String getOutputRootFolder() {
        if (outputRootFolder == null && constants.isPropertiesLoaded()) {
        	outputRootFolder = constants.OUTPUT_FOLDER;
        }
        return outputRootFolder;
    }
    
    public String getOutputFileName() {
        if (outputFileName == null && constants.isPropertiesLoaded()) {
        	outputFileName = FilenameUtils.removeExtension(constants.PROPERTY_TXT_EXPORT_FILE_PATH);
        }
        return outputFileName;
    }
    
    public String getHostName() {
        if (constants.isPropertiesLoaded()) {
            hostName = constants.HOST_NAME;
        }
        return hostName;
    }

    public int getPort() {
        if (constants.isPropertiesLoaded()) {
            port = constants.PORT_NUMBER;
        }
        return port;
    }

}
