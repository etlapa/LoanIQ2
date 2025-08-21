package com.accenture.loans.liq.db.config;

import java.io.IOException;
import java.lang.invoke.MethodHandles;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class BashService {
    private static final Logger LOGGER = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());
    private static final String PID = "PID";
    private static Integer PID_LOCATION = null;

    public void shutdown(Integer port) {
        List<String> pids = readPids(port);
        pids.forEach(pid -> kill(pid));
    }

    private void kill(String pid) {
        String[] cmd = {
                "sudo", "kill", "-9", pid
        };
        try {
            LOGGER.debug("Executing on linux/unix: [{}]", String.join(" ", cmd));
            Runtime.getRuntime().exec(cmd);
        }
        catch (IOException e) {
            LOGGER.error("An error has occured trying to kill the process (PID): [{}]", pid);
            LOGGER.error(e.getMessage());
        }
    }

    private List<String> readPids(Integer port) {
        String[] cmd = {
                "sudo", "lsof", "-n", "-i", ":" + port
        };
        List<String> outputLines = new ArrayList<String>();
        List<String> pids = new ArrayList<>();
        try {
            LOGGER.debug("Executing on linux/unix: [{}]", String.join(" ", cmd));
            Process process = Runtime.getRuntime().exec(cmd);
            try (Scanner scanner = new Scanner(process.getInputStream())) {
                Scanner s = scanner.useDelimiter("\\n");
                while (s.hasNext()) {
                    outputLines.add(s.next());
                }
            }
            pids = readOutput(outputLines);
        }
        catch (IOException e) {
            LOGGER.error("An error has occured trying to read pids from mariaDb service");
            LOGGER.error("[{}]", e.getMessage());
        }
        return pids;
    }

    private List<String> readOutput(List<String> outputLines) {
        List<String> pids = new ArrayList<>();
        if (!outputLines.isEmpty()) {
            PID_LOCATION = readLocation(outputLines.get(0));
            if (PID_LOCATION != null) {
                pids = addPids(outputLines);
            }
        }
        return pids;
    }

    private List<String> addPids(List<String> outputLines) {
        List<String> pids = new ArrayList<>();
        for (int i = 1; i < outputLines.size(); i++) {
            String line = outputLines.get(i);
            if (StringUtils.isNotBlank(line)) {
                String[] parts = line.replace("  ", " ").split(" ");
                if (PID_LOCATION != null && StringUtils.isNotBlank(parts[PID_LOCATION])) {
                    pids.add(parts[PID_LOCATION]);
                }
            }
        }
        return pids;
    }

    private Integer readLocation(String headerLine) {
        String[] parts = headerLine.replace("  ", " ").split(" ");
        Integer location = null;
        for (int i = 0; i < parts.length; i++) {
            if (StringUtils.isNotBlank(parts[i]) && parts[i].toUpperCase().equals(PID)) {
                location = i;
            }
        }
        return location;
    }
}
