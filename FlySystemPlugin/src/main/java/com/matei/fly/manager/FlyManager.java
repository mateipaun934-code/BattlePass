package com.matei.fly.manager;

import com.matei.fly.FlySystemPlugin;
import com.matei.fly.util.ColorUtil;
import com.matei.fly.util.TimeUtil;
import org.bukkit.entity.Player;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/**
 * Manager pentru sistemul de zbor
 */
public class FlyManager {
    
    private final FlySystemPlugin plugin;
    private final PlaytimeManager playtimeManager;
    private final Map<UUID, Long> flyTimeRemaining = new HashMap<>();
    private final Map<UUID, Boolean> isFlying = new HashMap<>();
    private final int durataSingliFlySecunde;
    
    public FlyManager(FlySystemPlugin plugin, PlaytimeManager playtimeManager) {
        this.plugin = plugin;
        this.playtimeManager = playtimeManager;
        this.durataSingliFlySecunde = plugin.getConfig().getInt("fly.durata_fly_ore");
    }
    
    /**
     * Activează/Dezactivează zborul pentru jucător
     */
    public void toggleFly(Player player) {
        UUID uuid = player.getUniqueId();
        long flyTime = getFlyTimeRemaining(uuid);
        
        if (flyTime <= 0) {
            String msg = plugin.getConfig().getString("fly.mesaje.nu_ai_fly");
            long secondsNeeded = playtimeManager.getSecondsUntilReward(player);
            
            if (secondsNeeded > 0) {
                String timeNeeded = playtimeManager.formatPlaytime(secondsNeeded);
                msg = plugin.getConfig().getString("fly.mesaje.ai_nevoie_mai_mult_timp")
                        .replace("{ore}", String.valueOf(secondsNeeded / 3600))
                        .replace("{minute}", String.valueOf((secondsNeeded % 3600) / 60))
                        .replace("{secunde}", String.valueOf(secondsNeeded % 60));
            }
            
            player.sendMessage(ColorUtil.translate(msg));
            player.setAllowFlight(false);
            isFlying.put(uuid, false);
            return;
        }
        
        boolean currentlyFlying = isFlying.getOrDefault(uuid, false);
        boolean newFlyState = !currentlyFlying;
        
        player.setAllowFlight(newFlyState);
        player.setFlying(newFlyState);
        isFlying.put(uuid, newFlyState);
        
        if (newFlyState) {
            player.sendMessage(ColorUtil.translate(plugin.getConfig().getString("fly.mesaje.fly_activat")));
        } else {
            player.sendMessage(ColorUtil.translate(plugin.getConfig().getString("fly.mesaje.fly_dezactivat")));
        }
    }
    
    /**
     * Dă recompensa de fly (+1 oră)
     */
    public void giveFlyReward(Player player) {
        UUID uuid = player.getUniqueId();
        flyTimeRemaining.put(uuid, (long) durataSingliFlySecunde);
        
        String msg = plugin.getConfig().getString("fly.mesaje.ai_castigat_fly");
        player.sendMessage(ColorUtil.translate(msg));
    }
    
    /**
     * Obține timp de zbor rămas (în secunde)
     */
    public long getFlyTimeRemaining(UUID uuid) {
        long remaining = flyTimeRemaining.getOrDefault(uuid, 0L);
        
        if (remaining > 0) {
            // Decrementează cu fiecare verificare (logic în listener)
            return remaining;
        }
        
        return 0;
    }
    
    /**
     * Decrementează timul de zbor
     */
    public void decrementFlyTime(Player player) {
        UUID uuid = player.getUniqueId();
        long current = getFlyTimeRemaining(uuid);
        
        if (current > 0) {
            flyTimeRemaining.put(uuid, current - 1);
            
            // Verific dacă a expirat
            if (getFlyTimeRemaining(uuid) <= 0) {
                player.setAllowFlight(false);
                player.setFlying(false);
                isFlying.put(uuid, false);
                
                String msg = plugin.getConfig().getString("fly.mesaje.fly_expired");
                player.sendMessage(ColorUtil.translate(msg));
                
                flyTimeRemaining.put(uuid, 0L);
            }
        }
    }
    
    /**
     * Verifică dacă jucătorul are recompensă neutilizată
     */
    public boolean hasUnusedFlyReward(Player player) {
        return getFlyTimeRemaining(player.getUniqueId()) > 0;
    }
    
    /**
     * Afișează status-ul în actionbar
     */
    public void showActionBar(Player player) {
        UUID uuid = player.getUniqueId();
        long flyTime = getFlyTimeRemaining(uuid);
        long playtime = playtimeManager.getPlaytime(uuid);
        
        if (flyTime > 0) {
            decrementFlyTime(player);
            
            long ore = flyTime / 3600;
            long minute = (flyTime % 3600) / 60;
            long secunde = flyTime % 60;
            
            String msg = plugin.getConfig().getString("fly.mesaje.fly_time_remaining")
                    .replace("{ore}", String.valueOf(ore))
                    .replace("{minute}", String.valueOf(minute))
                    .replace("{secunde}", String.valueOf(secunde));
            
            player.sendActionBar(ColorUtil.translate(msg));
        } else {
            long ore = playtime / 3600;
            long minute = (playtime % 3600) / 60;
            long secunde = playtime % 60;
            
            String msg = plugin.getConfig().getString("fly.mesaje.playtime_info")
                    .replace("{ore}", String.valueOf(ore))
                    .replace("{minute}", String.valueOf(minute))
                    .replace("{secunde}", String.valueOf(secunde));
            
            player.sendActionBar(ColorUtil.translate(msg));
        }
    }
    
    /**
     * Afișează status complet în chat
     */
    public void showStatus(Player player) {
        UUID uuid = player.getUniqueId();
        long flyTime = getFlyTimeRemaining(uuid);
        long playtime = playtimeManager.getPlaytime(uuid);
        
        player.sendMessage(ColorUtil.translate("§6╔═══════════════════════════════════╗"));
        player.sendMessage(ColorUtil.translate("§6║   FLY SYSTEM STATUS              ║"));
        player.sendMessage(ColorUtil.translate("§6╚═══════════════════════════════════╝"));
        
        if (flyTime > 0) {
            long ore = flyTime / 3600;
            long minute = (flyTime % 3600) / 60;
            long secunde = flyTime % 60;
            player.sendMessage(ColorUtil.translate("§e✈️  Zbor rămas: §6" + ore + "h " + minute + "m " + secunde + "s"));
        } else {
            player.sendMessage(ColorUtil.translate("§c✘ Fără timp de zbor disponibil"));
        }
        
        long ore = playtime / 3600;
        long minute = (playtime % 3600) / 60;
        long secunde = playtime % 60;
        player.sendMessage(ColorUtil.translate("§e⏱️  Playtime: §6" + ore + "h " + minute + "m " + secunde + "s"));
        
        long secondsNeeded = playtimeManager.getSecondsUntilReward(player);
        if (secondsNeeded > 0) {
            long ore2 = secondsNeeded / 3600;
            long minute2 = (secondsNeeded % 3600) / 60;
            long secunde2 = secondsNeeded % 60;
            player.sendMessage(ColorUtil.translate("§e📍 Până la fly: §6" + ore2 + "h " + minute2 + "m " + secunde2 + "s"));
        } else {
            player.sendMessage(ColorUtil.translate("§a✓ Ai nevoie de recompensă!"));
        }
        
        player.sendMessage(ColorUtil.translate("§6╚═══════════════════════════════════╝"));
    }
}
