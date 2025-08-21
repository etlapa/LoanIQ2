package com.accenture.liq.nacha.business;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.lang.invoke.MethodHandles;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.net.URISyntaxException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.DecimalFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.stream.XMLEventReader;
import javax.xml.stream.XMLInputFactory;
import javax.xml.stream.XMLStreamConstants;
import javax.xml.stream.XMLStreamException;
import javax.xml.stream.events.EndElement;
import javax.xml.stream.events.StartElement;
import javax.xml.stream.events.XMLEvent;
import javax.xml.xpath.XPathExpressionException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;

import com.accenture.liq.utils.LoanIQScriptLoader;
import com.accenture.liq.utils.LoanIQService;
import com.accenture.liq.utils.XMLWrapper;
import com.accenture.liq.constants.Constants;
import com.accenture.liq.nacha.bootstrap.InterfaceConfiguration;
import com.accenture.liq.nacha.enums.AccountType;
import com.accenture.liq.nacha.format.NachaBatchControlRecord;
import com.accenture.liq.nacha.format.NachaBatchHeaderRecord;
import com.accenture.liq.nacha.format.NachaBatchRecord;
import com.accenture.liq.nacha.format.NachaEntryDetailRecord;
import com.accenture.liq.nacha.format.NachaFileControlRecord;
import com.accenture.liq.nacha.format.NachaFileRecord;
import com.accenture.liq.nacha.format.PEPConstants;
import com.accenture.liq.nacha.old_classes.FileUtils;
import com.accenture.liq.nacha.utils.LeftStringPadding;
import com.accenture.liq.nacha.utils.RightStringPadding;
import com.accenture.liq.nacha.utils.StringPadding;
import com.accenture.liq.vls_cross_currency.VlsCrossCurrency;

@Component
public class PEPNewInquiry {

    private static final Logger LOGGER = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());
    private static final String GET_CREATION_DATE_TIME_FILE = "getCreationDateTime.xq";
    private static final String GET_ACH_DEBITS_FILE = "getAchDebits.xq";
    private static final String GET_DDA_DEBITS_FILE = "getDdaDebits.xq";
    private static final String COMMERCIAL = "Commercial";
    private static final String NOT_APPLICABLE = "Not Applicable";
    private static final String CONSUMER = "Consumer";
    private static final Integer MAX_EMPTY_QUERIES = 1;
    private static final Integer BEGIN_AT_ZERO = 0;
    private static final DocumentBuilderFactory DOC_BUILDING_FACTORY = DocumentBuilderFactory.newInstance();
    private static final DecimalFormat DF_AMOUNT = new DecimalFormat("#00000000.00");
    private static final DecimalFormat DF_BRANCH_TOTAL_AMOUNT = new DecimalFormat("#0000000000.00");
    private static final DecimalFormat DF_FILE_TOTAL_AMOUNT = new DecimalFormat("#0000000000.00");
    private static final DecimalFormat DF_ENTRY_HASH = new DecimalFormat("0000000000");
    private static final DecimalFormat DF_ENTRY_ADDENDA_COUNT_6 = new DecimalFormat("000000");
    private static final DecimalFormat DF_FILE_ENTRY_HASH = new DecimalFormat("0000000000");
    private static Set<String> branchesFound = new HashSet<>();
    private static Map<String, BigDecimal> PER_BRANCH_TOTAL = new HashMap<>();
    private static Map<String, Integer> BATCH_ENTRY_HASHES_PER_BRANCH = new HashMap<>();
    private static StringPadding rPad = new RightStringPadding();
    private static StringPadding lPad = new LeftStringPadding();
    private static final Map<String, String> COMPANY_NAME_PER_BRANCH = new HashMap<>();
    static {
        COMPANY_NAME_PER_BRANCH.put("00077", "BBVA Compass");
        COMPANY_NAME_PER_BRANCH.put("00092", "Compass Mortgage");
        COMPANY_NAME_PER_BRANCH.put("00098", "BBVA Compass Bancshares, Inc.");
    }
    @Autowired
    private InterfaceConfiguration configuration;
    @Autowired
    private LoanIQScriptLoader scriptLoader;
    @Autowired
    private LoanIQService loanIQService;
    @Autowired
    private VlsCrossCurrency vlsCrossCurrency;
    @Autowired
    private Updater updater;

    @Autowired
    private Constants constants;

    public PEPNewInquiry() {
        DOC_BUILDING_FACTORY.setValidating(false);
    }

    /**
     * @param theServerRequest
     * @param theXqFileName
     * @return A string representation of the result XML, unwrapped from the
     *         message returned from the query.
     */
    private String getXmlForXQuery(String theXqFileName) {
        LOGGER.debug("XQuery file name : {} ", theXqFileName);
        String xquery = scriptLoader.getScriptByName(theXqFileName);
        XMLWrapper response = loanIQService.getXmlResponse(xquery);
        return response.getXmlResponse();
    }

    /**
     * @param theServerRequest
     * @param theXqFileName
     * @return A String representation of the XML to send to the API.
     */
    private String getAccountInformation(String theXqFileName) {
        return getXmlForXQuery(theXqFileName);
    }

    /**
     * @param theServerRequest
     * @return A string representation of the result XML.
     */
    private String getNextBusinessDate() {
        String nextDateTimeXmlResult = getXmlForXQuery(GET_CREATION_DATE_TIME_FILE);
        String theNextDateTime = "";
        try (ByteArrayInputStream baStream = new ByteArrayInputStream(nextDateTimeXmlResult.getBytes())) {
            DocumentBuilder dBuilder = DOC_BUILDING_FACTORY.newDocumentBuilder();
            InputSource inputSource = new InputSource(baStream);
            Document doc = dBuilder.parse(inputSource);
            doc.getDocumentElement().normalize();
            NodeList nextDateTimeNodes = doc.getElementsByTagName("currentBusinessDate");
            Node nextDateTimeNode = nextDateTimeNodes.item(0);
            theNextDateTime = nextDateTimeNode.getTextContent();
            LOGGER.debug("Parsed process date: {} ", theNextDateTime);
        }
        catch (ParserConfigurationException exc) {
            LOGGER.debug("The parser configuration threw an exception. {}", exc.getLocalizedMessage());
        }
        catch (SAXException e) {
            LOGGER.error("SAXException thrown, {}", e.getLocalizedMessage());
        }
        catch (IOException e) {
            LOGGER.error("IOException thrown, {}", e.getLocalizedMessage());
        }
        finally {
            LOGGER.debug("theNextDateTime : {} ", theNextDateTime);
        }
        return theNextDateTime;
    }

    /**
     * @param theServerRequest
     * @return A string representation of the result XML.
     */
    private String getCurrentBusinessDate() {
        String creationDateTimeXmlResult = getXmlForXQuery(GET_CREATION_DATE_TIME_FILE);
        String theCreationDateTime = "";
        try {
            DocumentBuilder dBuilder = DOC_BUILDING_FACTORY.newDocumentBuilder();
            ByteArrayInputStream baStream = new ByteArrayInputStream(creationDateTimeXmlResult.getBytes());
            InputSource inputSource = new InputSource(baStream);
            Document doc = dBuilder.parse(inputSource);
            doc.getDocumentElement().normalize();
            NodeList creationDateTimeNodes = doc.getElementsByTagName("currentBusinessDate");
            Node creationDateTimeNode = creationDateTimeNodes.item(0);
            theCreationDateTime = creationDateTimeNode.getTextContent();
            LOGGER.debug("Parsed process date: {} \n", theCreationDateTime);
        }
        catch (ParserConfigurationException exc) {
            LOGGER.debug("The parser configuration threw an exception. {}", exc.getLocalizedMessage());
        }
        catch (SAXException e) {
            LOGGER.error("SAXException thrown, {}", e.getLocalizedMessage());
        }
        catch (IOException e) {
            LOGGER.error("IOException thrown, {}", e.getLocalizedMessage());
        }
        finally {
            LOGGER.debug("theCreationDateTime : {} ", theCreationDateTime);
        }
        return theCreationDateTime;
    }

    /**
     * @param currency
     *            String
     * @param amount
     *            String
     * @return A string representation of the currency in USD.
     * @throws ParserConfigurationException
     * @throws IOException
     * @throws SAXException
     * @throws XPathExpressionException
     */
    private String getCurrencyAsUsd(String currency, String amount)
            throws ParserConfigurationException, SAXException, IOException, XPathExpressionException {
        String amountInUsd = "";
        if ("USD".equalsIgnoreCase(currency)) {
            amountInUsd = amount;
        }
        else {
            BigDecimal rateBigDecimal = vlsCrossCurrency.getExchangeRate(currency);
            BigDecimal transactionAmountBigDecimal = new BigDecimal(amount);
            BigDecimal usdAmountBigDecimal = transactionAmountBigDecimal.divide(rateBigDecimal, 2,
                    RoundingMode.HALF_EVEN);
            amountInUsd = usdAmountBigDecimal.toString();
            amountInUsd = amountInUsd.replace(".", "");
        }
        return amountInUsd;
    }

    public final void generateReport() {
        Map<String, List<NachaEntryDetailRecord>> entryDetailAndAddendaRecords = new HashMap<>();
        Set<String> xqRequestList = new HashSet<>();
        xqRequestList.add(GET_DDA_DEBITS_FILE);
        xqRequestList.add(GET_ACH_DEBITS_FILE);

        entryDetailAndAddendaRecords = getEntryDetailRecords(xqRequestList);

        if (entryDetailAndAddendaRecords.isEmpty()) {
            LOGGER.debug("entryDetailAndAddendaRecords : {} \nReturned empty string. Please check query.",
                    entryDetailAndAddendaRecords);
            createEmptyFile();
        }
        else {
            NachaFileRecord theFileRecord = buildNachaFileRecord(entryDetailAndAddendaRecords);
            updater.updateStatus(entryDetailAndAddendaRecords);
            try {
                writeToFile(configuration.getOutputFileNamePrefix(), theFileRecord);
            }
            catch (IOException | URISyntaxException ioe) {
                String writeFailure = "Writing report failed. See log for details.";
                LOGGER.debug("{}, Exception : {} ", writeFailure, ioe.getLocalizedMessage());
            }
        }
    }

    private NachaFileRecord buildNachaFileRecord(
            Map<String, List<NachaEntryDetailRecord>> entryDetailRecordsPerBranch) {
        Integer allLinesInFile = 1;
        Integer batchesCount = BEGIN_AT_ZERO;
        Integer fileEntryAddendaCount = BEGIN_AT_ZERO;
        Integer BATCH_TOTAL_HASH = BEGIN_AT_ZERO;
        Integer blockCount = BEGIN_AT_ZERO;
        BigDecimal fileAmountDebitTotal = new BigDecimal(BEGIN_AT_ZERO);
        String creationDate = getCurrentBusinessDate();
        String nextBusinessDate = getNextBusinessDate();
        String effectiveEntryDate = LocalDate.parse(nextBusinessDate, DateTimeFormatter.ofPattern("yyyyMMdd"))
                .format(DateTimeFormatter.ofPattern("yyMMdd")).toString();
        Set<String> xqRequestList = new HashSet<>();
        xqRequestList.add(GET_DDA_DEBITS_FILE);
        xqRequestList.add(GET_ACH_DEBITS_FILE);
        NachaFileRecord theNachaFileRecord = new NachaFileRecord();
        theNachaFileRecord.setCurBusinessDate(creationDate);
        for (Map.Entry<String, BigDecimal> curEntryPerBranchTotal : PER_BRANCH_TOTAL.entrySet()) {
            String curBranch = curEntryPerBranchTotal.getKey();
            BigDecimal curBranchTotal = curEntryPerBranchTotal.getValue();
            List<NachaEntryDetailRecord> curDetailRecordsForBranch = entryDetailRecordsPerBranch.get(curBranch);
            if (curDetailRecordsForBranch != null) {
                batchesCount++;
                
                // 5, 6s, and the 8 record contained in this batch record.
                NachaBatchRecord batchForBranch = new NachaBatchRecord();
                
                String aCompanyName = rPad.padSpaces(COMPANY_NAME_PER_BRANCH.get(curBranch), 16);
                String batchCompanyId = PEPConstants.COMPANY_ID_LIST.get(curBranch);
                allLinesInFile++;// 5 record
                String batchNumberFormatted = String.format("%07d", batchesCount);
                // the 5 record for the current batch
                NachaBatchHeaderRecord theBatchHeader = new NachaBatchHeaderRecord(aCompanyName, batchCompanyId,
                        effectiveEntryDate, batchNumberFormatted);
                batchForBranch.setBatchHeaderRecord(theBatchHeader);
                int detailRecordsForBranchSize = curDetailRecordsForBranch.size();
                allLinesInFile += detailRecordsForBranchSize;// 6 records
                // add in our detail records
                Integer curBatchEntryCount = detailRecordsForBranchSize;
                batchForBranch.addEntryDetailRecords(curDetailRecordsForBranch);
                String batchEntryAddendaCountFormatted = DF_ENTRY_ADDENDA_COUNT_6.format(curBatchEntryCount);
                String batchEntryHashFormatted = DF_ENTRY_HASH.format(BATCH_ENTRY_HASHES_PER_BRANCH.get(curBranch));
                String branchDebitTotalFormatted = DF_BRANCH_TOTAL_AMOUNT.format(curBranchTotal).replace(".", "");
                LOGGER.debug("batchEntryAddendaCountFormatted : _{}_", batchEntryAddendaCountFormatted);
                LOGGER.debug("batchEntryHashFormatted : _{}_", batchEntryHashFormatted);
                LOGGER.debug("branchDebitTotalFormatted : _{}_", branchDebitTotalFormatted);
                // This is the 8 record.
                NachaBatchControlRecord theBatchControlRecord = new NachaBatchControlRecord(
                        batchEntryAddendaCountFormatted, batchEntryHashFormatted, branchDebitTotalFormatted,
                        PEPConstants.TOTAL_CREDIT_ENTRY_DOLLAR_AMOUNT, batchCompanyId, batchNumberFormatted);
                batchForBranch.setBatchControlRecord(theBatchControlRecord);
                allLinesInFile++;// 8 record
                List<NachaBatchRecord> theBatchesForTheBranch = new ArrayList<>();
                List<NachaBatchRecord> previouslyLoaded = theNachaFileRecord.getBatchForBranch(curBranch);
                if (null != previouslyLoaded) {
                    theBatchesForTheBranch.addAll(previouslyLoaded);
                }
                theBatchesForTheBranch.add(batchForBranch);
                theNachaFileRecord.addBatchRecords(curBranch, theBatchesForTheBranch);
                fileEntryAddendaCount += curBatchEntryCount;
                BATCH_TOTAL_HASH += BATCH_ENTRY_HASHES_PER_BRANCH.get(curBranch);
                // LOGGER.debug("fileAmountDebitTotal : " + fileAmountDebitTotal
                // + "<--------------BEFORE");
                fileAmountDebitTotal = fileAmountDebitTotal.add(curBranchTotal);
                // LOGGER.debug("fileAmountDebitTotal : " + fileAmountDebitTotal
                // + "<<<<==============AFTER==================");
            }
        }
        NachaFileControlRecord theFileControlRecord = buildFileControlRecord(allLinesInFile, batchesCount, blockCount,
                fileEntryAddendaCount, BATCH_TOTAL_HASH, PEPConstants.TOTAL_CREDIT_ENTRY_DOLLAR_AMOUNT,
                fileAmountDebitTotal);// This is the 9 record, and the final
                                      // entry.
        theNachaFileRecord.setFileControlRecord(theFileControlRecord);
        return theNachaFileRecord;
    }

    private Map<String, List<NachaEntryDetailRecord>> getEntryDetailRecords(Set<String> xqRequestList) {
        LOGGER.debug("getEntryDetailRecords() . Entered.");
        Integer numberOfEmptyReturned = BEGIN_AT_ZERO;
        Map<String, List<NachaEntryDetailRecord>> theAccountRecordsByBranch = new HashMap<>();
        // FIXME: unmarshall the XML instead of reading strings
        AccountType type = null;
        for (String xqRequest : xqRequestList) {
            LOGGER.debug("xqRequest [{}]", xqRequest);
            Map<String, String> curPepInfo = new HashMap<>();
            LOGGER.debug("Calling getAccountInformation()");
            String result = getAccountInformation(xqRequest);
            LOGGER.debug("-> result : [{}]", result);
            // write this to file so we can examine it
            String theEncoding = getEncodingForFile(result);
            LOGGER.debug("-> theEncoding : [{}]", theEncoding);
            ByteArrayInputStream baIn = new ByteArrayInputStream(result.getBytes());
            XMLInputFactory xmlInFactory = XMLInputFactory.newInstance();
            try {
                XMLEventReader xmlEventReader = xmlInFactory.createXMLEventReader(baIn, theEncoding);
                while (xmlEventReader.hasNext()) {
                    XMLEvent xmlEvent = xmlEventReader.nextEvent();
                    LOGGER.debug("getEntryDetailRecords() . xmlEvent : [{}]", xmlEvent);
                    // <?xml version="null" encoding='UTF-8' standalone='no'?>
                    if (xmlEvent.getEventType() == XMLStreamConstants.START_ELEMENT) {
                        StartElement startElement = xmlEvent.asStartElement();
                        LOGGER.debug("-> START_ELEMENT : [{}]", startElement);
                        String startElementString = startElement.getName().getLocalPart();
                        if ("ddaRecord".equalsIgnoreCase(startElementString)
                                || "achRecord".equalsIgnoreCase(startElementString)) {
                            if ("ddaRecord".equalsIgnoreCase(startElementString)) {
                                type = AccountType.DDA;
                            }
                            else if ("achRecord".equalsIgnoreCase(startElementString)) {
                                type = AccountType.ACH;
                            }
                            curPepInfo = new HashMap<>();
                            curPepInfo.put("type", type.name());
                        }
                        else if (xmlEventReader.peek().isCharacters()) {
                            xmlEvent = xmlEventReader.nextEvent();
                            LOGGER.debug("-> START_ELEMENT peek next : [{}]", xmlEvent);
                            curPepInfo.put(startElementString, xmlEvent.asCharacters().getData());
                        }
                    }
                    else if (xmlEvent.getEventType() == XMLStreamConstants.END_ELEMENT) {
                        EndElement endElement = xmlEvent.asEndElement();
                        LOGGER.debug("-> END_ELEMENT : [{}]", endElement);
                        String endElementString = endElement.getName().getLocalPart();
                        String owningBranch = curPepInfo.get("owningBranch");
                        if ("ddaRecord".equalsIgnoreCase(endElementString)
                                || "achRecord".equalsIgnoreCase(endElementString)) {
                            List<NachaEntryDetailRecord> allNachaEntryDetailRecords = theAccountRecordsByBranch
                                    .get(owningBranch);
                            if (allNachaEntryDetailRecords == null) {
                                allNachaEntryDetailRecords = new ArrayList<>();
                            }
                            String companyName = COMPANY_NAME_PER_BRANCH.get(owningBranch);
                            LOGGER.debug("-> companyName :[{}]", companyName);
                            if (!(branchesFound.contains(owningBranch))) {
                                branchesFound.add(owningBranch);
                                PER_BRANCH_TOTAL.put(owningBranch, BigDecimal.valueOf(0));
                                BATCH_ENTRY_HASHES_PER_BRANCH.put(owningBranch, 0);
                            }
                            BigDecimal curAmount = BigDecimal.valueOf(Double.parseDouble(
                                    getCurrencyAsUsd(curPepInfo.get("currency"), curPepInfo.get("amount"))));
                            PER_BRANCH_TOTAL.compute(owningBranch, (branch, curTotal) -> (curAmount.add(curTotal)));
                            curPepInfo.replace("amount", DF_AMOUNT.format(curAmount).replace(".", ""));
                            String recDfiId = curPepInfo.get("recDfiId");
                            Integer recHash = Integer.parseInt(recDfiId == null ? "0" : recDfiId);
                            BATCH_ENTRY_HASHES_PER_BRANCH.compute(owningBranch,
                                    (branch, curHash) -> (curHash + recHash));
                            NachaEntryDetailRecord theDetailRecord = buildNachaEntryDetailRecord(curPepInfo);
                            allNachaEntryDetailRecords.add(theDetailRecord);
                            theAccountRecordsByBranch.put(owningBranch, allNachaEntryDetailRecords);
                        }
                    }
                }
            }
            catch (XMLStreamException | IOException | XPathExpressionException | SAXException
                    | ParserConfigurationException e) {
                LOGGER.error("[{}]", e.getMessage());
            }

            if (branchesFound.isEmpty()) {
                LOGGER.debug("No information returned from account query. See log temporary files for details.\n {}",
                        xqRequest);
                numberOfEmptyReturned++;
                if (numberOfEmptyReturned > MAX_EMPTY_QUERIES) {
                    LOGGER.debug(
                            "No information returned from any account query. See log temporary files for details.\n");
                    return new HashMap<>();
                }
            }
        }
        LOGGER.debug("getEntryDetailRecords() . Exited.");
        return theAccountRecordsByBranch;
    }

    private String getEncodingForFile(String result) {
        String[] allEncodings = {
                "UTF-8"
        };// , "UTF-16", "ISO-8859-1" };
        String theEncoding = allEncodings[0];// default UTF-8
        // FIXME TODO
        return theEncoding;
    }

    private NachaEntryDetailRecord buildNachaEntryDetailRecord(Map<String, String> data) {
        NachaEntryDetailRecord theDetailRecord = new NachaEntryDetailRecord();
        theDetailRecord.setId(data.get("id"));
        theDetailRecord.setType(AccountType.valueOf(data.get("type")));

        String accountType = data.get("accountType");
        data.putIfAbsent("recDfiId", PEPConstants.DEFAULT_DFI_ID);
        data.putIfAbsent("checkDigit", "6");// default to 062001186 <- 6 is the
                                            // check digit
        data.putIfAbsent("ddaAccountId", "                 ");
        data.putIfAbsent("amount", "0000000000");// VLS_DDA_OUT.DDA_AMT_AMOUNT
                                                 // or
                                                 // VLS_ACH_OUT.ACH_AMT_AMOUNT
        data.putIfAbsent("customerId", "                 ");// VLS_CUST_FAX_RC_GR.FRG_CID_CUST_ID
        data.putIfAbsent("entryDetailRecordTraceNum", "0000000");
        String aReceivingDfiId = rPad.padSpaces(data.get("recDfiId"), 8);
        String aCheckDigit = rPad.padSpaces(data.get("checkDigit"), 1);
        String aDfiAccountNumber = rPad.padSpaces(data.get("ddaAccountId"), 17);
        String anAmount = lPad.padZeros(data.get("amount"), 10);
        String aCustomerId = rPad.padSpaces(data.get("customerId"), 15);
        String nameType = "";
        if (accountType == null || accountType.equals(CONSUMER)) {
            nameType = "customerFullName";
            data.remove("customerShortName");
        }
        else if (accountType != null && (accountType.equals(NOT_APPLICABLE) || accountType.equals(COMMERCIAL))) {
            nameType = "customerShortName";
            data.remove("customerFullName");
        }
        data.putIfAbsent(nameType, "                        ");// VLS_CUSTOMER.CUS_NME_FULL_NAME
                                                               // or
                                                               // VLS_CUSTOMER.CUS_NME_SHORT_NAME
        String aName = rPad.padSpaces(data.get(nameType), 22);
        theDetailRecord.setIdNumber(aCustomerId);
        theDetailRecord.setReceivingName(aName);
        theDetailRecord.setReceivingDfiId(aReceivingDfiId);
        theDetailRecord.setCheckDigit(aCheckDigit);
        theDetailRecord.setDfiAccountNumber(aDfiAccountNumber);
        theDetailRecord.setAmount(anAmount);
        theDetailRecord.setAddendumRecordIndicator(0);// 1 if there's an
                                                      // included addendum; not
                                                      // yet implemented.
        return theDetailRecord;
    }

    private NachaFileControlRecord buildFileControlRecord(Integer allLinesInFile, Integer batchHeaderCount,
            Integer blockCount, Integer fileEntryAddendaCount, Integer fileEntryHash,
            String totalCreditEntryDollarAmount, BigDecimal fileAmountDebitTotal) {
        NachaFileControlRecord theFileControlRecord = new NachaFileControlRecord();
        String batchHeaderCountFormatted = String.format("%06d", batchHeaderCount);
        theFileControlRecord.setBatchCount(batchHeaderCountFormatted);
        allLinesInFile++;
        Integer totalRecordsModBlockSize = allLinesInFile % PEPConstants.BLOCK_SIZE;
        // LOGGER.debug("totalRecordsModBlockSize : {}",
        // totalRecordsModBlockSize);
        String blockCountFormatted;
        int fillerRows = 0;
        if (totalRecordsModBlockSize == 0) {
            blockCount = allLinesInFile / PEPConstants.BLOCK_SIZE;
            blockCountFormatted = String.format("%06d", blockCount);
        }
        else {
            blockCount = (allLinesInFile / PEPConstants.BLOCK_SIZE) + 1;
            blockCountFormatted = String.format("%06d", blockCount);
            fillerRows = (blockCount * PEPConstants.BLOCK_SIZE) - allLinesInFile;
        }
        // LOGGER.debug("blockCountFormatted : {}", blockCountFormatted);
        // LOGGER.debug("allLinesInFile : {}", allLinesInFile);
        // LOGGER.debug("fillerRows : {}", fillerRows);
        String fileEntryAddendaCountFormatted = String.format("%08d", fileEntryAddendaCount);
        String fileEntryHashFormatted = DF_FILE_ENTRY_HASH.format(fileEntryHash);
        String fileAmountDebitTotalFormatted = DF_FILE_TOTAL_AMOUNT.format(fileAmountDebitTotal).replace(".", "");
        theFileControlRecord.setBlockCount(blockCountFormatted);
        theFileControlRecord.setEntryAddendaCount(fileEntryAddendaCountFormatted);
        theFileControlRecord.setEntryHash(fileEntryHashFormatted);
        theFileControlRecord.setTotalCreditEntryDollarAmt(totalCreditEntryDollarAmount);
        theFileControlRecord.setTotalDebitEntryDollarAmt(fileAmountDebitTotalFormatted);
        theFileControlRecord.setFillerRows(fillerRows);
        return theFileControlRecord;
    }

    private void writeToFile(String outputFileName, NachaFileRecord theNachaFileRecord)
            throws IOException, URISyntaxException {
        List<String> allRowsToWrite = theNachaFileRecord.getDataToWrite();
        FileUtils.writeFileToSystem(getOutputName().toString(), allRowsToWrite, StandardCharsets.UTF_8.displayName());
        LOGGER.debug("Done building file of account records.");
    }

    private void createEmptyFile() {
        Path path = getOutputName();
        // Use relative path for Unix systems
        File f = new File(path.toString());
        f.getParentFile().mkdirs();
        try {
            f.createNewFile();
        }
        catch (IOException e) {
            LOGGER.error("[{}]", e.getMessage());
        }
    }

    private Path getOutputName() {
        StringBuilder sb = new StringBuilder();
        sb.append(constants.OUTPUT_FOLDER);
        sb.append(constants.PROPERTY_TXT_EXPORT_FILE_PATH);

        Path output = Paths.get(sb.toString());
        return output;
    }
}
