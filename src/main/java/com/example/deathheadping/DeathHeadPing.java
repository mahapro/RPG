package com.example.deathheadping;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextColor;
import net.kyori.adventure.text.format.TextDecoration;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.SkullMeta;
import org.bukkit.plugin.java.JavaPlugin;

public final class DeathHeadPing extends JavaPlugin implements Listener {

    @Override
    public void onEnable() {
        getServer().getPluginManager().registerEvents(this, this);

        getServer().getScheduler().runTaskTimer(this, () -> {
            for (Player p : getServer().getOnlinePlayers()) {
                updateTabPing(p);
            }
        }, 20L, 40L);
    }

    @Override
    public void onDisable() {
        for (Player p : getServer().getOnlinePlayers()) {
            p.playerListName(null);
        }
    }

    @EventHandler
    public void onDeath(PlayerDeathEvent event) {
        Player victim = event.getPlayer();

        ItemStack head = new ItemStack(Material.PLAYER_HEAD);
        SkullMeta meta = (SkullMeta) head.getItemMeta();
        meta.setOwningPlayer(victim);
        meta.displayName(Component.text(victim.getName() + "의 머리")
                .decoration(TextDecoration.ITALIC, false));
        head.setItemMeta(meta);

        event.getDrops().add(head);
    }

    @EventHandler
    public void onJoin(PlayerJoinEvent event) {
        updateTabPing(event.getPlayer());
    }

    private void updateTabPing(Player p) {
        int ping = p.getPing();
        TextColor color = ping < 100 ? NamedTextColor.GREEN
                : ping < 200 ? NamedTextColor.YELLOW
                : NamedTextColor.RED;

        p.playerListName(Component.text(p.getName())
                .append(Component.text(" " + ping + "ms", color)));
    }
}
