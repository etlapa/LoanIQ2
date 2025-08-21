package com.accenture.liq.mappers.update_additional_fields;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement;

import lombok.Data;

@Data
@JacksonXmlRootElement(localName = "AdditionalField")
public class AdditionalFieldBean {
    @JacksonXmlProperty(isAttribute = true)
    private String version;
    @JacksonXmlProperty(isAttribute = true)
    private String fieldType;
    @JacksonXmlProperty(isAttribute = true)
    private String fieldValue;
    @JacksonXmlProperty(isAttribute = true)
    private String deleteIndicator;

    public AdditionalFieldBean() {
        this.version = "1.0";
        this.deleteIndicator = "N";
    }

    @Override
    public String toString() {
        return ToStringBuilder.reflectionToString(this, ToStringStyle.SHORT_PREFIX_STYLE);
    }
}
