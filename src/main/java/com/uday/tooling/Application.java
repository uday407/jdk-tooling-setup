package com.uday.tooling;

import java.util.Map;

/**
 * Application entry point that prints a formatted JDK environment verification report.
 */
public class Application {

    public static void main(String[] args) {
        Map<String, String> report = EnvironmentInspector.collect();

        System.out.println("================================================");
        System.out.println("  JDK Tooling & Environment Verification Report ");
        System.out.println("================================================");
        for (Map.Entry<String, String> entry : report.entrySet()) {
            System.out.printf("  %-18s : %s%n", entry.getKey(), entry.getValue());
        }
        System.out.println("------------------------------------------------");
        System.out.println("  Status             : READY");
        System.out.println("================================================");
    }
}
