package com.matei.fly.util;

/**
 * Utilitate pentru formatarea timpului
 */
public class TimeUtil {
    
    /**
     * Formatează secondele în format uman: 1h 30m 45s
     */
    public static String formatTime(long seconds) {
        long hours = seconds / 3600;
        long minutes = (seconds % 3600) / 60;
        long secs = seconds % 60;
        
        return String.format("%dh %dm %ds", hours, minutes, secs);
    }
}
