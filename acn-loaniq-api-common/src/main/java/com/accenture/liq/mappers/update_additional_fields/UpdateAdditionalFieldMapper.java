package com.accenture.liq.mappers.update_additional_fields;

import java.util.List;

import org.apache.commons.lang3.StringUtils;

import com.accenture.liq.mappers.LiqXmlMapper;
import com.accenture.liq.mappers.enums.LiqDtdEnum;

public class UpdateAdditionalFieldMapper extends LiqXmlMapper<UpdateAdditionalFieldsBean> {

    private static final long serialVersionUID = -4189590600960932773L;

    public UpdateAdditionalFieldMapper() {
        super(new UpdateAdditionalFieldsBean(), LiqDtdEnum.UPDATE_ADDITIONAL_FIELDS);
    }

    public String buildQuery(String ownerId, String ownerType, List<AdditionalFieldBean> additionalBean) {
        String query = null;

        this.getLiqXmlRequest().setOwnerId(ownerId);
        this.getLiqXmlRequest().setOwnerType(ownerType);
        this.getLiqXmlRequest().setAdditionalFields(additionalBean);
        query = this.writeValueAsString();

        return query;
    }

    @Override
    public boolean isValid() {
        return StringUtils.isNotBlank(this.getLiqXmlRequest().getOwnerId())
                && StringUtils.isNotBlank(this.getLiqXmlRequest().getOwnerType())
                && this.getLiqXmlRequest().getAdditionalFields() != null
                && !this.getLiqXmlRequest().getAdditionalFields().isEmpty();
    }
}
