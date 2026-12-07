package com.epam.training.andrei_timofeev.framework.config;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Duration;
import java.util.Properties;

public final class ConfigurationManager {

    private static final ConfigurationManager INSTANCE = new ConfigurationManager();
    private final Properties props = new Properties();

    private ConfigurationManager() {
        try (InputStream in = getClass().getClassLoader().getResourceAsStream("config.properties")) {
            if (in == null) {
                throw new IllegalStateException("config.properties not found on classpath");
            }
            props.load(in);
        } catch (IOException e) {
            throw new IllegalStateException("Cannot load config.properties", e);
        }
    }

    public static ConfigurationManager get() {
        return INSTANCE;
    }

    private String value(String key) {
        String v = System.getProperty(key, props.getProperty(key));
        if (v == null || v.isBlank()) {
            throw new IllegalStateException("Missing config property: " + key);
        }
        return v.trim();
    }

    public String baseUrl()           { return value("base.url"); }
    public String internetUrl()       { return value("internet.url"); }
    public String browser()           { return value("browser"); }
    public boolean headless()         { return Boolean.parseBoolean(value("headless")); }
    public int windowWidth()          { return Integer.parseInt(value("window.width")); }
    public int windowHeight()         { return Integer.parseInt(value("window.height")); }
    public Duration explicitTimeout() { return Duration.ofSeconds(Long.parseLong(value("timeout.explicit"))); }
    public Duration longTimeout()     { return Duration.ofSeconds(Long.parseLong(value("timeout.long"))); }
    public Duration cookiesTimeout()  { return Duration.ofSeconds(Long.parseLong(value("timeout.cookies"))); }
    public Duration pageLoadTimeout() { return Duration.ofSeconds(Long.parseLong(value("timeout.pageLoad"))); }
    public Path downloadDir()         { return Paths.get(value("download.dir")).toAbsolutePath(); }
    public Duration downloadTimeout() { return Duration.ofSeconds(Long.parseLong(value("timeout.download"))); }
}