package com.unimanager.observer;

import com.unimanager.util.LoggerUtil;

import java.util.logging.Logger;

public class NotificationService implements EventListener {
    private static final Logger logger = LoggerUtil.getLogger(NotificationService.class);

    @Override
    public void update(String eventType, String data) {
        String emoji = getEmojiForEventType(eventType);
        String message = String.format("%s %s - %s", emoji, eventType, data);
        
        logger.info(message);
        
        // In a real implementation, you would send actual notifications:
        sendEmailNotification(eventType, data);
        sendSMSNotification(eventType, data);
        logToFile(eventType, data);
    }

    private String getEmojiForEventType(String eventType) {
        return switch (eventType) {
            case "ENROLLMENT" -> "🎓";
            case "GRADING" -> "📊";
            case "SYSTEM" -> "⚙️";
            case "WARNING" -> "⚠️";
            case "ERROR" -> "❌";
            default -> "📢";
        };
    }

    private void sendEmailNotification(String eventType, String data) {
        // Simulate email sending
        logger.fine("📧 Email sent for " + eventType + ": " + data);
    }

    private void sendSMSNotification(String eventType, String data) {
        // Simulate SMS sending
        logger.fine("💬 SMS sent for " + eventType + ": " + data);
    }

    private void logToFile(String eventType, String data) {
        // Simulate file logging
        logger.fine("📝 Logged to file: " + eventType + " - " + data);
    }
}