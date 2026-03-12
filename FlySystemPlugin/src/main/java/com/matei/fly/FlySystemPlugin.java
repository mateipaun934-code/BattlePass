package com.matei.fly;

import com.matei.fly.manager.FlyManager;
import com.matei.fly.manager.PlaytimeManager;
import com.matei.fly.listener.PlayerListener;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

public class FlySystemPlugin extends JavaPlugin {
    
    private static FlySystemPlugin instance;
    private FlyManager flyManager;
    private PlaytimeManager playtimeManager;

    @Override
    public void onEnable() {
        instance = this;
        saveDefaultConfig();
        
        // Inițializează managerii
        playtimeManager = new PlaytimeManager(this);
        flyManager = new FlyManager(this, playtimeManager);
        
        // Înregistrează listenerul
        Bukkit.getPluginManager().registerEvents(new PlayerListener(this), this);
        
        // Înregistrează comenzile
        getCommand("fly").setExecutor((sender, cmd, label, args) -> {
            if (!(sender instanceof org.bukkit.entity.Player)) {
                sender.sendMessage("Doar jucătorii pot zbura!");
                return true;
            }
            org.bukkit.entity.Player player = (org.bukkit.entity.Player) sender;
            flyManager.toggleFly(player);
            return true;
        });
        
        getCommand("flystatus").setExecutor((sender, cmd, label, args) -> {
            if (!(sender instanceof org.bukkit.entity.Player)) {
                return true;
            }
            org.bukkit.entity.Player player = (org.bukkit.entity.Player) sender;
            flyManager.showStatus(player);
            return true;
        });
        
        // Task pentru a verifica și actualiza playtime-ul
        startPlaytimeChecker();
        
        // Task pentru a afișa status în actionbar
        startStatusDisplay();
        
        getLogger().info("╔═══════════════════════════════════╗");
        getLogger().info("║    FLY SYSTEM PLUGIN ACTIVAT!    ║");
        getLogger().info("║    Autor: matei                  ║");
        getLogger().info("║    1h pe server = 1h fly ✈️      ║");
        getLogger().info("╚═══════════════════════════════════╝");
    }

    @Override
    public void onDisable() {
        getLogger().info("Fly System Plugin s-a dezactivat!");
    }
    
    /**
     * Task pentru a verifica playtime și a da premii
     */
    private void startPlaytimeChecker() {
        getServer().getScheduler().runTaskTimer(this, () -> {
            Bukkit.getOnlinePlayers().forEach(player -> {
                playtimeManager.addPlaytime(player, 1);
                
                // Dacă jucătorul a atins 1 oră de playtime
                if (playtimeManager.hasEarnedFlyReward(player)) {
                    if (!flyManager.hasUnusedFlyReward(player)) {
                        // Dă recompensa
                        flyManager.giveFlyReward(player);
                        playtimeManager.resetPlaytime(player);
                    }
                }
            });
        }, 20L, 20L); // Fiecare secundă
    }
    
    /**
     * Task pentru a afișa status în actionbar
     */
    private void startStatusDisplay() {
        getServer().getScheduler().runTaskTimer(this, () -> {
            Bukkit.getOnlinePlayers().forEach(player -> {
                flyManager.showActionBar(player);
            });
        }, 0, 20L); // Fiecare secundă
    }

    public static FlySystemPlugin getInstance() {
        return instance;
    }

    public FlyManager getFlyManager() {
        return flyManager;
    }

    public PlaytimeManager getPlaytimeManager() {
        return playtimeManager;
    }
}
