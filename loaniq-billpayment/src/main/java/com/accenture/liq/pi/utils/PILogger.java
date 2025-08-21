package com.accenture.liq.pi.utils;

import java.lang.invoke.MethodHandles;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import lombok.Getter;

@Getter
@Component
public class PILogger {
    private static final Logger LOGGER = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());
    private static final String LOGGER_PARAM = "{}";
    private static final String STRING_FORMAT_PARAM = "%s";
    private Map<Long, List<String>> successMessages = new HashMap<>();
    private Map<Long, List<String>> failureMessages = new HashMap<>();

    public void addSuccessMsg(String message, Object... strings) {
        addMessages(successMessages, message, strings);
    }

    public void addFailureMsg(String message, Object... strings) {
        addMessages(failureMessages, message, strings);
    }

    public String getSuccessAsString() {
        return getMessagesAsString(successMessages);
    }

    public String getFailuresAsString() {
        return getMessagesAsString(failureMessages);
    }

    public boolean containSuccess() {
        return !successMessages.isEmpty();
    }

    public boolean containFailures() {
        return !failureMessages.isEmpty();
    }

    private void addMessages(Map<Long, List<String>> threadMessages, String message, Object[] strings) {
        if (StringUtils.isNotBlank(message)) {
            message = message.replace(LOGGER_PARAM, STRING_FORMAT_PARAM);
            message = String.format(message, strings);
            Long threadId = Thread.currentThread().getId();
            List<String> currentList = new ArrayList<>();
            if (threadMessages.containsKey(threadId)) {
                currentList = threadMessages.get(threadId);
            } else {
                threadMessages.put(threadId, currentList);
            }
            currentList.add(message);
            LOGGER.debug(message, strings);
        }
    }

    private String getMessagesAsString(Map<Long, List<String>> threadMessages) {
        String messages = "";
        for (Entry<Long, List<String>> entry : threadMessages.entrySet()) {
            StringBuilder sb = new StringBuilder();
            sb.append(PIConstants.NEW_LINE);
            sb.append("Thread ID: [");
            sb.append(entry.getKey());
            sb.append("]");
            sb.append(PIConstants.NEW_LINE);
            entry.getValue().add(0, sb.toString());
            messages = messages + String.join(PIConstants.NEW_LINE, entry.getValue());
        }
        return messages;
    }
}
