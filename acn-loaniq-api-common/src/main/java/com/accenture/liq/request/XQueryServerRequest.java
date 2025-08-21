package com.accenture.liq.request;

import java.io.IOException;
import javax.xml.xpath.XPathExpressionException;

/**
 * Connect to Loan IQ XML API and execute XQuery API Script.
 */
public class XQueryServerRequest extends ServerRequest {

    /**
     * Creates a new XQueryServerRequest object.
     *
     * @param host
     *            url to the XML Server API
     * @param port
     *            int number that the host is listening on.
     */
    public XQueryServerRequest(String host, int port) {
        super(host, port);
    }

    /**
     * Executes the xQuery file that is passed into the method. Returns the XML
     * response from the server API. Main method of sending executing a XQuery
     * against the LoanIQ XML API.
     *
     * @param inputFilePath
     *            to the script file holding the XQuery function.
     * @return XML response string from the query.
     * @throws IOException
     * @throws XPathExpressionException
     */
    public String executeXQueryRequest(String inputFilePath) throws IOException, XPathExpressionException {
        String xQuery = readFileForQuery(inputFilePath);
        return executeXQueryRequestFromString(xQuery);
    }

    /**
     * Wraps the XQuery and the sends it to the API. Finally returns the
     * unwrapped response from the API.
     *
     * @param xQuery
     * @return the unwrapped response string from the API
     * @throws IOException
     * @throws XPathExpressionException
     */
    public String executeXQueryRequestFromString(String xQuery) throws IOException, XPathExpressionException {
        String wrappedXQuery = wrapInXQueryXmlApiRequest(xQuery);
        String xmlResponse = sendXmlApiRequest(wrappedXQuery);
        return unwrapResponseFromApi(xmlResponse);
    }

}
