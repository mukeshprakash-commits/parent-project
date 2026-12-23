package com.example.core;

import java.util.logging.Logger;

/** Shared logger factory so every module logs the same way. */
public final class AppLogger {

    private AppLogger() {
    }

    public static Logger get(Class<?> type) {
        return Logger.getLogger(type.getName());
    }
}
