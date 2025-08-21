package com.accenture.liq.utils;

import java.io.IOException;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.UnsupportedEncodingException;
import java.lang.invoke.MethodHandles;
import java.math.BigDecimal;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;

import lombok.Getter;

public class XMLWrapper {
    private static final Logger LOGGER = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());

    private static final String X_QUERY_RESULTS = "RunXQueryResults";
    @Getter
    private String xmlResponse;
    @Getter
    private String errorResponse;
    private Document xmlDocument;
    private boolean isValidXml = false;
    private Map<String, String> nodeList;
    private Map<String, String> xmlSingleValues = new HashMap<>();
    private Map<String, List<String>> xmlListValue = new HashMap<>();
    private String xmlOriginalResponse;

    public XMLWrapper(String xmlResponse) {
    	this(xmlResponse, false);
    }

    public XMLWrapper(String xmlResponse, boolean unwrapResponse) {
        if (isValidXml(xmlResponse)) {
            this.isValidXml = true;
            this.xmlResponse = xmlResponse;
            this.xmlOriginalResponse = xmlResponse;
            if (unwrapResponse) {
                extractXMLResponse();
            }
        }
    }

    public XMLWrapper(Map<String, String> nodeList) {
        this.nodeList = nodeList;
    }

    private boolean isValidXml(String xml) {
        boolean isValid = false;

        try {
            DocumentBuilder builder = DocumentBuilderFactory.newInstance().newDocumentBuilder();
            InputSource src = new InputSource();
            src.setCharacterStream(new StringReader(xml));
            builder.parse(src);
            isValid = true;
        } catch (Exception e) {
            errorResponse = xml;
            LOGGER.error("An error has occured validating the XML: [{}]", e.getMessage());
            LOGGER.error("XML: [{}]", xml);
        }

        return isValid;
    }

    private String extractXMLResponse() {
        if (xmlResponse != null && xmlResponse.contains(X_QUERY_RESULTS)) {
            Document document = getDocument();
            if (document != null) {
                NodeList list = document.getElementsByTagName(X_QUERY_RESULTS);
                if (list.getLength() > 0) {
                    Node node = list.item(0);
                    Element element = (Element) node;
                    try {
                        String queryResult = element.getAttribute("queryResult");
                        xmlResponse = URLDecoder.decode(queryResult, StandardCharsets.UTF_8.name());
                        // Allows to set the new XML document response
                        xmlDocument = null;
                    } catch (UnsupportedEncodingException e) {
                        LOGGER.error("Error trying to decode XML response. [{}]", e.getMessage());
                    }
                }
            }
        }
        return xmlResponse;
    }

    /**
     * Returns the first node value found in an XML
     * 
     * @param nodeName
     * @return
     */
    public String getSingleValue(String nodeName) {
        String singleValue = null;
        if (xmlSingleValues.containsKey(nodeName)) {
            return xmlSingleValues.get(nodeName);
        }
        if (isValidXml()) {
            Document document = getDocument();
            if (document != null) {
                NodeList list = document.getElementsByTagName(nodeName);
                if (list.getLength() > 0) {
                    singleValue = list.item(0).getTextContent();
                }
            }
        }
        xmlSingleValues.put(nodeName, singleValue);
        return singleValue;
    }

    /**
     * Returns the first node value found in a named node map
     * 
     * @param nodeName
     * @return
     */
    public String getSingleValueFromNodelist(String nodeName) {
        String singleValue = null;
        if (nodeList.containsKey(nodeName)) {
            return nodeList.get(nodeName);
        }
        if (!(nodeList.isEmpty())) {
            Map<String, String> list = nodeList;
            singleValue = list.get(nodeName);
        }
        xmlSingleValues.put(nodeName, singleValue);
        return singleValue;
    }

    public String getSingleValue(Enum<?> nodeName) {
        return getSingleValue(nodeName.toString());
    }

    public String getSingleValueFromNodelist(Enum<?> nodeName) {
        return getSingleValueFromNodelist(nodeName.toString());
    }

    /**
     * Returns a list of a single node
     * 
     * @param nodeName
     * @return
     */
    public List<String> getListValue(String nodeName) {
        List<String> values = new ArrayList<>();
        if (xmlListValue.containsKey(nodeName)) {
            return xmlListValue.get(nodeName);
        }
        if (isValidXml()) {
            Document document = getDocument();
            if (document != null) {
                NodeList list = document.getElementsByTagName(nodeName);
                for (int i = 0; i < list.getLength(); i++) {
                    values.add(list.item(i).getTextContent());
                }
            }
        }
        xmlListValue.put(nodeName, values);
        return values;
    }

    /**
     * Returns a list of a multiple nodes
     * 
     * @param nodeName
     * @return
     */
    public List<Map<String, String>> getListNode(String nodeName) {
        List<Map<String, String>> values = new ArrayList<>();
        Document document = getDocument();
        if (document != null) {
            NodeList list = document.getElementsByTagName(nodeName);
            for (int i = 0; i < list.getLength(); i++) {
                Map<String, String> nodeValue = new HashMap<>();
                NodeList childNodes = list.item(i).getChildNodes();
                for (int j = 0; j < childNodes.getLength(); j++) {
                    nodeValue.put(childNodes.item(j).getNodeName(), childNodes.item(j).getTextContent());
                }
                values.add(nodeValue);
            }
        }
        return values;
    }

    public List<String> getListValue(Enum<?> nodeName) {
        return getListValue(nodeName.toString());
    }

    public Document getDocument() {
        if (xmlDocument == null) {
            try {
                DocumentBuilder builder = DocumentBuilderFactory.newInstance().newDocumentBuilder();
                InputSource src = new InputSource();
                src.setCharacterStream(new StringReader(xmlResponse));
                xmlDocument = builder.parse(src);
            } catch (ParserConfigurationException e) {
                LOGGER.error("An error has occured while creating a Document builder. [{}]", e.getMessage());
            } catch (SAXException | IOException e) {
                LOGGER.error("An error has occur while parsing XML response. [{}]", xmlResponse);
                LOGGER.error("Error: [{}]", e.getMessage());
            }
        }
        return xmlDocument;
    }

    public BigDecimal getSumValues(String nodeName) {
        BigDecimal total = new BigDecimal(0);
        for (String nodeValue : getListValue(nodeName)) {
            if (StringUtils.isNotBlank(nodeValue)) {
                BigDecimal currentAmount = new BigDecimal(nodeValue);
                total = total.add(currentAmount);
            }
        }
        return total;
    }

    public BigDecimal getSumValues(Enum<?> nodeName) {
        return getSumValues(nodeName.toString());
    }

    public BigDecimal getSumValuesFromNode(String nodeName) {
        BigDecimal total = new BigDecimal(0);
        if (!(nodeList.isEmpty())) {
            for (int i = 0; i < nodeList.size(); i++) {
                String nodeValue = nodeList.get(nodeName);
                if (StringUtils.isNotBlank(nodeValue)) {
                    BigDecimal currentAmount = new BigDecimal(nodeValue);
                    total = total.add(currentAmount);
                }
            }
        }
        return total;
    }

    public BigDecimal getSumValuesFromNode(Enum<?> nodeName) {
        return getSumValuesFromNode(nodeName.toString());
    }

    public XMLWrapper extractFragment(String nodeName) {
        XMLWrapper xmlWrapper = null;

        NodeList elements = getDocument().getElementsByTagName(nodeName);
        if (elements != null && elements.getLength() > 0) {
            Node node = elements.item(0);
            Element element = (Element) node;
            TransformerFactory tf = TransformerFactory.newInstance();
            Transformer transformer;
            try {
                transformer = tf.newTransformer();
                transformer.setOutputProperty(OutputKeys.OMIT_XML_DECLARATION, "yes");
                StringWriter writer = new StringWriter();
                transformer.transform(new DOMSource(element), new StreamResult(writer));
                String output = writer.getBuffer().toString().replaceAll("\n|\r", "");
                xmlWrapper = new XMLWrapper(output);
                LOGGER.debug("XML fragment for [{}]: [{}]", nodeName, output);
            } catch (TransformerException e) {
                LOGGER.error("Node name [{}]", nodeName);
                LOGGER.error("Error trying to extract XML fragment. [{}]", e.getMessage());
            }
        }

        return xmlWrapper;
    }

    public void destroy() {
        this.xmlResponse = null;
        this.xmlDocument = null;
        this.nodeList = null;
        this.xmlSingleValues = null;
        this.xmlListValue = null;
    }

    public boolean isValidXml() {
        return isValidXml;
    }

    public boolean isSuccessResponse() {
        boolean success = false;
        if (xmlOriginalResponse != null) {
            String regex = "success=\"true\"";
            Pattern p = Pattern.compile(regex, Pattern.MULTILINE);
            Matcher m = p.matcher(xmlOriginalResponse);
            if (m.find()) {
                success = true;
            } else {
                success = false;
            }
        }
        return success;
    }

    @Override
    public String toString() {
        return "[" + xmlResponse + "]";
    }
}
