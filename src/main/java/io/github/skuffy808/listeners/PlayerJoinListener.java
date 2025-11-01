package io.github.skuffy808.listeners;

import java.util.Map;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

import io.github.skuffy808.CoolPeopleSMPPlugin;
import io.github.skuffy808.utils.Utils;

public class PlayerJoinListener implements Listener {

    private final CoolPeopleSMPPlugin plugin;

    public PlayerJoinListener(CoolPeopleSMPPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {
        Player player = event.getPlayer();

        String defaultMessage = plugin.getConfig().getString(
                "default-join-message", "&a%player% has joined the server!"
        );

        Map<String, Object> playerMessages = plugin.getConfig()
                .getConfigurationSection("player-join-messages")
                .getValues(false);

        String joinMessage = playerMessages.getOrDefault(player.getName(), defaultMessage).toString();

        joinMessage = Utils.colorize(joinMessage.replace("%player%", player.getName()));

        event.setJoinMessage(joinMessage);
    }
}
