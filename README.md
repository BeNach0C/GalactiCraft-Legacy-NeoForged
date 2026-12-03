# Galacticraft Legacy (NeoForge 1.21.1)

A faithful port/remake of **Galacticraft Legacy (MC 1.12.2 / Forge 4.0.7)** targeting **Minecraft 1.21.1 / NeoForge (`21.1.238`)** on **Java 21**.

## Build & Run

Ensure OpenJDK 21 is installed at `/usr/lib/jvm/java-21-openjdk-amd64` (configured in `gradle.properties`).
The Gradle daemon is kept enabled (`org.gradle.daemon=true`) for fast `./gradlew compileJava` verification loops with `local-coder` — avoid passing `--no-daemon`.

```bash
# Compile & package mod jar
./gradlew build

# Run datagen (outputs to src/generated/resources)
./gradlew runData

# Launch NeoForge client
./gradlew runClient

# Launch dedicated server (requires run/server/eula.txt with eula=true)
./gradlew runServer

# Launch GameTest server
./gradlew runGameTestServer
```

## Reference Sources (Parent Workspace)

- `../Legacy Source/` — Galacticraft-Legacy 1.12.2 (`acec4429`, MIT): primary source of truth for gameplay, blocks/items/entities/machines/planets, and original textures, models, sounds, and lang files.
- `../Newest Fabric Source/` — Official Galacticraft 5 Fabric 1.21.1 (`6b96e89f`, MIT): reference for modernized 1.21.1 patterns (chunk-section `BitSet` breathability, `Codec` registries, Moon worldgen/sky).
- `../Newest BoobCat Port Source/` — Galacticraft 1.21.1 Neo/Fabric (`94675f5f`, MIT): reference for NeoForge capability/wire/pipe/client adapters.
- `../Tinkers/` — Mantle & Tinkers' Construct 1.21.1 NeoForge: reference for clean native ModDevGradle (`2.0.74`) patterns.
- `../PORT_PLAN.md` — Master port plan and milestone roadmap.
