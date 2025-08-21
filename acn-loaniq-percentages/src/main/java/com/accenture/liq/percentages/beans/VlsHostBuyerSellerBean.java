package com.accenture.liq.percentages.beans;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
public class VlsHostBuyerSellerBean {

    @JsonProperty("FPS_CID")
    private String fpsCid;
    @JsonProperty("FPS_AMT_BOOKING")
    private String fpsAmtBooking;

    @Override
    public String toString() {
        return ToStringBuilder.reflectionToString(this, ToStringStyle.SHORT_PREFIX_STYLE);
    }
}
