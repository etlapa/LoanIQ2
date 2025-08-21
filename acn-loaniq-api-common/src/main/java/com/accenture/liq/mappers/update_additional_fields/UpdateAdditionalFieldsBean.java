package com.accenture.liq.mappers.update_additional_fields;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement;

import lombok.Data;

@Data
@JacksonXmlRootElement(localName = "UpdateAdditionalFields")
public class UpdateAdditionalFieldsBean {
    @JacksonXmlProperty(isAttribute = true)
    private String version;
    @JacksonXmlProperty(isAttribute = true)
    private String ownerId;
    @JacksonXmlProperty(isAttribute = true)
    private String ownerType;
    @JacksonXmlProperty(isAttribute = true)
    private String reviewIndicator;
    @JacksonXmlProperty(localName = "AdditionalField")
    private List<AdditionalFieldBean> additionalFields = new ArrayList<>();

    public UpdateAdditionalFieldsBean() {
        this.version = "1.0";
        this.reviewIndicator = "N";
    }

    @Override
    public String toString() {
        return ToStringBuilder.reflectionToString(this, ToStringStyle.SHORT_PREFIX_STYLE);
    }
}
