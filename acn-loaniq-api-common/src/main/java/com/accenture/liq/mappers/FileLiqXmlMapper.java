package com.accenture.liq.mappers;

import java.io.IOException;
import java.lang.invoke.MethodHandles;

import javax.xml.namespace.QName;
import javax.xml.stream.XMLStreamException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.accenture.liq.mappers.enums.LiqDtdEnum;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.SerializationConfig;
import com.fasterxml.jackson.databind.ser.DefaultSerializerProvider;
import com.fasterxml.jackson.databind.ser.SerializerFactory;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import com.fasterxml.jackson.dataformat.xml.ser.ToXmlGenerator;
import com.fasterxml.jackson.dataformat.xml.ser.XmlSerializerProvider;

public abstract class LiqXmlMapper<T> extends XmlSerializerProvider {
    private static final Logger LOGGER = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());
    private static final long serialVersionUID = -3613457031128253396L;
    private XmlMapper xmlMapper;
    private String dtd;
    private T liqXmlRequest;

    public LiqXmlMapper(T liqXmlRequest, final LiqDtdEnum dtdName) {
        this(liqXmlRequest, dtdName.getDtdName(), new XmlMapper());
    }

    private LiqXmlMapper(T liqXmlRequest, final String dtdName, final XmlMapper xmlMapper) {
        super((XmlSerializerProvider) xmlMapper.getSerializerProvider(), xmlMapper.getSerializationConfig(),
                xmlMapper.getSerializerFactory());

        this.liqXmlRequest = liqXmlRequest;
        this.xmlMapper = xmlMapper;
        this.xmlMapper.setSerializerProvider(this);
        this.dtd = "<!DOCTYPE " + dtdName + " SYSTEM \"" + dtdName + ".dtd\">";
        this.xmlMapper.enable(ToXmlGenerator.Feature.WRITE_XML_DECLARATION);
    }

    public String writeValueAsString() {
        String stringValue = null;
        if (isValid()) {
            try {
                stringValue = this.xmlMapper.writeValueAsString(this.liqXmlRequest);
            } catch (JsonProcessingException e) {
                LOGGER.error("An error occured trying to serialize object. [{}]", e.getMessage());
            }
        }

        return stringValue;
    }

    public T getLiqXmlRequest() {
        return liqXmlRequest;
    }

    public void setLiqXmlRequest(T liqXmlRequest) {
        this.liqXmlRequest = liqXmlRequest;
    }

    public abstract boolean isValid();

    /**
     * Returns the Xml with a custom Dtd
     */
    @Override
    protected void _initWithRootName(final ToXmlGenerator xgen, final QName rootName) throws IOException {
        super._initWithRootName(xgen, rootName);
        try {
            xgen.getStaxWriter().writeDTD(dtd);
        } catch (final XMLStreamException e) {
        	LOGGER.error("Error trying to load custom dtd");
        }
    }

    /**
     * Allows the factory to use the custom Dtd behavior
     */
    @Override
    public DefaultSerializerProvider createInstance(final SerializationConfig config, final SerializerFactory jsf) {
        return this;
    }
}
