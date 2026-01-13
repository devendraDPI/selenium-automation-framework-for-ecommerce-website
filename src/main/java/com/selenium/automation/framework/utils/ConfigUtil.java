package com.selenium.automation.framework.utils;

import java.io.InputStream;

import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

public class ConfigUtil {
    private static JsonNode config;

    public static JsonNode getConfig() {
        if (config == null) {
            try {
                ObjectMapper mapper = new ObjectMapper();
                InputStream is = ConfigUtil.class
                        .getClassLoader()
                        .getResourceAsStream("config.json");
                if (is == null) {
                    throw new RuntimeException("config.json not found");
                }
                config = mapper.readTree(is);
            } catch (Exception e) {
                throw new RuntimeException("Failed to load config.json", e);
            }
        }
        return config;
    }
}
