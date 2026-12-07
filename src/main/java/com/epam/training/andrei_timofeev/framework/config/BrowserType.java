package com.epam.training.andrei_timofeev.framework.config;

public enum BrowserType {
    CHROME, FIREFOX;

    public static BrowserType from(String name) {
        try {
            return valueOf(name.trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Unsupported browser: " + name + " (use chrome or firefox)");
        }
    }
}