package com.accenture.liq.request;

import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.io.UnsupportedEncodingException;
import java.net.Socket;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathConstants;
import javax.xml.xpath.XPathExpressionException;
import javax.xml.xpath.XPathFactory;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;

/**
 * Connect to Loan IQ XML API to execute XQuery/API scripts.
 */
public abstract class ServerRequest {

    private final String HOST;
    private final int PORT;

    /**
     * Creates a new ServerRequest object.
     *
     * @param host
     *            string / url to the XML Server API
     * @param port
     *            int number that the host is listening on.
     */
    public ServerRequest(String host, int port) {
        this.HOST = host;
        this.PORT = port;
    }

    /**
     * Reads an input file containing the query to be executed.
     *
     * @param inputFilePath
     * @return String representation of the query.
     */
    protected String readFileForQuery(String inputFilePath) throws IOException {
        StringBuilder builder = new StringBuilder();
        BufferedReader reader = new BufferedReader(
                new InputStreamReader(this.getClass().getClassLoader().getResourceAsStream(inputFilePath)));
        String line;
        while ((line = reader.readLine()) != null) {
            builder.append(line);
        }
        reader.close();
        return builder.toString();
    }

    /**
     * Wraps the query in the XML API request.
     * 
     * @assumes UTF-8 encoding
     * @param query
     * @return String representation of the query wrapped in the XML API
     *         request.
     */
    protected String wrapInXQueryXmlApiRequest(String query) throws UnsupportedEncodingException {
        StringBuilder builder = new StringBuilder();
        builder.append("<?xml version=\"1.0\"?>").append("<!DOCTYPE RunXQuery SYSTEM \"RunXQuery.dtd\">")
                .append("<RunXQuery version=\"1.0\" query=\"").append(URLEncoder.encode(query, "UTF-8")).append("\"/>");
        return builder.toString();
    }

    /**
     * Sends the XML API request.
     *
     * @param query
     * @return String representation of the response from the XML API request.
     */
    protected String sendXmlApiRequest(String query) throws IOException {
        StringBuilder builder = new StringBuilder();
        Socket socket = new Socket(HOST, PORT);
        PrintStream out = new PrintStream(socket.getOutputStream());
        out.write(query.getBytes());
//        out.write('\0');
        out.flush();
        InputStream in = socket.getInputStream();
        readUpToNull(in);
        builder.append(readUpToNull(in));
        out.close();
        in.close();
        socket.close();
        return builder.toString();
    }

    /**
     * Unwraps the xml response from the API.
     *
     * @param xmlResponse
     * @return String representation of the unwrapped xml response
     */
    protected String unwrapResponseFromApi(String xmlResponse)
            throws XPathExpressionException, UnsupportedEncodingException {
        StringBuilder builder = new StringBuilder();
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        ByteArrayInputStream in = new ByteArrayInputStream(xmlResponse.getBytes());
        InputSource is = new InputSource(in);
        factory.setValidating(false);
        XPathFactory xPathFactory = XPathFactory.newInstance();
        XPath xp = xPathFactory.newXPath();
        NodeList nodes = (NodeList) (xp.evaluate("//RunXQueryResults/@queryResult", is, XPathConstants.NODESET));
        if (nodes.getLength() > 0) {
            builder.append(URLDecoder.decode(nodes.item(0).getTextContent(), "UTF-8"));
        }
        return builder.toString();
    }

    /**
     * Checks if the API returned success=true
     *
     * @param response
     * @return boolean Whether the API call returned success=true.
     */
    public boolean isAPICallSuccessful(String response) {
        boolean success = false;
        String regex = "success=\"true\"";
        Pattern p = Pattern.compile(regex, Pattern.MULTILINE);
        Matcher m = p.matcher(response);
        if (m.find()) {
            success = true;
        }
        else {
            success = false;
        }
        return success;
    }

    private String readUpToNull(InputStream in) throws IOException {
        StringBuilder builder = new StringBuilder();
        char ch;
        while ((ch = (char) in.read()) != '\0') {
            builder.append(ch);
        }
        return builder.toString();
    }

    /**
     * @param classLoader
     *            for the calling class to get the resource as a stream
     * @param xqFileName
     * @return Returns a string representation of the provided XQuery script
     *         file
     * @throws IOException
     */
    public static final String loadContentFromXqFile(ClassLoader classLoader, String xqFileName) throws IOException {
        InputStream inputStream = classLoader.getResourceAsStream(xqFileName);
        String content = "";
        try (BufferedReader buffer = new BufferedReader(new InputStreamReader(inputStream))) {
            content = buffer.lines().collect(Collectors.joining());
        }
        return content;
    }

}
