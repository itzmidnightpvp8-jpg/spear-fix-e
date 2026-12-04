# MinecartSpearGuard 1.0.0

Target: Paper 1.21.11, Java 21.

## Behavior
- Cancels damage to any minecart when the causing or direct entity is a player holding a vanilla spear in either hand.
- Applies to rideable, chest, hopper, furnace/powered, TNT, spawner and command minecarts (all Bukkit Minecart subtypes).
- Does not remove or alter spear item components.
- Does not disable jab, charge, knockback, or piercing against other entities.
- Swords and all other weapons continue to damage minecarts normally.

The plugin listens to Paper's general EntityDamageEvent and inspects its DamageSource causing/direct entities. It cancels the damage event only when the damaged entity is a Minecart and the player attacker is holding a spear.

## Build
Java 21 + Maven:
`mvn package`

Output:
`target/MinecartSpearGuard-1.0.0.jar`

## Install
1. Stop the Paper server.
2. Remove old SpearPiercingOff and SpearMinecartGuard JARs from plugins (avoid confusing tests).
3. Upload MinecartSpearGuard-1.0.0.jar to plugins.
4. Start the server and verify `/plugins` lists MinecartSpearGuard.

Test in a backup world first. If another plugin modifies damage events after HIGHEST priority, investigate its interaction.
