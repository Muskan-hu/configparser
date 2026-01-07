package com.example.configparser.config;

import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.*;

@Component
public class ConfigStore {

    private Map<String, Map<String, Object>> configData = new HashMap<>();

    public ConfigStore() {
        loadConfig();
    }

    private void loadConfig() {
        try {
            InputStream is = getClass().getClassLoader().getResourceAsStream("config/services.conf"); // your .conf file
            if (is == null) {
                throw new RuntimeException("Config file not found!");
            }

            BufferedReader reader = new BufferedReader(new InputStreamReader(is));
            String line;
            String currentSection = null;
            Map<String, Object> sectionMap = null;

            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;

                if (!line.contains("=")) {
                    // New section
                    if (currentSection != null && sectionMap != null) {
                        configData.put(currentSection, sectionMap);
                    }
                    currentSection = line;
                    sectionMap = new HashMap<>();
                } else {
                    String[] parts = line.split("=", 2);
                    String key = parts[0].trim();
                    String value = parts[1].trim();

                    // Store as array if key is "topic"
                    if (key.equalsIgnoreCase("topic")) {
                        String[] topics = value.split("\\s*,\\s*");
                        sectionMap.put(key, Arrays.asList(topics));
                    } else {
                        sectionMap.put(key, value);
                    }
                }
            }

            if (currentSection != null && sectionMap != null) {
                configData.put(currentSection, sectionMap);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public Map<String, Map<String, Object>> getConfigData() {
        return configData;
    }

    public Map<String, Object> getServiceConfig(String serviceName) {
        return configData.get(serviceName);
    }
}
