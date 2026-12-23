package com.example.core;

/** Reads settings passed in by Maven (profiles or -D options). */
public final class Config {

    private Config() {
    }

    public static String uiBaseUrl() {
        return trimSlash(read("ui.baseUrl", "https://the-internet.herokuapp.com"));
    }

    public static String apiBaseUrl() {
        return trimSlash(read("api.baseUrl", "https://jsonplaceholder.typicode.com"));
    }

    public static String browser() {
        return read("browser", "chrome").toLowerCase();
    }

    private static String read(String key, String fallback) {
        String value = System.getProperty(key);
        return (value == null || value.isBlank()) ? fallback : value.trim();
    }

    private static String trimSlash(String url) {
        return url.endsWith("/") ? url.substring(0, url.length() - 1) : url;
    }
}
