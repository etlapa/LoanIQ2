package com.accenture.liq.percentages.beans;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
public class VlsFacSgShr {
    @JsonProperty("FST_CID_LENDER")
    private String fstCidLender;
    @JsonProperty("FST_PID_FACILITY")
    private String fstPidFacility;
    @JsonProperty("FST_AMT_GROSS")
    private String fstAmtGross;
    @JsonProperty("FST_IND_HOST_BANK")
    private String fstIndHostBank;
    @JsonProperty("FST_RID_LENDER_SG")
    private String servicingGroupId;

    @Override
    public String toString() {
        return ToStringBuilder.reflectionToString(this, ToStringStyle.SHORT_PREFIX_STYLE);
    }
}
