package com.accenture.liq.percentages.beans;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import lombok.Data;

@Data
@XmlRootElement(name = "FST_GROUP")
@XmlAccessorType(XmlAccessType.FIELD)
public class FacVlsXmlInputBean {
    @XmlElement(name = "FST_CID_LENDER")
    private String fstCidLender;
    @XmlElement(name = "FST_PID_FACILITY")
    private String fstPidFacility;
    @XmlElement(name = "FST_AMT_GROSS")
    private String fstAmtGross;
    @XmlElement(name = "FST_IND_HOST_BANK")
    private String fstIndHostBank;
    @XmlElement(name = "FST_RID_LENDER_SG")
    private String servicingGroupId;

    @Override
    public String toString() {
        return ToStringBuilder.reflectionToString(this, ToStringStyle.SHORT_PREFIX_STYLE);
    }
}
