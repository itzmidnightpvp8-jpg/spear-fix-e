# SpearPiercingOff 1.1.0 — Paper 1.21.11

This revision removes **both** spear attack components responsible for ray-based multi-entity hits.

- `minecraft:piercing_weapon` — quick jab / primary-action attack that can hit multiple entities.
- `minecraft:kinetic_weapon` — held-use / right-click charge attack that checks entities along a ray while active.

**Effect:** Neither the jab nor the right-click-and-hold charge attack will hit/pierce multiple entities. The charge attack itself is disabled because it is implemented by `kinetic_weapon`; normal spear item use, stats, and other components are retained. The spear can still be used for its ordinary non-component behavior, but the special charge attack will no longer function.

The plugin does not change swords or other weapons.

## Build
Requires Java 21 and Maven:
```bash
mvn package
```
Output: `target/SpearPiercingOff-1.1.0.jar`

The GitHub Actions workflow in `.github/workflows/build.yml` also builds the JAR and uploads it as an artifact.

## BisectHosting installation
1. Stop the server.
2. Remove old `SpearPiercingOff` / `SpearMinecartGuard` JARs.
3. Upload the newly built `SpearPiercingOff-1.1.0.jar` to `plugins/`.
4. Start the server and check the console for the enable message.

The plugin scans player inventories and open container inventories every 5 ticks, so newly acquired spear items are updated shortly after being picked up or moved.

Target API: Paper `1.21.11-R0.1-SNAPSHOT`, Java 21. This source project has not been compiled or tested on your server; test in a backup/test world first.
