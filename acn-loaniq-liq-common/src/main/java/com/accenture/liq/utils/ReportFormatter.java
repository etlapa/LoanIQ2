package com.accenture.liq.utils;

import java.lang.invoke.MethodHandles;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.List;

import org.apache.commons.beanutils.PropertyUtils;
import org.apache.commons.lang3.builder.StandardToStringStyle;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.accenture.liq.beans.data.annotations.FieldFormat;
import com.accenture.liq.beans.data.factory.FieldFactory;
import com.accenture.liq.beans.data.requirements.FieldType;
import com.accenture.liq.constants.Constants;

@Component
public class ReportFormatter {
    private static final Logger LOGGER = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());

    @Autowired
    private FieldFactory fieldFactory;

    @Autowired
    private Constants constants;

    public <T> void process(T outputBean) {
        List<Field> declaredFields = Arrays.asList(outputBean.getClass().getDeclaredFields());
        for (Field curDeclaredField : declaredFields) {
            if (isValid(curDeclaredField)) {
                updateValue(curDeclaredField, outputBean);
            }
        }
    }

    private boolean isValid(Field curDeclaredField) {
        return curDeclaredField.getAnnotation(FieldFormat.class) != null;
    }

    private <T> void updateValue(Field curDeclaredField, T outputBean) {
        FieldFormat annotation = curDeclaredField.getAnnotation(FieldFormat.class);
        FieldType fieldType = annotation.fieldType();
        double width = annotation.width();
        boolean setDefault = annotation.setDefault();
        String fieldName = curDeclaredField.getName();
        String fieldValue = null;
        try {
            fieldValue = (String) PropertyUtils.getSimpleProperty(outputBean, fieldName);
            String processedValue = fieldFactory.processData(fieldName, fieldValue, fieldType, width, setDefault);
            PropertyUtils.setSimpleProperty(outputBean, fieldName, processedValue);
        } catch (IllegalAccessException | InvocationTargetException | NoSuchMethodException | NumberFormatException e) {
            LOGGER.error("Error trying to set field [{}] with value [{}] type of [{}] and width [{}]. [{}]", fieldName,
                    fieldValue, fieldType, width, e.getMessage());
        }
    }

    public String toPlainRow(Object object) {
        StandardToStringStyle style = new StandardToStringStyle();
        style.setFieldSeparator(constants.DELIMITER);
        style.setContentStart("");
        style.setContentEnd("");
        style.setUseClassName(false);
        style.setUseIdentityHashCode(false);
        style.setUseFieldNames(false);
        style.setUseShortClassName(false);
        String output = ToStringBuilder.reflectionToString(object, style);
        return output;
    }

}
