# Mod matrix for pre-generated recipes

Updated: **2026-12-18** (live Modrinth + CurseForge API scan across all **18 supported builds**: `1.20.1`, `1.21.1`, `26.1.2`, `26.2`, `26.3`, `26.4` x `Forge`, `NeoForge`, `Fabric`).

Legend: **Fg** = Forge, **NF** = NeoForge, **Fb** = Fabric, `-` = no release found on Modrinth or CurseForge for that version/loader.

## Data & override layout

- **`common/`** (`3,793` files): Holds portable recipes across **66 mod ids** (plus `186` tree `.nbt` structures in `common/data/skyblock_resources/structure/`). `tools/common-data.gradle` rewrites `neoforge:conditions` into `forge:conditions` for Forge and `fabric:load_conditions` for Fabric, so every build shares these automatically.
- **`overrides/1.20.1/`**: 1.20.1-specific drop tables and `.delete` markers for items added only in 1.21.1+.
- **`overrides/1.21.1/`**: 1.21.1-specific overrides shared by NeoForge, Fabric, and Forge.
- **`overrides/1.21.1-forge/`**: Forge 1.21.1 differences (`biomesoplenty`, `biomeswevegone`, `regions_unexplored`, and tags).
- **`overrides/26.1.2/` & `overrides/26.2/`**: `.delete` markers for items removed in 26.x (`terrestria` basalt blocks, `wilderwild:wildflowers`).
- **`overrides/26.3/`**: Biomes O' Plenty `26.3` remapping (`maple_sapling` replacing colored maples; brimstone removed) plus `26.x` `.delete` markers.
- **`overrides/26.4/`**: Same `26.3` overrides plus `minecraft:poplar_sapling` recipes.

### Effective recipe coverage per build

| Versions | Forge | NeoForge | Fabric |
|---|---|---|---|
| **1.20.1** | 65 mods (1,701 tree / 1,093 crop / 684 compat) | 65 mods (1,701 tree / 1,093 crop / 684 compat) | 65 mods (1,701 tree / 1,093 crop / 684 compat) |
| **1.21.1** | 66 mods (1,770 tree / 1,018 crop / 624 compat) | 66 mods (1,770 tree / 1,019 crop / 624 compat) | 66 mods (1,770 tree / 1,019 crop / 624 compat) |
| **26.1.2 / 26.2** | 66 mods (1,767 tree / 1,017 crop / 598 compat) | 66 mods (1,767 tree / 1,017 crop / 598 compat) | 66 mods (1,767 tree / 1,017 crop / 598 compat) |
| **26.3** | 66 mods (1,761 tree / 1,017 crop / 594 compat) | 66 mods (1,761 tree / 1,017 crop / 594 compat) | 66 mods (1,761 tree / 1,017 crop / 594 compat) |
| **26.4** | 66 mods (1,764 tree / 1,017 crop / 594 compat) | 66 mods (1,764 tree / 1,017 crop / 594 compat) | 66 mods (1,764 tree / 1,017 crop / 594 compat) |

## Mod availability & recipe matrix (72 mods)

`Recipes (T / C / B)` shows unique tree saplings (`T`), crop recipes (`C`), and resource compat recipes (`B`). `Tree NBTs` shows captured `.nbt` structures in `common/data/skyblock_resources/structure/` (missing trees automatically fall back to `minecraft_oak_sapling.nbt` in all 18 builds).

| Mod | Adds | 1.20.1 | 1.21.1 | 26.1.2 | 26.2 | 26.3 | 26.4 | Recipes (T / C / B) | Tree NBTs | Where |
|---|---|:-:|:-:|:-:|:-:|:-:|:-:|:-:|:-:|---|
| Biomes O' Plenty | saplings, flowers, soils (mud/sand/stone variants) | Fg/NF/Fb | Fg/NF/Fb | Fg/NF/Fb | Fg/NF/Fb | Fg/NF/Fb | Fg/NF/Fb | 22 / 23 / 16 | 19 / 22 | `common`, `1.20.1`, `1.21.1`, `1.21.1-forge`, `26.3`, `26.4` |
| Regions Unexplored | saplings, flowers/plants, bioshrooms, stone & soil variants | Fg/Fb | Fg/NF/Fb | NF/Fb | - | - | - | 40 / 107 / 34 | 33 / 40 | `common`, `1.20.1`, `1.21.1`, `1.21.1-forge` |
| Nature's Spirit | saplings, plants, soils | Fg/Fb | NF/Fb | NF/Fb | - | - | - | 22 / 26 / 29 | 22 / 22 | `common`, `1.20.1`, `1.21.1` |
| Croptopia | crops, fruit/nut trees (CurseForge) | Fg/Fb | NF/Fb | NF/Fb | NF/Fb | NF/Fb | NF/Fb | 27 / 58 / 0 | 27 / 27 | `common` |
| Ecologics | saplings (coconut, walnut, maple), prickly pear | Fg/Fb | NF/Fb | NF/Fb | NF/Fb | NF/Fb | NF/Fb | 3 / 1 / 0 | 2 / 3 | `common`, `1.20.1` |
| EvilCraft | undead saplings | Fg/NF | NF | NF | NF | NF | NF | 1 / 0 / 0 | 1 / 1 | `common` |
| Forbidden Arcanus | aurum saplings, crops, stone variants | Fg | NF | NF | NF | NF | - | 1 / 4 / 8 | 1 / 1 | `common`, `1.20.1` |
| Integrated Dynamics | menril saplings | Fg/NF | NF | NF | NF | NF | NF | 1 / 0 / 0 | 1 / 1 | `common`, `1.20.1`, `1.21.1` |
| Occultism | otherworld saplings, plants, stone variants | Fg/NF | NF | NF | NF | NF | NF | 1 / 2 / 16 | 2 / 1 | `common`, `1.20.1`, `1.21.1` |
| The Twilight Forest | saplings, plants, stone variants (CurseForge) | Fg/NF | NF/Fb | NF/Fb | NF/Fb | NF | - | 10 / 5 / 8 | 10 / 10 | `common`, `1.20.1`, `1.21.1` |
| The Undergarden | saplings, plants, depthrock/soils | Fg/NF | NF | NF | - | - | - | 3 / 14 / 10 | 3 / 3 | `common`, `1.20.1`, `1.21.1` |
| Allthemodium | saplings, herbs, ancient dirt/stone (CurseForge) | Fg/NF | NF | NF | - | - | - | 3 / 3 / 9 | 0 / 3 | `common`, `1.20.1`, `1.21.1` |
| Mystical Agriculture | essence crops, farmlands | Fg | NF | NF | - | - | - | 0 / 142 / 0 | - | `common`, `1.20.1` |
| Mystical Agradditions | essence blocks/ores (crops via Mystical Agriculture) | Fg | NF | NF | - | - | - | none | - | none |
| Applied Energistics 2 | certus/sky stone, flawless crystals | Fg/NF/Fb | NF | NF | NF | NF | - | 0 / 0 / 3 | - | `common` |
| Create | stone variants (limestone, scoria, etc.) | Fg/NF | NF | - | - | - | - | 0 / 0 / 23 | - | `common` |
| Create: Integrated Farming | no standalone plants/raw blocks | - | NF | - | - | - | - | none | - | none |
| Ex Deorum | sieve materials, compressed blocks | Fg/NF | NF | NF | NF | - | - | 0 / 0 / 13 | - | `common` |
| Ex Nihilo: Sequentia | crushed blocks, dusts, soils | Fg/NF | - | - | - | - | - | 0 / 0 / 20 | - | `common`, `1.20.1` |
| Quark | blossom/ancient saplings, glow shroom, stone variants | Fg/NF | NF | - | - | - | - | 6 / 1 / 15 | 0 / 6 | `common`, `1.20.1` |
| Oh The Biomes We've Gone | saplings, flowers, stone/soil variants | Fg/NF/Fb | Fg/NF/Fb | - | - | - | - | 44 / 81 / 55 | 0 / 44 | `common`, `1.20.1`, `1.21.1-forge` |
| Oh The Trees You'll Grow | worldgen only (no items) | Fg/NF/Fb | Fg/NF/Fb | Fg/NF/Fb | Fg/NF/Fb | Fg/NF/Fb | - | none | - | none |
| Terralith | worldgen only (no items) | Fg/NF/Fb | Fg/NF/Fb | NF/Fb | NF/Fb | NF/Fb | - | none | - | none |
| Productive Trees | sapling variety (162–163 modded trees) | Fg/NF | NF | NF | - | - | - | 163 / 0 / 0 | 0 / 163 | `common`, `1.20.1` |
| ArborFirmaCraft | TFC-style saplings & trees | Fg/NF | NF | - | - | - | - | 59 / 0 / 0 | 0 / 59 | `common`, `1.20.1` |
| Firmalife | wild grape crops (trees use TFC blocks) | Fg/NF | Fg/NF | - | - | - | - | 0 / 2 / 0 | - | `common` |
| Pam's HarvestCraft 2 - Trees | fruit/nut trees (CurseForge) | Fg | NF | - | NF | - | - | 50 / 0 / 0 | 0 / 50 | `common`, `1.20.1` |
| Pam's HarvestCraft 2 - Crops | crops (CurseForge) | Fg | NF | - | NF | - | - | 0 / 97 / 0 | - | `common`, `1.20.1` |
| [Let's Do] BloomingNature | saplings, flowers, plants, stones | Fg/NF/Fb | NF/Fb | - | - | - | - | 11 / 37 / 20 | 0 / 11 | `common`, `1.20.1` |
| [Let's Do] Meadow | saplings, flowers, stones | Fg/NF/Fb | NF/Fb | - | - | - | - | 3 / 7 / 4 | 0 / 3 | `common`, `1.20.1` |
| Atmospheric | saplings, plants, arid sands | Fg/NF | NF | - | - | - | - | 10 / 9 / 16 | 0 / 10 | `common`, `1.20.1` |
| Autumnity | maple saplings, foul berries | Fg/NF | NF | - | - | - | - | 4 / 1 / 0 | 0 / 4 | `common`, `1.20.1` |
| Environmental | saplings (cherry/willow/pine/etc.), plants | Fg/NF | NF | - | - | - | - | 9 / 19 / 0 | 0 / 9 | `common`, `1.20.1` |
| Upgrade Aquatic | river sapling, sea plants, corals, kelpy cobblestone | Fg/NF | NF | - | - | - | - | 1 / 15 / 4 | 0 / 1 | `common`, `1.20.1` |
| The Aether | skyroot/golden oak saplings, flowers, aether dirt/holystone | Fg/NF/Fb | NF/Fb | - | - | - | - | 2 / 4 / 13 | 0 / 2 | `common`, `1.20.1` |
| Ars Nouveau | archwood saplings, sourceberry, magebloom | Fg/NF | NF | - | - | - | - | 4 / 2 / 0 | 0 / 4 | `common`, `1.20.1` |
| Alex's Caves | saplings, cave plants, stone/soil variants | Fg/NF | - | - | - | - | - | 4 / 6 / 16 | 0 / 4 | `common` |
| Biome Makeover | saplings, plants, soils | Fg/NF/Fb | - | - | - | - | - | 4 / 11 / 5 | 0 / 4 | `common` |
| Blue Skies | saplings, plants, soils/stone variants | Fg/NF | - | - | - | - | - | 8 / 26 / 55 | 0 / 8 | `common` |
| Bountiful Fares | saplings, crops, wild plants | Fb | NF/Fb | - | - | - | - | 8 / 12 / 0 | 0 / 8 | `common` |
| Deeper and Darker | echo saplings, plants, sculk/gloomslate stones | Fg/Fb | NF/Fb | - | - | - | - | 1 / 3 / 17 | 0 / 1 | `common`, `1.20.1` |
| Eidolon: Repraised | illwood saplings, plants (`eidolon` 1.20.1 / `eidolon_repraised` 1.21.1) | Fg/NF | NF | - | - | - | - | 2 / 5 / 0 | 0 / 2 | `common` |
| Expanded Delight | cinnamon sapling, crops | Fb | NF | - | - | - | - | 1 / 9 / 0 | 0 / 1 | `common` |
| Farmer's Delight | crops (cabbage, onion, rice, tomato); Refabricated uses same modid | Fg/NF | NF | - | - | - | - | 0 / 8 / 0 | - | `common`, `1.20.1` |
| Farmer's Delight Refabricated | Fabric port of Farmer's Delight (shares `farmersdelight` recipes) | Fb | Fb | Fb | Fb | Fb | Fb | via `farmersdelight` | - | `common` (`farmersdelight`) |
| Galosphere | sapling, lichen, stone/tuff variants | Fg/Fb | NF/Fb | - | - | - | - | 1 / 1 / 12 | 0 / 1 | `common`, `1.20.1` |
| Gardens of the Dead | nether fungi | Fg/Fb | NF/Fb | - | - | - | - | 0 / 2 / 0 | - | `common`, `1.20.1` |
| Immersive Engineering | hemp | Fg/NF | NF | - | - | - | - | 0 / 1 / 0 | - | `common` |
| Promenade | saplings (palm, cherry oak, maple, dark amaranth), blueberries | Fb | NF/Fb | Fb | Fb | NF/Fb | - | 7 / 2 / 0 | 0 / 7 | `common` |
| Tinkers' Construct | slimy saplings/grass/dirt, stone | Fg/NF | - | - | - | - | - | 3 / 2 / 20 | 0 / 3 | `common` |
| Thermal Foundation | rubberwood sapling, oil sands | Fg/NF | - | - | - | - | - | 1 / 0 / 8 | 0 / 1 | `common` |
| Thermal Cultivation | crops | Fg/NF | - | - | - | - | - | 0 / 22 / 0 | - | `common` |
| Ube's Delight | crops (ginger, garlic, lemongrass, ube) | Fg/NF/Fb | NF/Fb | Fb | Fb | Fb | - | 0 / 8 / 0 | - | `common` |
| Vintage Delight | magic peanut, crops | Fg | - | - | - | - | - | 1 / 5 / 0 | 0 / 1 | `common` |
| Ad Astra | mushrooms, planet stone/soil/sand blocks | Fg/Fb | NF/Fb | - | - | - | - | 0 / 2 / 40 | - | `common`, `1.20.1` |
| Botania | mystical/double flowers, mushrooms, livingrock/livingwood | Fg/NF/Fb | - | - | - | - | - | 0 / 64 / 4 | - | `common` |
| Botany Pots | pots only (no plants/raw blocks) | Fg/NF/Fb | NF/Fb | - | - | - | - | none | - | none |
| Expanded Ecosphere | worldgen only (no items) | Fg/NF/Fb | NF/Fb | - | - | - | - | none | - | none |
| Wilder Wild | baobab, coconut palm, cypress, willow, maples, flowers, water plants, soils/stones | Fb | Fb | Fb | NF/Fb | NF/Fb | - | 7 / 18 / 16 | 7 / 7 | `common`, `26.1.2`–`26.4` (`.delete`) |
| BetterEnd | End trees, crops/mushrooms, End stones & dusts | Fb | Fb | Fb | Fb | NF/Fb | - | 10 / 7 / 9 | 10 / 10 | `common` |
| BetterNether | Nether trees/fungi, Nether bushes, soul sandstone | Fb | Fb | Fb | Fb | NF/Fb | - | 3 / 7 / 1 | 3 / 3 | `common` |
| Cobblemon | Apricorn & saccharine trees, 70 berries, 6 mints, crops | Fg/Fb | NF/Fb | - | - | - | - | 8 / 84 / 0 | 8 / 8 | `common` |
| [Let's Do] Vinery | dark cherry & apple trees, 6 grape varieties | Fg/NF/Fb | NF/Fb | - | - | - | - | 2 / 6 / 0 | 2 / 2 | `common` |
| [Let's Do] Farm & Charm | corn, oat, barley, lettuce, onion, tomato, strawberry, packed dirt | Fg/NF/Fb | NF/Fb | - | - | - | - | 0 / 15 / 5 | - | `common` |
| [Let's Do] HerbalBrews | coffee, tea, rooibos, yerba mate, lavender, hibiscus | Fg/NF/Fb | NF/Fb | - | - | - | - | 0 / 9 / 0 | - | `common` |
| [Let's Do] Beachparty | palm sprout tree (sand only), sandwaves | Fg/NF/Fb | NF/Fb | - | - | - | - | 1 / 0 / 4 | 1 / 1 | `common` |
| Supplementaries | flax (farmland) & wild flax (sand) | Fg/NF/Fb | NF/Fb | NF/Fb | - | - | - | 0 / 2 / 0 | - | `common` |
| Cultural Delights | avocado & lemon trees, corn, cucumber, eggplant, beanstalk, agave | Fg | NF/Fb | Fb | Fb | Fb | Fb | 2 / 10 / 0 | 2 / 2 | `common` |
| Terrestria | 13 biome trees (redwood, sakura, hemlock, palms, etc.), cacti, basalt soils/stones | Fb | Fb | Fb | Fb | Fb | - | 13 / 5 / 17 | 13 / 13 | `common`, `26.1.2`–`26.4` (`.delete`) |
| Cinderscapes | umbral fungus tree, Nether crops, ash & quartz blocks | Fb | Fb | Fb | Fb | Fb | - | 1 / 5 / 6 | 1 / 1 | `common` |
| Traverse | fir & 4 autumnal trees | Fb | Fb | Fb | Fb | - | - | 5 / 0 / 0 | 5 / 5 | `common` |
| Tech Reborn | rubber tree sapling | Fb | Fb | Fb | Fb | Fb | Fb | 1 / 0 / 0 | 1 / 1 | `common` |

## Remaining notes

1. **All 14 target content mods scanned & integrated**: `BetterEnd`, `BetterNether`, `Wilder Wild`, `Cobblemon`, `[Let's Do] Vinery`, `[Let's Do] Farm & Charm`, `[Let's Do] HerbalBrews`, `[Let's Do] Beachparty`, `Supplementaries`, `Cultural Delights`, `Terrestria`, `Cinderscapes`, `Traverse`, and `Tech Reborn` (`53` new tree `.nbt` structures captured and strict soil placement enforced: End soils for BetterEnd, Nether soils for BetterNether/Cinderscapes, sand for Beachparty palm sprout, water for aquatic plants, crop soils for farmland crops).
2. **Vanilla `26.4`:** Complete (`12 / 12` tree `.nbt` structures including `minecraft_poplar_sapling.nbt` and `60` crop recipes).
3. **Legacy `.nbt` oak fallback (`minecraft_oak_sapling.nbt`):** Active across all 18 builds for older/legacy tree recipes without captured `.nbt`s (`9` saplings across `common`/`26.x`: `biomesoplenty:maple_sapling`, `ecologics:maple_sapling`, `allthemodium` 3, `regions_unexplored` 4; `5` in `1.20.1`/`1.21.1` `biomesoplenty`/`regions_unexplored`; and `407` across the 26 promoted `1.20.1`/`1.21.1` mods).
