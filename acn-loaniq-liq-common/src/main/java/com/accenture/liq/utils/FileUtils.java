package com.accenture.liq.utils;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.UnsupportedEncodingException;
import java.io.Writer;
import java.lang.invoke.MethodHandles;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Comparator;
import java.util.List;
import java.util.SortedSet;
import java.util.TreeSet;
import java.util.function.Function;
import java.util.stream.Stream;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

//TODO: review this class, probably is not used
/**
 * This is a library so do not catch any exceptions in any FileUtils code. Throw
 * the exception and allow the client to decide how to handle the situation.
 */
public class FileUtils {

    private static final Logger LOGGER = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());
    // private static final int BUFFER_SIZE_4K = 4096; // 4KB
    // private static final int BUFFER_SIZE_8K = 8192; // 8KB

    public static final Function<String, URI> getFileURI = aPath -> FileSystems.getDefault().getPath(aPath)
            .toAbsolutePath().toUri();

    /**
     * Using the inputFileMask, lists files in the inputFolder, and then sorts
     * based on last modified date.
     * 
     * @param inputFolder
     * @param inputFileMask
     * @return File handle to last modified file that matches the mask, or null.
     */
    public static final File findLatestFile(String inputFolder, final String inputFileMask) {
        LOGGER.debug("findLatestFile() . inputFolder : _{}_ ", inputFolder);
        LOGGER.debug("findLatestFile() . inputFileMask : _{}_ ", inputFileMask);
        SortedSet<File> modificationOrder = new TreeSet<>(new Comparator<File>() {
            @Override
            public int compare(File firstFile, File secondFile) {
                return firstFile.toURI().compareTo(secondFile.toURI());
            }
        });
        File theNewestFile = null;
        URI theUri = getFileURI.apply(inputFolder);
        LOGGER.debug("findLatestFile() . theUri : _{}_ ", theUri);
        File inputDir = Paths.get(theUri).toFile();
        File[] listOfFiles = inputDir.listFiles(new FilenameFilter() {
            @Override
            public boolean accept(File dir, String name) {
                return name.toLowerCase().startsWith(inputFileMask.toLowerCase());
            }
        });
        LOGGER.debug("findLatestFile() . listOfFiles : _{}_ ", (listOfFiles == null ? "NULL" : listOfFiles.toString()));
        if (null != listOfFiles && listOfFiles.length > 0) {
            LOGGER.debug("findLatestFile() . Looking for latest file with prefix {}", inputFileMask);
            for (File curFile : listOfFiles) {
                LOGGER.debug("findLatestFile() . curFile : {}", curFile);
                modificationOrder.add(curFile);
            }
            File lastFile = modificationOrder.last();
            LOGGER.debug("findLatestFile() . lastFile : {}", lastFile);
            LOGGER.debug("findLatestFile() . lastFile.toURI() :  {}", lastFile.toURI());
            theNewestFile = new File(modificationOrder.last().toURI());
        }
        LOGGER.debug("findLatestFile() . theNewestFile : _{}_ ",
                (theNewestFile == null ? "NULL" : theNewestFile.toString()));
        return theNewestFile;
    }

    /**
     * Read in a file as Stream<String> for processing
     * 
     * @param aFileName
     * @return Stream<String>
     * @throws IOException
     * @throws URISyntaxException
     */
    public static final Stream<String> readFileAsStream(String aFileName) throws IOException, URISyntaxException {
        URI theUri = getFileURI.apply(aFileName);
        return Files.lines(Paths.get(theUri.toString()));
    }

    /**
     * Writes to the outputFile theReportData passed in. Does not append to the
     * file. This will overwrite any existing file.
     * 
     * @param outputFile
     * @param theReportData
     * @param APPEND
     *            boolean
     * @throws IOException
     * @throws URISyntaxException
     */
    public static final void writeReportToFile(String theOutputFile, String theReportData, boolean APPEND)
            throws IOException, URISyntaxException {
        LOGGER.debug("theOutputFile : {}", theOutputFile);
        URI theUri = getFileURI.apply(theOutputFile);
        FileWriter writer = new FileWriter(new File(theUri), APPEND);
        char[] data = theReportData.toCharArray();
        writer.write(data, 0, data.length);
        writer.close();
    }

    /**
     * @param outputDirectoryAndFileName
     * @param allRecords
     * @param encoding
     *            (Cp437 for CIF, e.g.)
     * @throws IOException
     * @throws URISyntaxException
     */
    public static final void writeFileToSystemFromStringList(String outputDirectoryAndFileName, List<String> allRecords,
            String encoding) throws IOException, URISyntaxException {
        URI theUri = getFileURI.apply(outputDirectoryAndFileName);
        Writer writer = new OutputStreamWriter(new FileOutputStream(new File(theUri)), encoding);
        PrintWriter printWriter = new PrintWriter(writer);
        String newLineSeparator = System.getProperty("line.separator");
        allRecords.forEach((s) -> printWriter.write(s + newLineSeparator));
        printWriter.flush();
        printWriter.close();
    }

    /**
     * @param outputDirectoryAndFileName
     * @param allRecords
     * @param encoding
     *            (Cp437 for CIF, e.g.)
     * @throws FileNotFoundException
     * @throws UnsupportedEncodingException
     * @throws URISyntaxException
     */
    public static final void writeFileToSystem(String outputDirectoryAndFileName, List<String> allRecords,
            String encoding) throws UnsupportedEncodingException, FileNotFoundException, URISyntaxException {
        String newLineSeparator = System.getProperty("line.separator");
        URI theUri = getFileURI.apply(outputDirectoryAndFileName);
        Writer writer = new OutputStreamWriter(new FileOutputStream(new File(theUri)), encoding);
        PrintWriter printWriter = new PrintWriter(writer);
        allRecords.forEach((s) -> printWriter.write(s + newLineSeparator));
        printWriter.flush();
        printWriter.close();
    }

    /**
     * @param aFileName
     *            full path and file name to be read
     * @return byte[] of the data contained in the binary file
     * @throws IOException
     */
    byte[] readSmallBinaryFile(String aFileName) throws IOException {
        URI theUri = getFileURI.apply(aFileName);
        Path path = Paths.get(theUri.toString());
        return Files.readAllBytes(path);
    }

    /**
     * @param aByteArray
     * @param aFileName
     *            the full path and file name to be written
     * @throws IOException
     */
    public void writeSmallBinaryFile(byte[] aByteArray, String aFileName) throws IOException {
        URI theUri = getFileURI.apply(aFileName);
        Path path = Paths.get(theUri.toString());
        Files.write(path, aByteArray); // creates, overwrites
    }

}
