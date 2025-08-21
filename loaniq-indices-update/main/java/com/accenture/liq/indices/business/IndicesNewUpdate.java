package com.accenture.liq.indices.business;

import java.io.BufferedOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.invoke.MethodHandles;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.accenture.liq.indices.constants.IndicesConstants;
import com.accenture.liq.utils.LoanIQService;
import com.accenture.liq.utils.XMLWrapper;

@Component
public class IndicesNewUpdate {

    private static final Logger LOGGER = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());
    private static final Integer BEGIN_AT_ZERO = 0;
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("MMdduuuu");

    @Autowired
    private InterfaceConfiguration configuration;

    @Autowired
    private LoanIQService loanIQService;

    /**
     * Creates API messages, sends the calls, and generates reports.
     * APICallServerRequest
     * 
     * @param theApiCallServerRequest
     * @param inputFilePath
     * @param outputFileNamePrefix
     */
    public void insertNewIndices() {

        int successCount = BEGIN_AT_ZERO;
        int failureCount = BEGIN_AT_ZERO;
        String reportMessage = "";
        StringBuilder report = new StringBuilder();
        List<String> messageList = new ArrayList<>();
        IndicesConstants constants = new IndicesConstants();
        Map<String, String> baseRateCodes = constants.getBaseRateCodes();
        Map<String, String[]> baseRateRepricing = constants.getBaseRateRepricing();
        try {
            Map<String, Object[]> rateData = readRates(configuration.getInputFilePath(), baseRateCodes);
            messageList = createUpdateFundingRatesMessage(rateData, baseRateCodes, baseRateRepricing);
        } catch (IOException ioe) {
            String readFailure = "Reading input failed.";
            LOGGER.debug("{}, IOException : {} ", readFailure, ioe.getLocalizedMessage());
            report.append(readFailure);
        }
        for (String message : messageList) {
            XMLWrapper apiCallResponse = loanIQService.callCustomApi(message);
            if (apiCallResponse.isSuccessResponse()) {
                successCount++;
            } else {
                failureCount++;
            }
            reportMessage = message + "\n" + apiCallResponse;
            report.append(reportMessage);
        }
        // Create report file using the original input with a success/failure
        // flag
        String updateComplete = "Loan Indices Base Rate Update Complete: \nSucceeded: " + successCount + "\nFailed: "
                + failureCount;
        report.append(updateComplete);
        generateReport(report.toString(), configuration.getOutputFileNamePrefix());
    }

    /**
     * Creates an output report file based on the API call results.
     * 
     * @param report
     * @param outputFileNamePrefix
     */
    private void generateReport(String report, String outputFileNamePrefix) {
        byte data[];
        StringBuilder fileNameReport = new StringBuilder(outputFileNamePrefix);
        fileNameReport.append(LocalDate.now().format(DATE_FORMATTER));
        fileNameReport.append(".txt");
        LOGGER.debug("fileNameReport : {}", fileNameReport.toString());
        Path filePath = Paths.get(fileNameReport.toString());
        LOGGER.debug("Begin building file of account records.");
        try (OutputStream writer = new BufferedOutputStream(Files.newOutputStream(filePath, StandardOpenOption.CREATE,
                StandardOpenOption.TRUNCATE_EXISTING, StandardOpenOption.WRITE))) {
            data = report.getBytes();
            writer.write(data, 0, data.length);
        } catch (IOException ioe) {
            String reportFailed = "Writing report failed. See log for details.";
            LOGGER.debug("{}, IOException : {} ", reportFailed, ioe.getLocalizedMessage());
        }
    }

    /**
     * @param inputFilePath
     * @return A map containing object arrays of the incoming string data
     */
    private static Map<String, Object[]> readRates(String inputFilePath, Map<String, String> baseRateCodes)
            throws IOException {
        Integer index = BEGIN_AT_ZERO;
        String[] inputSplit = null;
        Map<String, Object[]> output = new HashMap<>();
        File file = new File(inputFilePath);
        Scanner scanner = new Scanner(file);
        scanner.useDelimiter("\r\n");
        while (scanner.hasNext()) {
            String inputLine = scanner.next().trim();
            if (inputLine.isEmpty()) {
                LOGGER.debug("Input Empty : {} Input file empty, check file.");
            } else {
                inputSplit = inputLine.split("\\|");
                if (baseRateCodes.containsKey(inputSplit[0])) {
                    output.put(index.toString(), inputSplit);
                    index++;
                } else {
                    continue;
                }
            }
        }
        scanner.close();
        return output;
    }

    /**
     * TODO: refactor these messages
     * @param data
     * @return A list containing string representations of the XML message to
     *         send to the API.
     */
    private List<String> createUpdateFundingRatesMessage(Map<String, Object[]> data, Map<String, String> baseRateCodes,
            Map<String, String[]> baseRateRepricing) {
        List<String> out = new ArrayList<>();
        StringBuilder messageText = new StringBuilder();
        Set<String> keyset = data.keySet();
        for (String key : keyset) {
            Object[] objArr = data.get(key);
            // These two tickers have two codes. This will include the messages
            // for them.
            if (objArr[0].equals("US0001M Index") | objArr[0].equals("EUR001M Index")) {
                messageText.append("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n");
                messageText.append("<!DOCTYPE UpdateFundingRate SYSTEM \"UpdateFundingRate.dtd\">\n");
                messageText.append("<UpdateFundingRate \n");
                messageText.append("version=\"1.0\" \n");
                messageText.append("baseRate=\"00012\" \n");
                messageText.append("currency=\"").append(objArr[3]).append("\" \n");
                messageText.append("repricingFrequency=\"\" \n");
                messageText.append("fundingDesk=\"USA\" \n");
                messageText.append("effectiveDate=\"").append(objArr[5]).append("\" \n");
                messageText.append("rate=\"").append(objArr[6]).append("\">\n");
                messageText.append("</UpdateFundingRate>");
                out.add(messageText.toString());
            }
            // Get the repricing frequencies for each base rate ticker
            // (objArr[0]).
            String[] frequencies = baseRateRepricing.get(objArr[0]);
            for (String repricingFrequency : frequencies) {
                messageText.append("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n");
                messageText.append("<!DOCTYPE UpdateFundingRate SYSTEM \"UpdateFundingRate.dtd\">\n");
                messageText.append("<UpdateFundingRate \n");
                messageText.append("version=\"1.0\" \n");
                messageText.append("baseRate=\"").append(baseRateCodes.get(objArr[0])).append("\" \n");
                messageText.append("currency=\"").append(objArr[3]).append("\" \n");
                messageText.append("repricingFrequency=\"").append(repricingFrequency).append("\" \n");
                messageText.append("fundingDesk=\"USA\" \n");
                messageText.append("effectiveDate=\"").append(objArr[5]).append("\" \n");
                messageText.append("rate=\"").append(objArr[6]).append("\">\n");
                messageText.append("</UpdateFundingRate>");
                out.add(messageText.toString());
            }
        }
        return out;
    }

}
