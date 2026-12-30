package com.uday.tooling;

import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Collects runtime JDK, JVM, and host system diagnostics for environment verification.
 */
public final class EnvironmentInspector {

    private static final DateTimeFormatter TIMESTAMP_FORMAT =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss z");

    private EnvironmentInspector() {
    }

    public static Map<String, String> collect() {
        Map<String, String> details = new LinkedHashMap<>();
        details.put("Timestamp", ZonedDateTime.now().format(TIMESTAMP_FORMAT));
        details.put("Java Version", System.getProperty("java.version"));
        details.put("Java Vendor", System.getProperty("java.vendor"));
        details.put("Java Home", System.getProperty("java.home"));
        details.put("JVM Name", System.getProperty("java.vm.name"));
        details.put("Operating System", System.getProperty("os.name") + " (" + System.getProperty("os.arch") + ")");
        details.put("Working Directory", System.getProperty("user.dir"));
        return details;
    }
}
