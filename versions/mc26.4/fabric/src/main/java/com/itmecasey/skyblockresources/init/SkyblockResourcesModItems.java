package com.itmecasey.skyblockresources.init;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

import com.itmecasey.skyblockresources.SkyblockResourcesMod;
import com.itmecasey.skyblockresources.item.ScrewdriverItem;
import com.itmecasey.skyblockresources.item.UpgradeCardItem;
import com.itmecasey.skyblockresources.loader.RegistryEntry;

import java.util.function.Function;

public class SkyblockResourcesModItems {
	public static final RegistryEntry<Item> WOODEN_GENERATOR = block(SkyblockResourcesModBlocks.WOODEN_GENERATOR);
	public static final RegistryEntry<Item> STONE_GENERATOR = block(SkyblockResourcesModBlocks.STONE_GENERATOR);
	public static final RegistryEntry<Item> IRON_GENERATOR = block(SkyblockResourcesModBlocks.IRON_GENERATOR);
	public static final RegistryEntry<Item> DIAMOND_GENERATOR = block(SkyblockResourcesModBlocks.DIAMOND_GENERATOR);
	public static final RegistryEntry<Item> NETHERITE_GENERATOR = block(SkyblockResourcesModBlocks.NETHERITE_GENERATOR);
	public static final RegistryEntry<Item> STONE_UPGRADE = register("stone_upgrade", props -> new UpgradeCardItem(props, 1));
	public static final RegistryEntry<Item> IRON_UPGRADE = register("iron_upgrade", props -> new UpgradeCardItem(props, 2));
	public static final RegistryEntry<Item> DIAMOND_UPGRADE = register("diamond_upgrade", props -> new UpgradeCardItem(props, 3));
	public static final RegistryEntry<Item> NETHERITE_UPGRADE = register("netherite_upgrade", props -> new UpgradeCardItem(props, 4));
	public static final RegistryEntry<Item> SCREWDRIVER = register("screwdriver", ScrewdriverItem::new);
	public static final RegistryEntry<Item> WOODEN_TREE_GENERATOR = block(SkyblockResourcesModBlocks.WOODEN_TREE_GENERATOR);
	public static final RegistryEntry<Item> STONE_TREE_GENERATOR = block(SkyblockResourcesModBlocks.STONE_TREE_GENERATOR);
	public static final RegistryEntry<Item> IRON_TREE_GENERATOR = block(SkyblockResourcesModBlocks.IRON_TREE_GENERATOR);
	public static final RegistryEntry<Item> DIAMOND_TREE_GENERATOR = block(SkyblockResourcesModBlocks.DIAMOND_TREE_GENERATOR);
	public static final RegistryEntry<Item> NETHERITE_TREE_GENERATOR = block(SkyblockResourcesModBlocks.NETHERITE_TREE_GENERATOR);
	public static final RegistryEntry<Item> WOODEN_CROP_GENERATOR = block(SkyblockResourcesModBlocks.WOODEN_CROP_GENERATOR);
	public static final RegistryEntry<Item> STONE_CROP_GENERATOR = block(SkyblockResourcesModBlocks.STONE_CROP_GENERATOR);
	public static final RegistryEntry<Item> IRON_CROP_GENERATOR = block(SkyblockResourcesModBlocks.IRON_CROP_GENERATOR);
	public static final RegistryEntry<Item> DIAMOND_CROP_GENERATOR = block(SkyblockResourcesModBlocks.DIAMOND_CROP_GENERATOR);
	public static final RegistryEntry<Item> NETHERITE_CROP_GENERATOR = block(SkyblockResourcesModBlocks.NETHERITE_CROP_GENERATOR);

	public static void register() {
		// Static fields register eagerly in declaration order when this class loads.
	}

	private static RegistryEntry<Item> register(String name, Function<Item.Properties, ? extends Item> supplier) {
		Identifier id = Identifier.fromNamespaceAndPath(SkyblockResourcesMod.MODID, name);
		Item item = Registry.register(BuiltInRegistries.ITEM, id, supplier.apply(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, id))));
		return new RegistryEntry<>(id, item);
	}

	private static RegistryEntry<Item> block(RegistryEntry<Block> block) {
		Identifier id = block.getId();
		Item item = Registry.register(BuiltInRegistries.ITEM, id, new BlockItem(block.get(), new Item.Properties().setId(ResourceKey.create(Registries.ITEM, id))));
		return new RegistryEntry<>(id, item);
	}
}
