package com.itmecasey.skyblockresources.init;

import java.util.function.Function;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

import com.itmecasey.skyblockresources.SkyblockResourcesMod;
import com.itmecasey.skyblockresources.item.ScrewdriverItem;
import com.itmecasey.skyblockresources.item.UpgradeCardItem;
import com.itmecasey.skyblockresources.loader.RegistryEntry;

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
		// Static fields register items eagerly in class-init order.
	}

	private static <I extends Item> RegistryEntry<Item> register(String name, Function<Item.Properties, ? extends I> supplier) {
		ResourceLocation id = ResourceLocation.fromNamespaceAndPath(SkyblockResourcesMod.MODID, name);
		I item = Registry.register(BuiltInRegistries.ITEM, id, supplier.apply(new Item.Properties()));
		return new RegistryEntry<>(id, item);
	}

	private static RegistryEntry<Item> block(RegistryEntry<Block> block) {
		return block(block, new Item.Properties());
	}

	private static RegistryEntry<Item> block(RegistryEntry<Block> block, Item.Properties properties) {
		ResourceLocation id = ResourceLocation.fromNamespaceAndPath(SkyblockResourcesMod.MODID, block.getId().getPath());
		Item item = Registry.register(BuiltInRegistries.ITEM, id, new BlockItem(block.get(), properties));
		return new RegistryEntry<>(id, item);
	}
}
