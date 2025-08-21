package com.accenture.liq.nacha.bootstrap;

import org.apache.commons.io.FilenameUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import com.accenture.liq.constants.Constants;

@Component
public class InterfaceConfiguration {
    private String outputFileNamePrefix;
    private String hostName;
    private int port;

    @Autowired
    private Constants constants;

    public String getOutputFileNamePrefix() {
        if (outputFileNamePrefix == null && constants.isPropertiesLoaded()) {
            outputFileNamePrefix = constants.OUTPUT_FOLDER
                    + FilenameUtils.removeExtension(constants.PROPERTY_TXT_EXPORT_FILE_PATH);
        }
        return outputFileNamePrefix;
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
