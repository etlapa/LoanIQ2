package com.accenture.liq.percentages.beans;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import com.accenture.liq.beans.data.annotations.FieldFormat;
import com.accenture.liq.beans.data.requirements.FieldType;

import lombok.Data;

@Data
public class FacVlsTxtOutputBean {

    @FieldFormat(fieldType = FieldType.CHARACTER, width = 8)
    private String lender;
    @FieldFormat(fieldType = FieldType.CHARACTER, width = 8)
    private String facility;
    @FieldFormat(fieldType = FieldType.NUMERIC, width = 12.3)
    private String amount;
    @FieldFormat(fieldType = FieldType.NUMERIC, width = 12.3)
    private String percentage;
    @FieldFormat(fieldType = FieldType.CHARACTER, width = 1)
    private String hostBank;
    @FieldFormat(fieldType = FieldType.CHARACTER, width = 8)
    private String servicingGroupId;

    @Override
    public String toString() {
        return ToStringBuilder.reflectionToString(this, ToStringStyle.SHORT_PREFIX_STYLE);
    }
}
