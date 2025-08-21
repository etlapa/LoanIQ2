package com.accenture.loans.liq.db.beans.entities.oracle;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Embeddable;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import lombok.Data;

@Data
@Embeddable
public class VlsEnvironmentPk implements Serializable {
    /**
    * 
    */
    private static final long serialVersionUID = -4442546621206286955L;

    @Column(name = "ENV_NME_VAR_CLASS")
    private String envNmeVarClass;
    @Column(name = "ENV_NME_VAR_NAME")
    private String envNmeVarName;
    @Column(name = "ENV_TXT_VAR_VALUE")
    private String envTxtVarValue;
    @Column(name = "ENV_TXT_COMMENT")
    private String envTxtComment;

    @Override
    public String toString() {
        return ToStringBuilder.reflectionToString(this, ToStringStyle.SHORT_PREFIX_STYLE);
    }
}
