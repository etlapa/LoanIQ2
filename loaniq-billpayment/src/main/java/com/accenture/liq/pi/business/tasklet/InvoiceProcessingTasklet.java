package com.accenture.liq.pi.business.tasklet;

import static com.accenture.liq.constants.Constants.MAX_MINUTES;

import java.io.File;
import java.io.IOException;
import java.lang.invoke.MethodHandles;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.core.StepContribution;
import org.springframework.batch.core.scope.context.ChunkContext;
import org.springframework.batch.core.step.tasklet.Tasklet;
import org.springframework.batch.repeat.RepeatStatus;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.accenture.liq.constants.Constants;
import com.accenture.liq.mappers.invoice_payment.InvoicePaymentBean;
import com.accenture.liq.mappers.invoice_payment.InvoicePaymentFieldMapper;
import com.accenture.liq.pi.beans.InvoicePaymentRow;
import com.accenture.liq.pi.business.PIRecord;
import com.accenture.liq.pi.repository.InvoicePaymentJdbc;
import com.accenture.liq.pi.utils.PILogger;
import com.accenture.liq.utils.LoanIQService;
import com.accenture.liq.utils.XMLWrapper;

@Component
public class InvoiceProcessingTasklet implements Tasklet, InitializingBean {

    private static final Logger LOGGER = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());

    private static final String STATUS_CODE = "RELSD";
    private static final String INVOICE_PAYMENT_APPLICATION_LOGIC_RULE = "IFLPE";
    private static final String PAST_DUE_BILL_APPLICATION_LOGIC_RULE = "CURRNT";// OLDEST
    private static final String NONE = "NONE";
    private static final String USD = "USD";
    private static final String SYSTEM_SEPARATOR = System.getProperty("line.separator");

    @Value("${loan.iq.api_lock_release_time:#{60000}}")
    private int SLEEP_TIME;

    @Value("${app.batch.threads}")
    private int API_THREADS;

    @Autowired
    private Constants constants;

    @Autowired
    private InvoicePaymentJdbc invoicePaymentJdbc;

    @Autowired
    private LoanIQService loanIQService;

    @Autowired
    private PILogger piLogger;

    @Override
    public void afterPropertiesSet() throws Exception {
    }

    @Override
    public RepeatStatus execute(StepContribution contribution, ChunkContext chunkContext) throws Exception {

        LOGGER.debug("Invoice processing...");

        processInvoices();

        return RepeatStatus.FINISHED;
    }

    private void processInvoices() throws InterruptedException {

        ExecutorService executorService = Executors.newFixedThreadPool(API_THREADS);

        List<List<InvoicePaymentRow>> invoicesPerDeal = readInvoicesPerDeal();

        invoicesPerDeal.forEach(invoices -> executorService.execute(() -> processItems(invoices)));

        executorService.shutdown();
        executorService.awaitTermination(MAX_MINUTES * 10, TimeUnit.MINUTES);

    }

    private List<List<InvoicePaymentRow>> readInvoicesPerDeal() throws InterruptedException {
        Map<String, List<InvoicePaymentRow>> invoicesByDeal = new HashMap<>();
        List<InvoicePaymentRow> invoices = readInvoices();

        invoices.forEach(invoice -> {
            String deal = invoice.getDeal();
            if (!invoicesByDeal.containsKey(deal)) {
                invoicesByDeal.put(deal, new ArrayList<>());
            }
            invoicesByDeal.get(deal).add(invoice);
        });

        return new ArrayList<List<InvoicePaymentRow>>(invoicesByDeal.values());
    }

    private List<InvoicePaymentRow> readInvoices() throws InterruptedException {
        ExecutorService executorService = Executors.newFixedThreadPool(API_THREADS);
        List<InvoicePaymentRow> invoices = new ArrayList<>();

        List<PIRecord> inboundList = readSource();
        inboundList.forEach(inboundItem -> executorService.execute(() -> addInvoice(inboundItem, invoices)));

        executorService.shutdown();
        executorService.awaitTermination(MAX_MINUTES * 10, TimeUnit.MINUTES);

        return invoices;
    }

    /**
     * This method looks for a valid invoice according with the requested
     * amount. If for some reason, it's not found, a fake invoice is created to
     * be registered in the LoanIQ side (logs) by calling the API. A manual
     * tracking will be made for this "empty" cases
     * 
     * @param inboundItem
     * @param invoices
     */
    private void addInvoice(PIRecord inboundItem, List<InvoicePaymentRow> invoices) {
        String alias = inboundItem.getIdentifier();
        InvoicePaymentRow invoice = invoicePaymentJdbc.readInvoice(alias);

        if (invoice != null) {
            if (!isInvoiceFound(inboundItem, invoice)) {
                invoice.setInvoiceId("");// Removing ID to avoid payment
                invoice.setInvoiceAmount(inboundItem.getPaymentAmount());
            }
        } else {
            invoice = new InvoicePaymentRow();
            invoice.setInvoiceId("");
            invoice.setRemIntr(NONE);
            invoice.setCurrency(USD);
            invoice.setInvoiceAmount(inboundItem.getPaymentAmount());
        }
        // Effective date to be applied (input source)
        invoice.setEffectiveDate(inboundItem.getEffectiveDate());

        // An issue was found if spaces exist in Remittance Instructions
        if (StringUtils.isNoneBlank(invoice.getRemIntr())) {
            invoice.setRemIntr(invoice.getRemIntr().trim());
        } else {
            invoice.setRemIntr("");
        }

        invoices.add(invoice);
    }

    private void processItems(List<InvoicePaymentRow> invoices) {

        invoices.forEach(invoice -> {
            String message = createInvoiceMessage(invoice);
            XMLWrapper response = loanIQService.callCustomApi(message);
            logResponse(invoice, message, response);
            addDelay(response, invoice, invoices.size());
        });

    }

    /**
     * This method adds a delay if there is more than 1 invoice and the current
     * execution was success. This allows the Payment Application Locker from
     * LoanIQ to release the deal, otherwise the Deal could be locked. More
     * details at Jira BAU-14034
     * 
     * @param response
     * @param invoice
     * @param totalInvoices
     */
    private void addDelay(XMLWrapper response, InvoicePaymentRow invoice, int totalInvoices) {
        if (response.isSuccessResponse() && totalInvoices > 1) {
            try {
                LOGGER.debug("Delay added for deal: [{}]", invoice.getDeal());
                Thread.sleep(SLEEP_TIME);
            } catch (InterruptedException e) {
                LOGGER.debug("Error trying to sleep invoice payment for [{}]", invoice);
            }
        }
    }

    private void logResponse(InvoicePaymentRow invoiceRecord, String message, XMLWrapper response) {

        message = message.replace(SYSTEM_SEPARATOR, "");
        String responseMessage = formatResponse(response);

        if (response.isSuccessResponse()) {
            piLogger.addSuccessMsg("Invoice type: [{}]", invoiceRecord.getInvoiceType());
            piLogger.addSuccessMsg("Invoice record: [{}]", invoiceRecord);
            piLogger.addSuccessMsg("Request message: [{}]", message);
            piLogger.addSuccessMsg("Response message: [{}]", responseMessage);
            piLogger.addSuccessMsg("------------------------------");
            LOGGER.debug("Success: [{}]", response);
        } else {
            piLogger.addFailureMsg("Invoice type: [{}]", invoiceRecord.getInvoiceType());
            piLogger.addFailureMsg("Invoice record: [{}]", invoiceRecord);
            piLogger.addFailureMsg("Request message: [{}]", message);
            piLogger.addFailureMsg("Response message: [{}]", responseMessage);
            piLogger.addFailureMsg("------------------------------");
            LOGGER.debug("Failure: [{}]", response);
        }
    }

    private String formatResponse(XMLWrapper response) {
        String responseMessage = "";
        if (response != null) {
            if (response.getXmlResponse() != null) {
                responseMessage = response.getXmlResponse().replace(SYSTEM_SEPARATOR, "");
            } else if (response.getErrorResponse() != null) {
                responseMessage = response.getErrorResponse().replace(SYSTEM_SEPARATOR, "");
            }
        }
        return responseMessage;
    }

    private String createInvoiceMessage(InvoicePaymentRow invoiceRecord) {

        InvoicePaymentBean invoicePaymentBean = new InvoicePaymentBean();
        invoicePaymentBean.setInvoiceId(invoiceRecord.getInvoiceId());
        invoicePaymentBean.setEffectiveDate(invoiceRecord.getEffectiveDate());
        invoicePaymentBean.setPaymentAmount(invoiceRecord.getInvoiceAmount().toPlainString());
        invoicePaymentBean.setStatusCode(STATUS_CODE);
        invoicePaymentBean.setInvoicePaymentApplicationLogicRule(INVOICE_PAYMENT_APPLICATION_LOGIC_RULE);
        invoicePaymentBean.setPastDueBillApplicationLogicRule(PAST_DUE_BILL_APPLICATION_LOGIC_RULE);
        invoicePaymentBean.setBorrowerRemittanceInstruction(invoiceRecord.getRemIntr());
        invoicePaymentBean.setCurrency(invoiceRecord.getCurrency());

        String message = new InvoicePaymentFieldMapper(invoicePaymentBean).buildQuery();

        LOGGER.debug("Created message for InvoicePayment API (not called yet): [{}]", message);

        return message;
    }

    private boolean isInvoiceFound(PIRecord inboundItem, InvoicePaymentRow row) {
        boolean isFound = false;

        if (row.getInvoiceAmount().compareTo(inboundItem.getPaymentAmount()) == 0) {
            isFound = true;
        }

        return isFound;
    }

    private List<PIRecord> readSource() {
        String inputRootFolder = constants.INPUT_FOLDER;
        String inputFileName = constants.SOURCE_FILE_PATH;

        List<PIRecord> inboundList = new ArrayList<>();

        File inputFile = new File(inputRootFolder, inputFileName);
        LOGGER.debug("File folder {} \nand file {}", inputRootFolder, inputFileName);
        LOGGER.debug("Starting PI interface: -->");
        try (Scanner scanner = new Scanner(inputFile)) {
            scanner.useDelimiter("\r\n");
            LOGGER.debug("Scanning input file: -->");
            while (scanner.hasNext()) {
                String inboundMessage = scanner.next();
                inboundList.add(new PIRecord(inboundMessage));
            }
        } catch (IOException ioe) {
            LOGGER.error(ioe.getLocalizedMessage());
            LOGGER.error("Problem reading input file. {}", ioe.getLocalizedMessage());
        }
        return inboundList;
    }
}
