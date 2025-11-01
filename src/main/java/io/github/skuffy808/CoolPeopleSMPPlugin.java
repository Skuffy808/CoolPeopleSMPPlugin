package io.github.skuffy808;

import org.bukkit.plugin.java.JavaPlugin;
import io.github.skuffy808.managers.PluginManager;
import io.github.skuffy808.listeners.PlayerJoinListener;

public class CoolPeopleSMPPlugin extends JavaPlugin {
    
    @Override
    public void onEnable() {

        saveDefaultConfig();
        
        // Initialize managers
        PluginManager.getInstance().initialize();
        
        // Register listeners
        getServer().getPluginManager().registerEvents(new PlayerJoinListener(this), this);


        getLogger().info("CoolPeopleSMPPlugin has been enabled!");
    }

    @Override
    public void onDisable() {
        getLogger().info("CoolPeopleSMPPlugin has been disabled!");
    }
    
}