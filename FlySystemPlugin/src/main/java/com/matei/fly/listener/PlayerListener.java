package com.matei.fly.listener;

import com.matei.fly.FlySystemPlugin;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;

public class PlayerListener implements Listener {
    
    private final FlySystemPlugin plugin;
    
    public PlayerListener(FlySystemPlugin plugin) {
        this.plugin = plugin;
    }
    
    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {
        // Inițializează datele jucătorului
        plugin.getFlyManager().showActionBar(event.getPlayer());
    }
    
    @EventHandler
    public void onPlayerQuit(PlayerQuitEvent event) {
        // Dezactivează zborul la iesire
        event.getPlayer().setAllowFlight(false);
        event.getPlayer().setFlying(false);
    }
}
