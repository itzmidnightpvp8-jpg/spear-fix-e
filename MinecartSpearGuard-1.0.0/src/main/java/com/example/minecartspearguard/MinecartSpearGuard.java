package com.example.minecartspearguard;

import org.bukkit.entity.Entity;
import org.bukkit.entity.Minecart;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.java.JavaPlugin;

/**
 * Prevents player-held vanilla spears from damaging any minecart.
 * It does not modify spear components or attack mechanics, so spear
 * jab/charge traits remain vanilla and can still affect other entities.
 */
public final class MinecartSpearGuard extends JavaPlugin implements Listener {

    @Override
    public void onEnable() {
        getServer().getPluginManager().registerEvents(this, this);
        getLogger().info("MinecartSpearGuard enabled for Paper 1.21.11.");
        getLogger().info("Spear damage to all minecart types will be cancelled; other targets are unaffected.");
    }

    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = false)
    public void onMinecartDamaged(EntityDamageEvent event) {
        if (!(event.getEntity() instanceof Minecart)) {
            return;
        }

        Entity causing = event.getDamageSource().getCausingEntity();
        Entity direct = event.getDamageSource().getDirectEntity();

        if (isSpearAttacker(causing) || isSpearAttacker(direct)) {
            event.setCancelled(true);
        }
    }

    private boolean isSpearAttacker(Entity entity) {
        if (!(entity instanceof Player player)) {
            return false;
        }

        return isSpear(player.getInventory().getItemInMainHand())
                || isSpear(player.getInventory().getItemInOffHand());
    }

    private boolean isSpear(ItemStack item) {
        return item != null
                && !item.getType().isAir()
                && item.getType().name().endsWith("_SPEAR");
    }
}
