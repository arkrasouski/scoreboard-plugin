package org.example.arortem.scoreboard;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scoreboard.Objective;
import org.bukkit.scoreboard.Score;
import org.example.arortem.spells.PlayerCastFireballEvent;

public class Scoreboard extends JavaPlugin implements Listener {

    @Override
    public void onEnable() {
        Bukkit.getPluginManager().registerEvents(this, this);
    }

    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {
        Player player = event.getPlayer();
        ScoreHelper helper = ScoreHelper.createScore(player);
        helper.setTitle("&aTutorial &eA");
        helper.setSlot(3, "&7&m--------313131------------------------");
        helper.setSlot(2, "&aPlayer&f: " + player.getName());
        helper.setSlot(1, "&7&m--------------------------------");
        helper.setSlot(4, "&a Убил огнем существ:&f " + helper.fired_entity);
    }

    @EventHandler
    public void onPlayerQuit(PlayerQuitEvent event) {
        Player player = event.getPlayer();
        if(ScoreHelper.hasScore(player)) {
            ScoreHelper.removeScore(player);
        }
    }

    @EventHandler
    public void onPlayerCastFireball(PlayerCastFireballEvent event) {
        Player player = event.getPlayer();
        // Обновляем scoreboard
        ScoreHelper score = ScoreHelper.getByPlayer(player);
        int killed_by_fire_count = score.fired_entity += 1;

        score.setSlot(4, "&a Убил огнем существ:&f " + killed_by_fire_count);

    }
}
