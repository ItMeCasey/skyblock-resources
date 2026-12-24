# Changelog

All notable changes to the **Skyblock Resources** mod will be documented in this file.

## [2026.12.4] - 2026-12-23 (all 18 builds)

### Fixed
- Without Mystical Agriculture installed, the crop soils tag was dropped, so farmland did not count as a crop soil (1.20.1 and 1.21.1).
- On Forge 1.21.1, the items, plants and text shown on generators were drawn in the wrong place when you looked around.
- On Minecraft 26.1.2 to 26.4, the server logged a warning for every generator recipe of the mod.
- The mod list showed an older version of the mod than the one installed.

### Changed
- On Forge 26.1.2 to 26.4, the mod's messages use Forge's current network registration.
- Replaced calls that Minecraft and the loaders have deprecated. On Minecraft 1.20.1, Forge 47.3.19 or later is needed, and on 26.4 Forge 67.0.3.
- Fixed: an error in the log at startup on Minecraft 26.x about a model file with an invalid name.

## [2026.12.3] - 2026-12-20 (13 builds: Forge & NeoForge 1.20.1–26.4, Fabric 26.3)

### Fixed
- **Missing tree-growing animation on Minecraft 26.3 (`Forge`, `NeoForge`, `Fabric`):** `TreeGeneratorOverlay` now runs `DataFixTypes.STRUCTURE.updateToCurrentVersion(...)` when loading legacy `.nbt` tree structures so `NbtUtils.readBlockState` (which switched from `"Name"`/`"Properties"` to `"id"`/`"properties"` in MC `26.3`) reads every palette block instead of turning the tree into air.
- **SMWTI compact-mode visibility (all 12 `Forge` & `NeoForge` builds):** Moved the generator progress bar and active item label from `Position.HEAD` to `Position.BODY` so SMWTI continues to display them when compact mode is enabled (normal mode renders identically).

## [2026.12.2] - 2026-12-18 (all 18 builds)

### Removed
- Removed unreachable legacy generator-destroy procedures (`GeneratorBlockDestroyedByPlayerProcedure`, `GeneratorPlayerStartsToDestroyProcedure`), unused `MachineHelpers.plantTree` display-entity spawner, and unused `GLOBAL_ITEMS`, `GLOBAL_RESOURCE_NAME`, and `GLOBAL_ITEM_UUID` map variables (addressing dead code noted in [issue #2](https://github.com/ItMeCasey/skyblock-resources/issues/2); `/cleardisplayitems` remains available for cleaning up leftover display entities from older versions).

## [2026.12.1] - 2026-12-18 (all 18 builds)

### Added
- **Fabric support & Minecraft 26.4:** Added Fabric builds across all six supported Minecraft versions (`1.20.1`, `1.21.1`, `26.1.2`, `26.2`, `26.3`, `26.4`) and added Minecraft `26.4` builds for Forge, NeoForge, and Fabric (18 builds total).
- **26.4 Poplar tree & fallback tree structure:** Added the vanilla `26.4` Poplar sapling `.nbt` structure and recipes, and added `minecraft_oak_sapling.nbt` fallback across all 18 builds when a sapling has no dedicated tree structure file.
- **14 new modded integrations (tree structures + `mod_loaded` recipes):** Scanned live mod jars and added `53` real grown tree `.nbt` structures alongside `mod_loaded`-gated tree, crop, and resource generator recipes following valid block/soil placement rules for **BetterEnd**, **BetterNether**, **Wilder Wild**, **Cobblemon**, **[Let's Do] Vinery**, **[Let's Do] Farm & Charm**, **[Let's Do] HerbalBrews**, **[Let's Do] Beachparty**, **Supplementaries**, **Cultural Delights**, **Terrestria**, **Cinderscapes**, **Traverse**, and **Tech Reborn**.

### Changed
- **Generator output highlight:** Replaced the image texture overlay on generator output sides with a partially transparent blue face highlight.
- **Shared cross-version recipe coverage:** Promoted shared mod recipes from version-specific overrides into `common/` so every loader and Minecraft version shares maximum mod support (`65` mods on `1.20.1`, `66` mods on `1.21.1`–`26.4`), with targeted `overrides/` only for version/loader differences.

### Fixed
- **26.4 tree structure rendering:** Updated legacy `.nbt` structure loading on `26.4` via `DataFixTypes.STRUCTURE` so tree previews render properly in-world.
- **26.x mod compatibility:** Added `.delete` overrides across `26.1.2`–`26.4` for items removed in newer mod ports (`terrestria` basalt variants and `wilderwild:wildflowers`).

## [2026.11.5] - Unreleased (all ten builds)

### Added
- Optional ModJS scripting: with ModJS installed, scripts get a `SkyblockResources` global. `on('produced', ...)` and `on('upgraded', ...)` listen to generators, `info(level, x, y, z)` reads a generator's tier, state and contents, and `recipes.*` builds the JSON of this mod's recipe types for ModJS's recipe event. See docs/scripting.md.

### Removed
- The screwdriver's tooltip line ("Shift + Right Click to set the output side of a Resource Generator").
- The explanation in the wrong-tier upgrade card message; it now reads "Wrong generator tier".

### Tested in a client
- ModJS scripting with a real ModJS jar on NeoForge 1.21.1 and 26.3, and the item tooltips (name only) on NeoForge and Forge 1.21.1.
- JEI, REI and EMI on every build that has them, KubeJS recipe schemas on NeoForge 1.21.1, and all five crop generator tiers in a live world (screwdriver output side, breaking, Jade). Create, Ex Deorum, Ex Nihilo Sequentia, AE2 and Quark recipe ids were checked against the real mods.

## [2026.11.4] - 2026-11-12 (Forge and NeoForge 26.3 only)

### Fixed
- With Biomes O' Plenty 26.3 installed, a world could not load: four brimstone generator recipes and nine tree recipes for the orange, red and yellow maple saplings named items that Biomes O' Plenty 26.3 no longer has, and Minecraft stopped on "Errors in the currently selected data pack(s)". The brimstone recipes are removed on 26.3, and the three maple recipes now use the single `maple_sapling` BoP 26.3 has (one recipe per soil instead of three duplicates).

## [2026.11.3] - Unreleased

### Added
- Builds for Minecraft 26.3 and 26.2 on Forge and NeoForge (four new jars). Barely Enough Items and Show Me What This Is are supported on all four; JEI, REI and Jade are supported on the NeoForge builds, where those mods have a build. KubeJS has no 26.2 or 26.3 build, so its recipe schemas are not in these jars.

## [2026.11.2] - 2026-11-06

### Added
- Barely Enough Items support on all six builds, and REI and EMI support where those viewers have a build (REI: 26.1.2 NeoForge, 1.21.1 NeoForge, both 1.20.1 builds; EMI: 1.21.1 NeoForge, both 1.20.1 builds). The viewers show cards for resource generator outputs, tree drops, crop drops and soil types, with the generators as workstations.

### Fixed
- Forge 26.1.2: Barely Enough Items showed none of this mod's cards, because the mod's recipes arrive after BEI builds its index. The mod now asks BEI to read the recipes again when they arrive.

### Tested in a client
- Barely Enough Items on all six builds; Jade on the four builds that have it; Show Me What This Is on all six. See docs/COMPATIBILITY.md for what each check showed and what was not tested (REI, EMI and JEI in a client).

## [2.2.0] - 2026-09-06

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-06

### Changed
- Modified **TreeGeneratorOverlay (blockoverlay)**

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-06

### Changed
- Modified **TreeGeneratorOverlay (blockoverlay)**

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-06

### Changed
- Modified **TreeGeneratorOverlay (blockoverlay)**
- Modified **WoodenTreeGeneratorOnTickUpdate (procedure)**

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-06

### Changed
- Modified **WoodenTreeGeneratorOnTickUpdate (procedure)**

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-06

### Changed
- Modified **WoodenTreeGeneratorOnTickUpdate (procedure)**

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-06

### Added
- Added **TreeGeneratorOverlay (blockoverlay)**

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-06

### Changed
- Modified **WoodenTreeGenerator (block)**

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-06

### Changed
- Modified **WoodenTreeGeneratorOnTickUpdate (procedure)**

## [2.2.0] - 2026-09-06

### Changed
- Modified **WoodenTreeGeneratorOnTickUpdate (procedure)**

## [2.2.0] - 2026-09-06

### Changed
- Modified **WoodenTreeGeneratorOnTickUpdate (procedure)**

## [2.2.0] - 2026-09-06

### Changed
- Modified **WoodenTreeGeneratorOnTickUpdate (procedure)**
- Modified **TreeGeneratorOnBlockRightclicked (procedure)**
- Modified **WoodenTreeGeneratorOnTickUpdate (procedure)**

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-06

### Added
- Added **WoodenTreeGeneratorOnTickUpdate (element)**

### Changed
- Modified **TreeGeneratorOnBlockRightclicked (procedure)**

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-06

### Changed
- Modified **WoodenTreeGenerator (block)**

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-06

### Added
- Added **TreeGeneratorBlockAdded (element)**
- Added **TreeGeneratorOnBlockRightclicked (element)**

### Changed
- Modified **NetheriteDirtGeneration (custom_recipe)**
- Modified **NetheriteGravelGeneration (custom_recipe)**
- Modified **DiamondDirtGeneration (custom_recipe)**
- Modified **WoodenTreeGenerator (block)**

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-06

### Changed
- Modified **DiamondGeneratorOnTickUpdate (procedure)**
- Modified **IronGeneratorOnTickUpdate (procedure)**
- Modified **StoneGeneratorOnTickUpdate (procedure)**
- Modified **WoodenGeneratorOnTickUpdate (procedure)**

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-06

### Changed
- Modified **NetheriteGeneratorOnTickUpdate (procedure)**

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-06

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-06

### Changed
- Modified **StoneUpgradeRightclickedOnBlock (procedure)**

## [2.2.0] - 2026-09-06

### Added
- Added **WoodenDirtGeneration (element)**
- Added **WoodenGravelGeneration (element)**

### Changed
- Modified **Configuration (config)**
- Modified **ResourceGenerator (recipe_type)**

### Removed
- Removed **DirtGeneration (element)**
- Removed **GravelGeneration (element)**

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-06

### Changed
- Modified **IronDirtGeneration (custom_recipe)**
- Modified **IronGravelGeneration (custom_recipe)**
- Modified **DiamondDirtGeneration (custom_recipe)**
- Modified **DiamondGravelGeneration (custom_recipe)**
- Modified **NetheriteDirtGeneration (custom_recipe)**
- Modified **NetheriteGravelGeneration (custom_recipe)**
- Modified **StoneGravelGeneration (custom_recipe)**
- Modified **StoneDirtGeneration (custom_recipe)**
- Modified **GravelGeneration (custom_recipe)**

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-06

### Changed
- Modified **IronDirtGeneration (custom_recipe)**
- Modified **IronGravelGeneration (custom_recipe)**
- Modified **DiamondDirtGeneration (custom_recipe)**
- Modified **DiamondGravelGeneration (custom_recipe)**
- Modified **NetheriteDirtGeneration (custom_recipe)**
- Modified **NetheriteGravelGeneration (custom_recipe)**
- Modified **StoneDirtGeneration (custom_recipe)**

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-06

### Changed
- Modified **IronGenerator (block)**
- Modified **DiamondGenerator (block)**
- Modified **NetheriteGenerator (block)**
- Modified **DiamondGenerator (block)**
- Modified **IronGenerator (block)**
- Modified **StoneGenerator (block)**
- Modified **StoneGenerator (block)**
- Modified **WoodenGenerator (block)**
- Modified **IronGenerator (block)**
- Modified **DiamondGenerator (block)**
- Modified **NetheriteGenerator (block)**

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-06

### Changed
- Modified **DiamondGenerator (block)**
- Modified **WoodenGenerator (block)**
- Modified **StoneGenerator (block)**
- Modified **IronGenerator (block)**
- Modified **DiamondGenerator (block)**
- Modified **NetheriteGenerator (block)**

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-06

### Added
- Added **NetheriteGeneratorOnTickUpdate (element)**
- Added **IronDirtGeneration (element)**
- Added **IronGravelGeneration (element)**
- Added **DiamondDirtGeneration (element)**
- Added **DiamondGravelGeneration (element)**
- Added **NetheriteDirtGeneration (element)**
- Added **NetheriteGravelGeneration (element)**

### Changed
- Modified **IronGenerator (block)**
- Modified **DiamondGenerator (block)**
- Modified **NetheriteGenerator (block)**
- Modified **NetheriteGenerator (block)**
- Modified **IronDirtGeneration (custom_recipe)**
- Modified **IronGravelGeneration (custom_recipe)**
- Modified **DiamondDirtGeneration (custom_recipe)**
- Modified **DiamondGravelGeneration (custom_recipe)**
- Modified **DirtGeneration (custom_recipe)**
- Modified **StoneDirtGeneration (custom_recipe)**
- Modified **StoneGravelGeneration (custom_recipe)**
- Modified **IronDirtGeneration (custom_recipe)**
- Modified **IronGravelGeneration (custom_recipe)**
- Modified **DiamondDirtGeneration (custom_recipe)**
- Modified **DiamondGravelGeneration (custom_recipe)**
- Modified **NetheriteDirtGeneration (custom_recipe)**
- Modified **NetheriteGravelGeneration (custom_recipe)**

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-06

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-06

### Added
- Added **DiamondGeneratorOnTickUpdate (element)**

### Changed
- Modified **DiamondGeneratorOnTickUpdate (procedure)**
- Modified **IronGenerator (block)**
- Modified **DiamondGenerator (block)**
- Modified **DiamondGeneratorOnTickUpdate (procedure)**
- Modified **DiamondGenerator (block)**
- Modified **NetheriteGenerator (block)**

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-06

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-06

### Added
- Added **IronGeneratorOnTickUpdate (element)**

### Changed
- Modified **IronGeneratorOnTickUpdate (procedure)**
- Modified **GeneratorOnBlockRightclicked (procedure)**
- Modified **IronGeneratorOnTickUpdate (procedure)**
- Modified **IronGenerator (block)**
- Modified **DiamondGenerator (block)**

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-06

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-06

### Changed
- Modified **WoodenGenerator (block)**
- Modified **StoneGenerator (block)**
- Modified **IronGenerator (block)**

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-06

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-06

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-06

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-06

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-06

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-06

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-06

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-06

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-06

### Added
- Added **StoneGravelGeneration (element)**

### Changed
- Modified **StoneGenerator (block)**
- Modified **StoneGravelGeneration (custom_recipe)**

### Resources & Assets
- Deleted resource asset: models/wooden_generator2.json.textures
- Deleted json 3d model: models/wooden_generator2.json
- Added resource asset: models/wooden_generator2.json.textures
- Added json 3d model: models/wooden_generator2.json
- Deleted json 3d model: models/stone_generator2.json
- Deleted resource asset: models/stone_generator2.json.textures
- Added resource asset: models/stone_generator2.json.textures
- Added json 3d model: models/stone_generator2.json
- Deleted resource asset: models/wooden_generator2.json.textures
- Deleted json 3d model: models/wooden_generator2.json
- Deleted json 3d model: models/stone_generator2.json
- Deleted resource asset: models/stone_generator2.json.textures
- Added resource asset: models/wooden_generator2.json.textures
- Added json 3d model: models/wooden_generator2.json
- Added resource asset: models/stone_generator2.json.textures
- Added json 3d model: models/stone_generator2.json
- Added resource asset: models/iron_generator2.json.textures
- Added json 3d model: models/iron_generator2.json
- Added resource asset: models/diamond_generator2.json.textures
- Added json 3d model: models/diamond_generator2.json
- Added json 3d model: models/netherite_generator2.json
- Added resource asset: models/netherite_generator2.json.textures

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-06

### Changed
- Modified **StoneGeneratorOnTickUpdate (procedure)**
- Modified **StoneGenerator (block)**

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-06

### Added
- Added **StoneGeneratorOnTickUpdate (element)**
- Added **StoneDirtGeneration (element)**

### Changed
- Modified **StoneDirtGeneration (custom_recipe)**

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-06

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-06

### Changed
- Modified **StoneGenerator (block)**

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-06

### Added
- Added **GeneratorOnBlockRightclicked (element)**

### Changed
- Modified **StoneGenerator (block)**
- Modified **WoodenGeneratorOnTickUpdate (procedure)**
- Modified **WoodenGeneratorOnBlockRightclicked (procedure)**
- Modified **WoodenGenerator (block)**

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-06

### Changed
- Modified **StoneGenerator (block)**

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-06

### Changed
- Modified **WoodenGeneratorOnBlockRightclicked (procedure)**

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-06

### Changed
- Modified **WoodenGeneratorOnBlockRightclicked (procedure)**
- Modified **WoodenGeneratorOnBlockRightclicked (procedure)**
- Modified **WoodenGeneratorOnBlockRightclicked (procedure)**

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-06

### Changed
- Modified **WoodenGeneratorOnBlockRightclicked (procedure)**

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-06

### Changed
- Modified **WoodenGeneratorOnBlockRightclicked (procedure)**

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-06

### Changed
- Modified **WoodenGeneratorOnBlockRightclicked (procedure)**

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-06

### Changed
- Modified **WoodenGeneratorOnBlockRightclicked (procedure)**

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-05

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-05

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-05

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-05

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-05

### Changed
- Modified **ResourceGenerator (recipe_type)**

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-05

### Resources & Assets
- Added gui texture: src/main/resources/assets/skyblock_resources/textures/screens/resource_jeigui_copy.png
- Added gui texture: src/main/resources/assets/skyblock_resources/textures/screens/blank_background.png
- Deleted gui texture: src/main/resources/assets/skyblock_resources/textures/screens/resource_jeigui_copy.png

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-05

### Changed
- Modified **ResourceGenerator (recipe_type)**

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-05

### Changed
- Modified **ResourceGenerator (recipe_type)**

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-05

### Added
- Added **ResourceJEIGUI (gui)**

### Changed
- Modified **ResourceGenerator (recipe_type)**
- Modified **ResourceGenerator (recipe_type)**

### Resources & Assets
- Added gui texture: src/main/resources/assets/skyblock_resources/textures/screens/resource_jeigui.png

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-05

### Changed
- Modified **WoodenGeneratorOnBlockRightclicked (procedure)**

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-05

### Changed
- Modified **GravelGeneration (custom_recipe)**
- Modified **WoodenGeneratorOnTickUpdate (procedure)**

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-05

### Changed
- Modified **WoodenGeneratorOnBlockRightclicked (procedure)**
- Modified **WoodenGeneratorOnTickUpdate (procedure)**

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-05

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-05

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-05

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-05

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-05

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-05

### Changed
- Modified **WoodenGenerator (block)**

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-05

### Changed
- Modified **WoodenGenerator (block)**

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-05

### Added
- Added **GravelGeneration (element)**

### Changed
- Modified **GravelGeneration (custom_recipe)**

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-05

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-05

### Changed
- Modified **WoodenGeneratorOnBlockRightclicked (procedure)**

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-05

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-05

### Changed
- Modified **WoodenGeneratorOnBlockRightclicked (procedure)**
- Modified **WoodenTreeGeneratorOnTickUpdate (procedure)**

## [2.2.0] - 2026-09-05

### Changed
- Modified **DiamondTreeGeneratorOnTickUpdate (procedure)**
- Modified **IronTreeGeneratorOnTickUpdate (procedure)**
- Modified **NetheriteTreeGeneratorOnTickUpdate (procedure)**
- Modified **StoneTreeGeneratorOnTickUpdate (procedure)**
- Modified **NetheriteTreeGeneratorOnTickUpdate (procedure)**

## [2.2.0] - 2026-09-05

### Added
- Added **ResourceGenerator (recipe_type)**
- Added **DirtGeneration (custom_recipe)**

### Changed
- Modified **WoodenGeneratorOnBlockRightclicked (procedure)**

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-05

### Added
- Added **Dirt (recipe_type)**

### Changed
- Modified **ShowGeneratorResource (blockoverlay)**

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-05

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-05

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-05

### Changed
- Modified **ShowGeneratorResource (blockoverlay)**
- Modified **WoodenGeneratorOnTickUpdate (procedure)**

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-05

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-05

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-05

### Refactored
- Workspace settings refactored (Mod ID: skyblock_resources, Mod Name: Skyblock Resources, Package: net.drakma.skyblockresources)

## [2.2.0] - 2026-09-05

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-05

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-05

### Refactored
- Workspace settings refactored (Mod ID: skyblock_resources, Mod Name: Skyblock Resources, Package: net.drakma.skyblockresources)

## [2.2.0] - 2026-09-05

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-05

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-05

### Changed
- Modified **ShowGeneratorResource (blockoverlay)**

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-03

### Changed
- Modified **ShowGeneratorResource (blockoverlay)**

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-03

### Changed
- Modified **ShowGeneratorResource (blockoverlay)**

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-03

### Changed
- Modified **ShowGeneratorResource (blockoverlay)**

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-03

### Changed
- Modified **ShowGeneratorResource (blockoverlay)**
- Modified **WoodenGeneratorOnTickUpdate (procedure)**

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-03

### Changed
- Modified **WoodenGeneratorOnBlockRightclicked (procedure)**
- Modified **ShowGeneratorResource (blockoverlay)**
- Modified **WoodenGeneratorOnBlockRightclicked (procedure)**

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-03

### Changed
- Modified **WoodenGeneratorOnTickUpdate (procedure)**
- Modified **WoodenGeneratorOnTickUpdate (procedure)**

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-03

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-03

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-03

### Changed
- Modified **WoodenGeneratorOnTickUpdate (procedure)**

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-03

### Changed
- Modified **ShowGeneratorResource (blockoverlay)**

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-03

### Changed
- Modified **ShowGeneratorResource (blockoverlay)**

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-03

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-03

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-03

### Changed
- Modified **ShowGeneratorResource (blockoverlay)**
- Modified **ShowGeneratorResource (blockoverlay)**

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-03

### Changed
- Modified **GeneratorBlockAdded (procedure)**
- Modified **WoodenGenerator (block)**
- Modified **ShowGeneratorResource (blockoverlay)**

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-03

### Changed
- Modified **WoodenGeneratorOnTickUpdate (procedure)**
- Modified **GeneratorBlockAdded (procedure)**
- Modified **WoodenGenerator (block)**

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-03

### Changed
- Modified **ShowGeneratorResource (blockoverlay)**
- Modified **Screwdriver (item)**
- Modified **ShowGeneratorResource (blockoverlay)**

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-03

### Changed
- Modified **ShowGeneratorResource (blockoverlay)**

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-03

### Changed
- Modified **WoodenGenerator (block)**
- Modified **ShowGeneratorResource (blockoverlay)**

### Resources & Assets
- Added gui texture: src/main/resources/assets/skyblock_resources/textures/screens/ouput.png

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-03

### Changed
- Modified **WoodenGenerator (block)**

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-03

### Changed
- Modified **WoodenGenerator (block)**
- Modified **ShowGeneratorResource (blockoverlay)**
- Modified **WoodenGenerator (block)**

### Resources & Assets
- Deleted resource asset: models/wooden_generator.json.textures
- Deleted json 3d model: models/wooden_generator.json
- Added resource asset: models/wooden_generator2.json.textures
- Added json 3d model: models/wooden_generator2.json

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-03

### Changed
- Modified **WoodenGeneratorOnTickUpdate (procedure)**
- Modified **Configuration (config)**

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-03

### Changed
- Modified **WoodenGeneratorOnTickUpdate (procedure)**

## [2.2.0] - 2026-09-03

### Changed
- Modified **WoodenGeneratorOnTickUpdate (procedure)**

## [2.2.0] - 2026-09-03

### Changed
- Modified **WoodenGeneratorOnTickUpdate (procedure)**

## [2.2.0] - 2026-09-03

### Changed
- Modified **GeneratorBlockAdded (procedure)**
- Modified **WoodenGeneratorOnTickUpdate (procedure)**

## [2.2.0] - 2026-09-03

### Changed
- Modified **WoodenGeneratorOnTickUpdate (procedure)**
- Modified **WoodenGeneratorOnTickUpdate (procedure)**

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-03

### Changed
- Modified **WoodenGenerator (block)**

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-03

### Changed
- Modified **WoodenGenerator (block)**

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-03

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-03

### Changed
- Modified **WoodenGeneratorOnTickUpdate (procedure)**
- Modified **WoodenGenerator (block)**
- Modified **WoodenGeneratorOnTickUpdate (procedure)**

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-03

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-03

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-03

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-03

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-03

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-03

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-02

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-02

### Changed
- Modified **WoodenGeneratorOnTickUpdate (procedure)**
- Modified **GeneratorBlockAdded (procedure)**
- Modified **WoodenGeneratorOnBlockRightclicked (procedure)**
- Modified **WoodenGenerator (block)**

## [2.2.0] - 2026-09-02

### Changed
- Modified **WoodenGeneratorOnTickUpdate (procedure)**

## [2.2.0] - 2026-09-02

### Added
- Added **TextToDirection (procedure)**

### Changed
- Modified **WoodenGeneratorOnTickUpdate (procedure)**
- Modified **TextToDirection (procedure)**

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-02

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-02

### Refactored
- Workspace settings refactored (Mod ID: skyblock_resources, Mod Name: Skyblock Resources, Package: net.drakma.skyblockresources)

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-02

### Changed
- Modified **ShowGeneratorResource (blockoverlay)**

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-02

### Changed
- Modified **WoodenGeneratorOnBlockRightclicked (procedure)**
- Modified **ShowGeneratorResource (blockoverlay)**

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-02

### Changed
- Modified **WoodenGenerator (block)**

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-02

### Added
- Added **ShowGeneratorResource (blockoverlay)**

### Changed
- Modified **WoodenGeneratorOnBlockRightclicked (procedure)**

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-02

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-02

### Rebuilds & Maintenance
- Workspace rebuilt successfully

## [2.2.0] - 2026-09-02

### Changed
- Modified **WoodenGenerator (block)**

### Rebuilds & Maintenance
- Workspace rebuilt successfully

