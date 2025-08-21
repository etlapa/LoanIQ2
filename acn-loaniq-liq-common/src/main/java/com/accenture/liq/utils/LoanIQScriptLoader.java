package com.accenture.liq.utils;

import java.io.IOException;
import java.io.InputStream;
import java.lang.invoke.MethodHandles;
import java.nio.charset.StandardCharsets;

import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.io.Resource;

import com.accenture.liq.enums.ScriptExtension;

public class LoanIQScriptLoader {
    private static final Logger LOGGER = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());

    private Resource[] mappingFiles;

    public Resource[] getMappingFiles() {
        return mappingFiles;
    }

    public void setMappingFiles(Resource[] mappingFiles) {
        this.mappingFiles = mappingFiles;
    }

    public String getSQLByName(String scriptName) {
        return getScriptByName(scriptName, ScriptExtension.SQL);
    }

    public String getScriptByName(String scriptName) {
        return getScriptByName(scriptName, ScriptExtension.XQ);
    }

    /**
     * Returns the script without any change
     * 
     * @param scriptName
     * @return
     */
    public String getScriptByName(String scriptName, ScriptExtension extension) {
        String script = null;
        if (!scriptName.contains("." + extension.getFileExtension())) {
            scriptName = scriptName.concat("." + extension.getFileExtension());
        }
        for (Resource resource : mappingFiles) {
            if (resource.getFilename().equals(scriptName)) {
                script = readContent(resource);
                break;
            }
        }
        return script;
    }

    /**
     * Returns a script with a string replacement equals to Class Formatter
     * behavior. For easy replacement use %s in the script and send a String
     * value as a parameter to replace it.
     * 
     * @param scriptName
     * @param strings
     * @return
     */
    public String getScriptByName(String scriptName, Object... strings) {
        String script = getScriptByName(scriptName);
        if (StringUtils.isNotBlank(script)) {
            script = script.replace("%Y", "{Y}");
            script = script.replace("%m", "{m}");
            script = script.replace("%d", "{d}");
            script = String.format(script, strings);
            script = script.replace("{Y}", "%Y");
            script = script.replace("{m}", "%m");
            script = script.replace("{d}", "%d");
        }
        return script;
    }

    private String readContent(Resource resource) {
        String content = null;
        try {
            InputStream inputStream = resource.getInputStream();
            content = IOUtils.toString(inputStream, StandardCharsets.UTF_8.name());
        } catch (IOException e) {
            LOGGER.error("Error trying to read [{}] content. [{}]", resource.getFilename(), e.getMessage());
        }
        return content;
    }

}
