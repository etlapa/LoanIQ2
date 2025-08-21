package com.accenture.liq.fxrates.execution;

import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.nio.file.FileSystems;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;
import java.util.SortedSet;
import java.util.TreeSet;
import java.util.function.Function;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.item.ItemReader;
import org.springframework.stereotype.Component;

import com.accenture.liq.constants.Constants;

@Component("fxRateBatchReader")
public class FXRateFileReader implements ItemReader<String> {

    private static final Logger LOGGER = LoggerFactory.getLogger(FXRateFileReader.class);
    private static final Function<String, URI> getFileURI = aPath -> FileSystems.getDefault().getPath(aPath)
            .toAbsolutePath().toUri();
    private List<String> fxRateRecords = new ArrayList<>();
    private int lastRecord = 0;
    
    public FXRateFileReader(Constants constants) {
        File latestFile = findLatestFileForReport(constants);
        processFile(latestFile);
    }

    public String read() {
        if (lastRecord < fxRateRecords.size()) {
            return fxRateRecords.get(lastRecord++);
        }
        return null;
    }

    private File findLatestFileForReport(Constants constants) {
        LOGGER.info("Finding Most Recent File From Directory: [{}]", constants.INPUT_FOLDER);
        SortedSet<File> modificationOrder = new TreeSet<>(Comparator.comparing(File::toURI));
        File theNewestFile = null;
        URI theUri = getFileURI.apply(constants.INPUT_FOLDER);
        File inputDir = Paths.get(theUri).toFile();
        File[] listOfFiles = inputDir.listFiles((dir, name) -> name.toLowerCase().startsWith(constants.SOURCE_FILE_PATH.toLowerCase()));
        if (null != listOfFiles && listOfFiles.length > 0) {
            modificationOrder.addAll(Arrays.asList(listOfFiles));
            theNewestFile = new File(modificationOrder.last().toURI());
        }
        return theNewestFile;
    }

    private void processFile(File latestFile) {
        try (Scanner scanner = new Scanner(latestFile)) {
            LOGGER.info("Processing File To CSV List");
            Pattern pattern = Pattern.compile("FXRATE", Pattern.MULTILINE);
            scanner.useDelimiter("\r\n");
            while (scanner.hasNext()) {
                StringBuilder sb = new StringBuilder();
                String currentLine = scanner.next();
                Matcher matcher = pattern.matcher(currentLine);
                if (matcher.find()) {
                    sb.append(currentLine).append(",");
                    String dateLine = scanner.next();
                    sb.append(dateLine).append(",");
                    scanner.next();
                    String rateLine = scanner.next();
                    sb.append(rateLine);
                    fxRateRecords.add(sb.toString());
                }
            }
        }
        catch (IOException ex) {
            LOGGER.error("Could not load file. {}", ex.getMessage());
        }
    }
}
