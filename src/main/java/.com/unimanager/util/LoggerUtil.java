package com.unimanager.util;

import java.util.logging.*;

public class LoggerUtil {
    private static final String LOG_FORMAT = "%1$tY-%1$tm-%1$td %1$tH:%1$tM:%1$tS %4$-6s %2$s - %5$s%6$s%n";

    static {
        configureLogging();
    }

    private static void configureLogging() {
        try {
            Logger rootLogger = Logger.getLogger("");
            Handler[] handlers = rootLogger.getHandlers();
            
            for (Handler handler : handlers) {
                rootLogger.removeHandler(handler);
            }

            ConsoleHandler consoleHandler = new ConsoleHandler();
            consoleHandler.setFormatter(new SimpleFormatter() {
                @Override
                public String format(LogRecord record) {
                    return String.format(LOG_FORMAT,
                            record.getMillis(),
                            record.getLoggerName(),
                            record.getSourceClassName(),
                            record.getLevel().getName(),
                            record.getMessage(),
                            record.getThrown() != null ? "\n" + record.getThrown() : ""
                    );
                }
            });
            
            consoleHandler.setLevel(Level.ALL);
            rootLogger.addHandler(consoleHandler);
            rootLogger.setLevel(Level.INFO);
            
        } catch (Exception e) {
            System.err.println("Failed to configure logging: " + e.getMessage());
        }
    }

    public static Logger getLogger(Class<?> clazz) {
        return Logger.getLogger(clazz.getName());
    }

    public static void setLogLevel(Level level) {
        Logger rootLogger = Logger.getLogger("");
        rootLogger.setLevel(level);
        for (Handler handler : rootLogger.getHandlers()) {
            handler.setLevel(level);
        }
    }
}