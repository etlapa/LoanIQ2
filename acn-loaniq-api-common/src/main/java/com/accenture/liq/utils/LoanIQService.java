package com.accenture.liq.utils;

import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PrintStream;
import java.io.UnsupportedEncodingException;
import java.lang.invoke.MethodHandles;
import java.math.BigDecimal;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathConstants;
import javax.xml.xpath.XPathExpressionException;
import javax.xml.xpath.XPathFactory;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;

import com.accenture.liq.constants.Constants;
import com.accenture.liq.mappers.run_xquery.RunXQueryMapper;

@Component
@Scope("prototype")
public class LoanIQService {

    private static final Logger LOGGER = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());
    private static final int MAX_TIMEOUT = 5000;

    @Autowired
    private Constants constants;

    public Path call(String xqRequest) throws XPathExpressionException, IOException {
        String xmlString = wrapInXQueryXMLAPIRequest(xqRequest);
        Path xmlResponse = xmlApiTransaction(xmlString);
        Path result = unwrapXQueryResultFromXMLAPIResponse(xmlResponse);
        return result;
    }

    @Deprecated
    public String callXmlRequestApi(String xmlRequest) {
        return callCustomRequestApi(xmlRequest);
    }

    public XMLWrapper callCustomApi(String xmlRequest) {
        return new XMLWrapper(callCustomRequestApi(xmlRequest));
    }

    public String getSingleValue(String xqRequest, String nodeName) {
        XMLWrapper response = getXmlResponse(xqRequest);
        String nodeValue = null;
        if (response != null) {
            nodeValue = response.getSingleValue(nodeName);
        }
        return nodeValue;
    }

    public String getSingleValue(String xqRequest, Enum<?> enumValue) {
        return getSingleValue(xqRequest, enumValue.toString());
    }

    public BigDecimal getSumResponse(String xqRequest, Enum<?> facCdeBranch) {
        return getSumResponse(xqRequest, facCdeBranch.toString());
    }

    public BigDecimal getSumResponse(String xqRequest, String nodeName) {
        BigDecimal total = new BigDecimal(0);
        XMLWrapper response = getXmlResponse(xqRequest);
        if (response != null) {
            total = response.getSumValues(nodeName);
        }
        return total;
    }

    /**
     * @param xqRequest
     *            String
     * @param nodeName
     *            String
     * @return List<String>
     */
    public List<String> getListValue(String xqRequest, String nodeName) {
        XMLWrapper response = getXmlResponse(xqRequest);
        List<String> nodeValue = new ArrayList<>();
        if (response != null) {
            nodeValue = response.getListValue(nodeName);
        }
        return nodeValue;
    }

    /**
     * @param xqRequest
     *            String
     * @param nodeName
     *            Enum<?>
     * @return List<String>
     */
    public List<String> getListValue(String xqRequest, Enum<?> nodeName) {
        return getListValue(xqRequest, nodeName.toString());
    }

    /**
     * @param xqRequest
     *            String
     * @return xmlWrapper
     */
    public XMLWrapper getXmlResponse(String xqRequest) {
        XMLWrapper xmlWrapper = null;
        try {
            xqRequest = wrapInXQueryXMLAPIRequest(xqRequest);
            String xmlResponse = callCustomRequestApi(xqRequest);
            xmlWrapper = new XMLWrapper(xmlResponse, true);
        } catch (UnsupportedEncodingException e) {
            LOGGER.error("Error trying to wrap xQuery: [{}]. [{}]", xqRequest, e.getMessage());
        }
        return xmlWrapper;
    }

    /**
     * A method to perform the XML API Transaction. Returns a response from the
     * server
     * 
     * @param xmlString
     *            String
     * @return xmlResponse Path
     */
    private Path xmlApiTransaction(String xmlString) {
        String response = callCustomRequestApi(xmlString);
        Path xmlResponse = saveStringFile(response);
        return xmlResponse;
    }

    private String callCustomRequestApi(String request) {
        return new Service().call(request, constants.HOST_NAME, constants.PORT_NUMBER);
    }

    /**
     * A method that wraps XQuery scripts in the appropriate XML API request.
     * 
     * @param xqRequest
     *            String
     * @return xmlString String
     * @throws UnsupportedEncodingException
     */
    private String wrapInXQueryXMLAPIRequest(String xqRequest) throws UnsupportedEncodingException {
        return new RunXQueryMapper().buildQuery(xqRequest);
    }

    /**
     * A method that unwraps the XML API response and returns just the data from
     * the XQuery script results
     * 
     * @param xmlResponse
     *            Path
     * @return filePath Path
     * @throws IOException
     */
    private Path unwrapXQueryResultFromXMLAPIResponse(Path xmlResponse) throws IOException {
        Path pathToXmlFile = null;
        if (xmlResponse != null) {
            pathToXmlFile = Paths.get(constants.INPUT_FOLDER, constants.PROPERTY_XML_SOURCE_FILE_PATH);
            LOGGER.debug("unwrapXQueryResultFromXMLAPIResponse() . Begin building temp file: [{}]", pathToXmlFile);
            File file = new File(xmlResponse.toString());
            try (OutputStream writer = new BufferedOutputStream(Files.newOutputStream(pathToXmlFile,
                    StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING, StandardOpenOption.WRITE))) {
                DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
                BufferedReader bfRead = new BufferedReader(new FileReader(file));
                InputSource inputSource = new InputSource(bfRead);
                dbf.setValidating(false);
                XPathFactory xpf = XPathFactory.newInstance();
                XPath xp = xpf.newXPath();
                NodeList nodes = (NodeList) (xp.evaluate("//RunXQueryResults/@queryResult", inputSource,
                        XPathConstants.NODESET));
                if (nodes.getLength() > 0) {
                    writer.write(URLDecoder.decode(nodes.item(0).getTextContent(), StandardCharsets.UTF_8.name())
                            .getBytes());
                }
            } catch (XPathExpressionException e) {
                LOGGER.error("unwrapXQueryResultFromXMLAPIResponse: [{}]", e.getMessage());
                List<String> content = Files.readAllLines(Paths.get(xmlResponse.toString()));
                LOGGER.error("API response: [{}]", StringUtils.join(content, ""));
            }
        }
        return pathToXmlFile;
    }

    /**
     * A method that reads an input stream and saves it to a file. Returns the
     * path to the file
     * 
     * @param inputString
     * @return filePath Path
     */
    private Path saveStringFile(String inputString) {
        Path filePath = null;
        if (StringUtils.isNotBlank(inputString)) {
            StringBuilder tmpFileName = new StringBuilder("Temp")
                    .append(LocalDateTime.now().format(constants.DATE_TIME_FORMATTER)).append(".txt");
            filePath = Paths.get(constants.INPUT_FOLDER + tmpFileName.toString());
            LOGGER.debug("saveStringFile() . Begin building temp file: [{}]", tmpFileName.toString());
            try (OutputStream writer = new BufferedOutputStream(Files.newOutputStream(filePath,
                    StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING, StandardOpenOption.WRITE))) {
                byte[] bytes = inputString.getBytes();
                writer.write(bytes, 0, bytes.length);
            } catch (IOException ioe) {
                LOGGER.debug("Writing temporary file failed. See log for details.", ioe.getLocalizedMessage());
            }
        }
        return filePath;
    }

    private class Service {

        private String response;

        public String call(String request, String hostName, int portNumber) {
            try (Socket cSocket = new Socket()) {
                cSocket.connect(new InetSocketAddress(hostName, portNumber), MAX_TIMEOUT);
                PrintStream out = new PrintStream(cSocket.getOutputStream());
                InputStream anInputStream = cSocket.getInputStream();
                StringBuilder builder = new StringBuilder();
                // send request
                out.write(request.getBytes());
                out.write('\0');
                // receive reply
                readUpToNull(anInputStream);
                builder.append(readUpToNull(anInputStream));
                LOGGER.debug("response: [{}]", builder.toString());
                response = builder.toString();
            } catch (IOException e) {
                LOGGER.error("The script was not called: [{}]", request);
                LOGGER.error("An error has occured trying to open a socket at [{}] with port [{}]. [{}]", hostName,
                        portNumber, e.getLocalizedMessage());
            }
            return response;
        }

        /**
         * A Method that reads an input stream up to the next null value.
         * 
         * @param anInputStream
         * @return buffer
         * @throws IOException
         */
        private String readUpToNull(InputStream anInputStream) throws IOException {
            StringBuffer buffer = new StringBuffer();
            char ch;
            while ('\0' != (ch = (char) (anInputStream.read()))) {
                buffer.append(ch);
            }
            return buffer.toString();
        }
    }

}
