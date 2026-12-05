# Galacticraft Legacy (NeoForge 1.21.1) — Fix Plan 2

Based on [TOFIX2.txt](TOFIX2.txt), the 9 new screenshots in `run/client/screenshots/`, and the `ChunkGenerationTask` exception in `run/client/logs/latest.log`.

---

## 1. Critical: Moon Chunk Generation Freeze / 100% CPU
- **Root Cause (from `latest.log`):** `MoonVillagePiece` (and other custom `StructurePiece` subclasses) did not call `this.setOrientation(Direction.NORTH)` in their constructors, leaving `StructurePiece.mirror == null`. When placing directional blocks like `Blocks.FURNACE`, `StructurePiece.placeBlock` threw a `NullPointerException` in `AbstractFurnaceBlock.mirror(null)`, wedging `ServerChunkCache` `ChunkGenerationTask` and causing 100% CPU hang.
- **Fix:** Call `this.setOrientation(Direction.NORTH)` in `MoonVillagePiece`, `MoonDungeonPiece`, `MarsDungeonPiece`, `VenusDungeonPiece`, and `AbandonedBasePiece` constructors (both placement and NBT-deserialization constructors).

## 2. Electric Compressor Duplication Bug
- **Issue:** Outputs 2 plates while only consuming 1 set of inputs (2 ingots instead of 4).
- **Fix:** In `ElectricCompressorBlockEntity.craft()`, only output 2× if every non-empty input slot has `count >= 2` (consuming 2 from each input slot); otherwise consume 1 and output 1.

## 3. Oxygen Compressor, Fuel/Oil Canisters & Empty Canister Recipe
- **Issue:**
  - `OxygenCompressorBlockEntity` fills tanks too slowly (`FILL_RATE = 2`) or fails when tank is placed in slot 2; also verify `OxygenTankItem` / `OxygenCanister` handling.
  - `FuelLoaderBlockEntity` / `RefineryBlockEntity` canister handling: `RefineryBlockEntity` needs `OIL_CANISTER` input & `CANISTER_TIN` -> `FUEL_CANISTER` output support, and `FuelLoaderBlockEntity` needs clean `FUEL_CANISTER` -> `CANISTER_TIN` draining.
  - Missing `CANISTER_TIN` and `CANISTER_COPPER` crafting recipes in `GCRecipeProvider`.
- **Fix:**
  - Add `CANISTER_TIN` (`7 Tin Ingots -> 2 Tin Canisters`) and `CANISTER_COPPER` (`7 Copper Ingots -> 2 Copper Canisters`) recipes to `GCRecipeProvider`.
  - Support `OIL_CANISTER` -> `CANISTER_TIN` and `CANISTER_TIN` -> `FUEL_CANISTER` in `RefineryBlockEntity`, and verify `FUEL_CANISTER` in `FuelLoaderBlockEntity`.
  - Increase `OxygenCompressorBlockEntity.FILL_RATE` to `20` (10× faster, matching Legacy speed) and verify `OxygenCompressor` tank filling via unit test.

## 4. Placed Pipes & Wires Textures
- **Issue:** Placed `AluminumWire` and `OxygenPipe` variants have broken/stretched textures (screenshot `22.05.48`).
- **Fix:** Fix `wireBlock` and `pipeBlock` UVs in `GCBlockStateProvider.java` so 6-way pipe/wire arm elements map clean `[0..16]` UVs onto `block/aluminum_wire.png` and `block/pipe_oxygen_light_blue.png` / `block/pipe_pull.png`.

## 5. Solar Panels Textures & 3×3 Collision Prevention
- **Issue:**
  - Placed Solar Panels show a machine-atlas collage on the 3×3 top plate (`solar_basic_1` / `solar_advanced_1` are not solid solar cell textures).
  - Two Solar Panels can be placed close enough for their 3×3 top arrays to collide/overlap.
- **Fix:**
  - Use clean solar cell textures (`solar_basic_0` / `solar_advanced_0` or `model/solar_panel_basic` / `solar_panel_advanced` UV-cropped to the blue solar cell region) in `GCBlockStateProvider.solarPanelBlock`.
  - In `SolarPanelBlock` (or `AbstractMachineBlock` / `BlockItem`), check that no other `SOLAR_BASIC`/`SOLAR_ADVANCED` exists within `[-2..+2]` X/Z (and `[-1..+1]` Y) so 3×3 solar arrays cannot collide.

## 6. Moon Meteorites Verification
- **Issue:** Verify Moon meteorites spawn and fall properly on the Moon.
- **Fix:** Inspect `MoonMeteorEvents` / `MeteorEntity` and add a unit test / verify spawn conditions.
