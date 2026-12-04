package com.example.spearpiercingoff;

import io.papermc.paper.datacomponent.DataComponentTypes;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryView;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.java.JavaPlugin;

/**
 * Removes both spear multi-hit attack components:
 * - PIERCING_WEAPON: quick jab that hits multiple entities along a ray.
 * - KINETIC_WEAPON: held-use charge attack that checks entities along a ray.
 *
 * The item remains a spear and retains its normal item stats and other components.
 */
public final class SpearPiercingOff extends JavaPlugin {
    @Override
    public void onEnable() {
        getLogger().info("SpearPiercingOff 1.1.0 enabled (Paper 1.21.11 target).");
        getLogger().info("Removing PIERCING_WEAPON and KINETIC_WEAPON from all spear items.");
        Bukkit.getScheduler().runTaskTimer(this, this::updateOnlinePlayers, 1L, 5L);
    }

    private void updateOnlinePlayers() {
        for (Player player : Bukkit.getOnlinePlayers()) {
            stripPiercing(player.getInventory());

            InventoryView view = player.getOpenInventory();
            if (view != null) {
                Inventory top = view.getTopInventory();
                if (top != null && top != player.getInventory()) {
                    stripPiercing(top);
                }

                ItemStack cursor = view.getCursor();
                if (removeAttackComponents(cursor)) {
                    view.setCursor(cursor);
                }
            }
        }
    }

    private void stripPiercing(Inventory inventory) {
        for (int slot = 0; slot < inventory.getSize(); slot++) {
            ItemStack item = inventory.getItem(slot);
            if (removeAttackComponents(item)) {
                inventory.setItem(slot, item);
            }
        }
    }

    private boolean removeAttackComponents(ItemStack item) {
        if (!isSpear(item)) return false;

        boolean changed = false;
        if (item.hasData(DataComponentTypes.PIERCING_WEAPON)) {
            item.unsetData(DataComponentTypes.PIERCING_WEAPON);
            changed = true;
        }
        if (item.hasData(DataComponentTypes.KINETIC_WEAPON)) {
            item.unsetData(DataComponentTypes.KINETIC_WEAPON);
            changed = true;
        }
        return changed;
    }

    private boolean isSpear(ItemStack item) {
        return item != null && !item.getType().isAir()
                && item.getType().name().endsWith("_SPEAR");
    }
}
