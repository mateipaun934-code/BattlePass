package com.matei.fly.manager;

import com.matei.fly.FlySystemPlugin;
import com.matei.fly.util.TimeUtil;
import org.bukkit.entity.Player;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/**
 * Manager pentru playtime-ul jucătorilor
 */
public class PlaytimeManager {
    
    private final FlySystemPlugin plugin;
    private final Map<UUID, Long> playtimeSeconds = new HashMap<>();
    private final int timepNecesarSecunde;
    
    public PlaytimeManager(FlySystemPlugin plugin) {
        this.plugin = plugin;
        this.timepNecesarSecunde = plugin.getConfig().getInt("fly.timp_necesar_ore");
    }
    
    /**
     * Adaugă playtime unui jucător (în secunde)
     */
    public void addPlaytime(Player player, int seconds) {
        UUID uuid = player.getUniqueId();
        long currentPlaytime = playtimeSeconds.getOrDefault(uuid, 0L);
        playtimeSeconds.put(uuid, currentPlaytime + seconds);
    }
    
    /**
     * Obține playtime-ul unui jucător (în secunde)
     */
    public long getPlaytime(UUID uuid) {
        return playtimeSeconds.getOrDefault(uuid, 0L);
    }
    
    /**
     * Verifică dacă jucătorul a atins 1 oră de playtime
     */
    public boolean hasEarnedFlyReward(Player player) {
        return getPlaytime(player.getUniqueId()) >= timepNecesarSecunde;
    }
    
    /**
     * Resetează playtime-ul
     */
    public void resetPlaytime(Player player) {
        playtimeSeconds.put(player.getUniqueId(), 0L);
    }
    
    /**
     * Obține secunde rămase până la recompensă
     */
    public long getSecondsUntilReward(Player player) {
        long playtime = getPlaytime(player.getUniqueId());
        return Math.max(0, timepNecesarSecunde - playtime);
    }
    
    /**
     * Formatează playtime-ul uman
     */
    public String formatPlaytime(long seconds) {
        return TimeUtil.formatTime(seconds);
    }
}
