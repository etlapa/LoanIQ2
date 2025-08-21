package com.accenture.liq.steps;

import javax.xml.bind.annotation.XmlRootElement;

import org.apache.commons.lang3.StringUtils;

import lombok.Getter;

@Getter
public class SetupBatchBean {

    private String initialScript;
    private Class<?> inputClass;
    private Class<?> outputClass;
    private boolean validateScript = true;
    private final Long tmpFolderName;

    public SetupBatchBean(String initialScript, Class<?> inputOutputClass) {
        this(initialScript, inputOutputClass, inputOutputClass);
    }

    public SetupBatchBean(String initialScript, Class<?> inputClass, Class<?> outputClass) {
        this.initialScript = initialScript;
        this.inputClass = inputClass;
        this.outputClass = outputClass;
        this.tmpFolderName = System.nanoTime();
    }

    public SetupBatchBean(Class<?> inputClass, Class<?> outputClass) {
        this.inputClass = inputClass;
        this.outputClass = outputClass;
        this.validateScript = false;
        this.tmpFolderName = System.nanoTime();
    }

    public String getRootNodeName() {
        String rootElement = null;
        if (isCustomRoot()) {
            rootElement = readRootName();
        }
        if (StringUtils.isBlank(rootElement)) {
            rootElement = getInputClass().getSimpleName();
        }
        return rootElement;
    }

    private String readRootName() {
        String rootName = null;
        XmlRootElement annotation = getInputClass().getAnnotation(XmlRootElement.class);
        rootName = annotation.name();
        return rootName;
    }

    private boolean isCustomRoot() {
        return getInputClass().getAnnotation(XmlRootElement.class) != null;
    }

    public boolean isValid() {
        return inputClass != null && outputClass != null
                && (!validateScript || (validateScript && StringUtils.isNotBlank(initialScript)));
    }
}
