package com.accenture.liq.beans.data.factory;

import java.lang.invoke.MethodHandles;
import java.time.format.DateTimeParseException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import com.accenture.liq.beans.data.requirements.FieldType;

@Component
public class FieldFactory {
    private static final Logger LOGGER = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());

    public String processData(String fieldName, String fieldValue, FieldType fieldType, double size,
            boolean setDefault) {
        return processData(fieldName, fieldValue, fieldType, String.valueOf(size), setDefault);
    }

    public String processData(String fieldName, String fieldValue, FieldType fieldType, String size,
            boolean setDefault) {
        String processFieldValue = null;
        switch (fieldType) {
            case DATE:
                try {
                    processFieldValue = new FieldDateDataType().process(fieldValue, size, setDefault);
                } catch (DateTimeParseException e) {
                    LOGGER.warn(
                            "An error occured trying to cast [{}] with value [{}] to date: fieldValue [{}], size [{}]. Error: [{}]",
                            fieldName, fieldValue, fieldType, size, e.getMessage());
                }
                break;
            case NUMERIC:
                processFieldValue = new FieldNumericDataType().process(fieldValue, size);
                break;
            default:// CHARACTER
                processFieldValue = new FieldCharacterDataType().process(fieldValue, size);
                break;
        }
        return processFieldValue;
    }

}
