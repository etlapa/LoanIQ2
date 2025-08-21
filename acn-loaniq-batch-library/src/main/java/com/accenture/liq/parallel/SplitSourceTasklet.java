package com.accenture.liq.parallel;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.lang.invoke.MethodHandles;
import java.nio.charset.StandardCharsets;
import java.util.List;

import org.apache.commons.io.FilenameUtils;
import org.apache.commons.io.IOUtils;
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
import com.accenture.liq.steps.SetupBatchBean;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;

import lombok.Setter;

@Setter
@Component
public class SplitSourceTasklet<T> implements Tasklet, InitializingBean {
    private static final Logger LOGGER = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());

    @Value("${app.batch.partitions}")
    private int PARTITIONS;

    @Autowired
    private Constants constants;

    @Autowired
    private SetupBatchBean setupBatchBean;

    @Override
    public void afterPropertiesSet() throws Exception {
    }

    @Override
    public RepeatStatus execute(StepContribution contribution, ChunkContext chunkContext) throws Exception {

        LOGGER.debug("Splitting source file...");

        splitSourceFile();

        LOGGER.debug("Splitting completed!");

        return RepeatStatus.FINISHED;
    }

    public void splitSourceFile() {
        XmlMapper xmlMapper = new XmlMapper();

        String xmlResponse = readContent();

        try {
            List<T> rows = xmlMapper.readValue(xmlResponse, new TypeReference<List<T>>() {
            });
            saveNewFiles(rows);
        } catch (JsonProcessingException e) {
            LOGGER.error("Empty response or wrong XML received (XML Unmarshalling Error). [{}]", e.getMessage());
            LOGGER.error("XML received: [{}]", xmlResponse, e.getMessage());
        } catch (IOException e) {
            LOGGER.error("Error trying to read xmlResponse: [{}]. [{}]", xmlResponse, e.getMessage());
        }
    }

    private void saveNewFiles(List<T> rows) throws JsonProcessingException {
        if (!rows.isEmpty()) {
            List<List<T>> partitions = new CustomPartition<T>(rows, PARTITIONS);

            int totalItems = 0;
            for (List<T> items : partitions) {
                totalItems += items.size();
                String fileContent = "";
                fileContent = serializeItems(items);
                saveFile(fileContent);
            }
            LOGGER.debug("**********************************");
            LOGGER.debug("Total files: [{}]", partitions.size());
            LOGGER.debug("Total items: [{}]", totalItems);
            LOGGER.debug("**********************************");
        }
    }

    private String serializeItems(List<T> items) throws JsonProcessingException {
        XmlMapper xmlMapper = new XmlMapper();
        String serializedItems = xmlMapper.writeValueAsString(items);
        serializedItems = fixHardcodeNode(serializedItems);
        return serializedItems;
    }

    /**
     * Fixing the hardcoded value from XmlSerializerProvider._startRootArray
     * (dependency: Jackson v2.8.7)
     * 
     * @param serializedItems
     * @return
     */
    private String fixHardcodeNode(String serializedItems) {
        String customName = setupBatchBean.getRootNodeName();
        serializedItems = serializedItems.replace("<item>", "<" + customName + ">");
        serializedItems = serializedItems.replace("</item>", "</" + customName + ">");
        return serializedItems;
    }

    private void saveFile(String content) {
        String ext = FilenameUtils.getExtension(constants.PROPERTY_XML_SOURCE_FILE_PATH);
        String filePath = constants.INPUT_FOLDER + setupBatchBean.getTmpFolderName() + File.separator
                + System.nanoTime() + "." + ext;
        File file = new File(filePath);

        File parentDir = file.getParentFile();
        if (!parentDir.exists()) {
            parentDir.mkdirs();
        }

        try (OutputStreamWriter writer = new OutputStreamWriter(new FileOutputStream(file), StandardCharsets.UTF_8)) {
            writer.write(content);
        } catch (IOException ioe) {
            LOGGER.debug("Writing temporary file failed. See log for details.", ioe.getLocalizedMessage());
        }
    }

    private String readContent() {
        String content = null;
        String pathFile = constants.INPUT_FOLDER + constants.PROPERTY_XML_SOURCE_FILE_PATH;
        File file = new File(pathFile);
        try (InputStream fis = new FileInputStream(file)) {
            content = IOUtils.toString(fis, StandardCharsets.UTF_8.name());
        } catch (IOException e) {
            LOGGER.error("Error trying to read [{}] content. [{}]", pathFile, e.getMessage());
        }
        return content;
    }
}
