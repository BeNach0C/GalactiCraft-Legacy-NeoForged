# Galacticraft Legacy (NeoForge 1.21.1) — Bug & Parity Fixing Plan

Based on [TOFIX.txt](file:///home/benach0/GalacticraftLegacyPort/galacticraft-legacy-neo/TOFIX.txt) and the 7 testing screenshots in `run/client/screenshots/`, this plan organizes all reported issues into **8 prioritized workstreams** grouped by shared root cause. **No code changes have been made yet.**

---

## Workstream 1 — Machine GUIs, Syncing & Fluid/Energy Rendering
*Addresses `TOFIX.txt` lines 1–11, 55–57, 59*

1. **Electric Compressor (`ElectricCompressorScreen` / `ElectricCompressorBlockEntity` / `ElectricCompressorMenu`)**
   - Fix UI background/slot textures (currently using mismatched/missing texture coordinates).
   - Restore dual-output behavior (2-slot output / 2x output per craft where Legacy does, or parallel slot output).
   - Fix the yellow energy bar fill rendering (currently only text tooltip works on hover; bar fill UV/height calculation is broken).
2. **Coal Generator (`CoalGeneratorScreen`)**
   - Reposition the status/heat/energy text so it does not overlap the progress arrow.
3. **Fuel Loader (`FuelLoaderScreen` / `FuelLoaderBlockEntity` / `FuelLoaderMenu`)** *(Screenshot `23.46.38`)*
   - Fix GUI layout & `inventoryLabelY` so `"Inventory"` does not overlap the top row of player inventory slots.
   - Sync fluid amount (`ContainerData`) from `FuelLoaderBlockEntity` to `FuelLoaderMenu` and render the red/yellow fuel gauge bar on the left.
   - Allow both **Buckets and Fuel Canisters** in the Fuel Loader input slot (currently buckets only).
4. **Refinery (`RefineryScreen` / `RefineryBlockEntity` / `RefineryMenu`)**
   - Sync both input (Crude Oil) and output (Rocket Fuel) fluid tank amounts via `ContainerData` and render their gauge bars in `RefineryScreen`.
5. **Oxygen Compressor & Oxygen Tanks (`OxygenCompressorBlockEntity` / `OxygenTankItem`)**
   - Register/expose both empty and full Oxygen Tank variants in Creative Tabs (`GCCreativeTabs`) or default `DataComponents` so empty tanks appear and can be refilled.
   - Fix `OxygenCompressorBlockEntity` tank-filling logic (currently tanks can be emptied in Decompressor, but Compressor does not refill them).

---

## Workstream 2 — Fluid/Energy Routing & Oxygen Distribution
*Addresses `TOFIX.txt` lines 58–59*

1. **Block-to-Block Adjacent Transfer Prevention**
   - Audit `OxygenPipeBlockEntity`, `OxygenCollectorBlockEntity`, `OxygenDistributorBlockEntity`, and machine energy/fluid push logic: machines should **not** push oxygen/energy directly into adjacent machines without an `AluminumWire` or `OxygenPipe` (or explicit directional port) connecting them.
2. **Oxygen Bubble Distributor (`OxygenDistributorBlockEntity` / `OxygenDistributorScreen`)**
   - Fix oxygen reception from connected `OxygenPipe`s (currently shows 0 air in GUI and Jade) and verify `OxygenAtmosphereManager.setBubble(...)` activates when powered and supplied with oxygen.

---

## Workstream 3 — Item, Block & Entity Textures / 3D Models
*Addresses `TOFIX.txt` lines 24–43, 47, 64, 68*

1. **Missing/Broken Item & Block Models (`.obj`/`.mtl` vs flat textures)**
   - Fix item/block models and textures for:
     - **Core:** Heavy Nose Cone, Tier 1 Rocket (`ROCKET_T1` currently renders as Nose Cone), Block of Cheese, Parachest, Treasure Chest (purple-black in screenshot `18.11.48`), Tier 1/2/3 Dungeon Keys, Oxygen/Fluid Pipes (placed model), Basic & Advanced Solar Panels (placed block currently 1×1 cube instead of full panel assembly).
     - **Planets:** Tier 2 & 3 Rockets, Cargo Rocket, Astro Miner & Astro Miner Base, Energy Beam Reflector & Receiver, Short-Range Telepad, Grapple Hook, Crashed Probe, Laser Turret.
2. **Celestial Selection Screen — Sol Texture** *(Screenshot `23.58.11`)*
   - Fix `CelestialSelectionScreen` Sol icon `ResourceLocation` (currently renders a purple-and-black missing texture square).
3. **Entity Textures & Models** *(Screenshots `00.01.13`, `18.11.48`, `18.12.14`)*
   - **Alien Villager (`AlienVillagerRenderer`):** Fix 1.21.1 `VillagerModel` UV/texture mapping so the villager's face renders properly.
   - **Evolved Mobs & Bosses (`SkeletonBossRenderer`, `CreeperBossRenderer`, `SpiderQueenRenderer`, Evolved Zombie/Skeleton/Spider/Creeper/Enderman):** Fix model/layer/texture bindings so full bodies render instead of floating/missing parts.

---

## Workstream 4 — Player Inventory, Gear Equipping & Rocket/Workbench UX
*Addresses `TOFIX.txt` lines 13–15, 45–46, 54, 60, 70, 73*

1. **Extended Inventory & Right-Click Gear Equipping**
   - Allow **right-clicking** Oxygen Mask, Oxygen Gear, Oxygen Tanks, Parachute, Frequency Module, and Thermal Padding to equip them directly into `GCPlayerGear` slots.
   - Add a **Galacticraft Gear tab/button** on the standard Player Inventory screen (in addition to the `O` keybind) so players can see and manage their space gear slots without guessing the hotkey.
2. **Rocket Inventory, Cancel Takeoff & Re-entry**
   - Allow pressing the inventory key (or `F`/configured key) while riding a Rocket to open the Rocket's inventory & fuel gauge.
   - Allow **canceling takeoff** during countdown (e.g., sneaking/dismounting or pressing space/key) and allow re-entering a rocket if dismounted before liftoff.
   - Add a **fuel/oxygen/checklist warning** HUD/chat message when attempting to launch without fuel or oxygen gear.
3. **NASA Workbench Page Selector & JEI Layout** *(Screenshot `23.40.32`)*
   - Add **Previous/Next Schematic page buttons** to `NasaWorkbenchScreen` / `NasaWorkbenchMenu` so players can switch between Tier 1 Rocket, Moon Buggy, Tier 2 Rocket, Cargo Rocket, Tier 3 Rocket, and Astro Miner.
   - Fix JEI NASA Workbench category (`SimpleMachineCategory` / `GCJEIPlugin`) to display proper translated titles (instead of `item.spaceship.name`) and rocket-shaped slot layouts with correct rocket icons.
4. **Pre-Launch Checklist (`PrelaunchChecklistItem`)**
   - Implement an interactive Checklist screen/tooltip showing whether Mask, Gear, Tanks, Thermal Padding, Rocket Fuel, and Launch Pad are ready.

---

## Workstream 5 — Space Environment, Hazards & Mechanics
*Addresses `TOFIX.txt` lines 53, 61, 63, 69, 71, 75*

1. **Parachute & Slow Falling**
   - Restrict automatic parachute glide to **space/planet re-entry** (or when falling from high altitude/lander), not every small fall in the Overworld.
   - Remove unintended Slow Falling effect applied when entering a planet without a parachute.
2. **Torches in Vacuum**
   - Extinguish/convert vanilla torches (`Blocks.TORCH` / `WALL_TORCH`) into unlit torches (`UNLIT_TORCH`) when placed in vacuum dimensions (Moon, Mars, Asteroids, Space Station) unless inside a sealed/oxygenated zone.
3. **Evolved Mobs Sunlight Burning**
   - Prevent Evolved Zombies and Evolved Skeletons from burning in Moon/space "daytime" (override `isSunBurnTick()` or equivalent in `EvolvedZombieEntity` / `EvolvedSkeletonEntity`).
4. **Dungeon Finder (`DungeonFinderItem`)**
   - Fix `DungeonFinderItem` so it locates the nearest Moon/Mars/Venus Dungeon structure and points toward it instead of spinning infinitely.

---

## Workstream 6 — Worldgen, Dungeons & Lunar Villages
*Addresses `TOFIX.txt` lines 18–21, 62, 65–67, 72*

1. **Vanilla 1.12.2-Style Moon Terrain & Caves**
   - Adjust Moon `noise_settings` and carvers to produce classic Legacy rolling cratered Moon terrain and small Legacy-style caves rather than 1.18+ Caves & Cliffs mega-caverns.
2. **Moon Dungeons (and Mars/Venus Dungeons)**
   - Expose **Dungeon entrances** on the surface (crater/shaft entrance leading down into the dungeon).
   - Expand dungeon generation to include **corridors, spawner rooms (with cobwebs, mob spawners, chests), and the Boss room** with the Boss (`SkeletonBossEntity`) and Treasure Chest.
   - Implement **Creeper Boss** post-death countdown & explosion animation (`CreeperBossEntity`).
3. **Lunar Villages & Alien Villager Trades**
   - Expand Moon Village structures beyond the simplified single-hut layout (houses, walkways, torches/glowstone, farms).
   - Differentiate `AlienVillagerEntity` professions/trade pools so villagers offer varied Legacy trades and prices instead of identical trades.
4. **Asteroids Dimension Generation**
   - Fix `AsteroidChunkGenerator` so multiple procedural asteroids of varying sizes/ores (and abandoned bases/structures) generate across the dimension rather than a single static asteroid.

---

## Workstream 7 — Mars Sky & Rendering
*Addresses `TOFIX.txt` line 74*

1. **Mars Sky Sun Blending** *(Screenshot `18.18.56`)*
   - Fix `RenderSystem.blendFuncSeparate` / additive blending in `MarsSkyRenderer` (and check Moon/Asteroids/Venus sky renderers) so the sun texture does not render inside a solid black square.

---

## Workstream 8 — Vanilla Copper Unification (Per-Item Decision)
*Addresses `TOFIX.txt` lines 48–49*

- Remove Galacticraft's duplicate Copper Ore / Raw Copper / Copper Ingot / Copper Block (or hide/redirect them cleanly) and unify recipes, worldgen, and tags onto **vanilla `minecraft:copper_ingot` / `minecraft:copper_ore`**, keeping only Galacticraft's **Compressed Copper** plate.

---

### Suggested Execution Order
1. **Quick Wins & High-Impact UX:** Workstream 1 (GUIs), Workstream 7 (Mars Sky), Workstream 4 (NASA Workbench pages, Rocket inventory, Inventory gear tab).
2. **Core Mechanics:** Workstream 2 (Pipe/Wire isolation + Bubble Distributor), Workstream 5 (Torches, Parachute, Mob sunburn, Dungeon Finder).
3. **Visual Polish:** Workstream 3 (Textures, `.obj` models, Sol icon, Entity renderers).
4. **Worldgen & Unification:** Workstream 6 (Moon terrain, Dungeons, Villages, Asteroids) and Workstream 8 (Vanilla Copper unification).
