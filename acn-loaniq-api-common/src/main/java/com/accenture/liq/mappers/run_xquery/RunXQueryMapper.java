package com.accenture.liq.mappers.run_xquery;

import java.io.UnsupportedEncodingException;
import java.lang.invoke.MethodHandles;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.accenture.liq.mappers.LiqXmlMapper;
import com.accenture.liq.mappers.enums.LiqDtdEnum;

public class RunXQueryMapper extends LiqXmlMapper<RunXQueryBean> {
    private static final long serialVersionUID = -7392084784760757550L;
    private static final Logger LOGGER = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());

    public RunXQueryMapper() {
        super(new RunXQueryBean(), LiqDtdEnum.RUN_X_QUERY);
    }

    public String buildQuery(String xqRequest) {
        String query = null;

        try {
            String queryStr = URLEncoder.encode(xqRequest, StandardCharsets.UTF_8.name());
            this.getLiqXmlRequest().setQuery(queryStr);
            query = this.writeValueAsString();
        } catch (UnsupportedEncodingException e) {
            LOGGER.error("An error has occured serializing object type of [{}]. [{}]", RunXQueryBean.class.getName(),
                    e.getMessage());
        }

        return query;
    }

    @Override
    public boolean isValid() {
        return StringUtils.isNotBlank(this.getLiqXmlRequest().getQuery());
    }
}
