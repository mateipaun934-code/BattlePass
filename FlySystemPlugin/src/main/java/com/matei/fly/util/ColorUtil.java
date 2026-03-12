package com.matei.fly.util;

import org.bukkit.ChatColor;

/**
 * Utilitate pentru colorarea mesajelor
 */
public class ColorUtil {
    
    public static String translate(String message) {
        return ChatColor.translateAlternateColorCodes('&', message);
    }
}
