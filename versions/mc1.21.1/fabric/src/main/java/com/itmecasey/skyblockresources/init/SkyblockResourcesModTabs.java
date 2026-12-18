package com.itmecasey.skyblockresources.init;

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

import com.itmecasey.skyblockresources.SkyblockResourcesMod;
import com.itmecasey.skyblockresources.loader.RegistryEntry;

public class SkyblockResourcesModTabs {
	public static final RegistryEntry<CreativeModeTab> CREATIVE_TAB = register("creative_tab",
			FabricItemGroup.builder()
					.title(Component.translatable("item_group.skyblock_resources.creative_tab"))
					.icon(() -> new ItemStack(SkyblockResourcesModBlocks.NETHERITE_GENERATOR.get()))
					.displayItems((parameters, tabData) -> {
						tabData.accept(SkyblockResourcesModBlocks.WOODEN_GENERATOR.get().asItem());
						tabData.accept(SkyblockResourcesModBlocks.STONE_GENERATOR.get().asItem());
						tabData.accept(SkyblockResourcesModBlocks.IRON_GENERATOR.get().asItem());
						tabData.accept(SkyblockResourcesModBlocks.DIAMOND_GENERATOR.get().asItem());
						tabData.accept(SkyblockResourcesModBlocks.NETHERITE_GENERATOR.get().asItem());
						tabData.accept(SkyblockResourcesModItems.SCREWDRIVER.get());
						tabData.accept(SkyblockResourcesModItems.STONE_UPGRADE.get());
						tabData.accept(SkyblockResourcesModItems.IRON_UPGRADE.get());
						tabData.accept(SkyblockResourcesModItems.DIAMOND_UPGRADE.get());
						tabData.accept(SkyblockResourcesModItems.NETHERITE_UPGRADE.get());
						tabData.accept(SkyblockResourcesModBlocks.WOODEN_TREE_GENERATOR.get().asItem());
						tabData.accept(SkyblockResourcesModBlocks.STONE_TREE_GENERATOR.get().asItem());
						tabData.accept(SkyblockResourcesModBlocks.IRON_TREE_GENERATOR.get().asItem());
						tabData.accept(SkyblockResourcesModBlocks.DIAMOND_TREE_GENERATOR.get().asItem());
						tabData.accept(SkyblockResourcesModBlocks.NETHERITE_TREE_GENERATOR.get().asItem());
						tabData.accept(SkyblockResourcesModBlocks.WOODEN_CROP_GENERATOR.get().asItem());
						tabData.accept(SkyblockResourcesModBlocks.STONE_CROP_GENERATOR.get().asItem());
						tabData.accept(SkyblockResourcesModBlocks.IRON_CROP_GENERATOR.get().asItem());
						tabData.accept(SkyblockResourcesModBlocks.DIAMOND_CROP_GENERATOR.get().asItem());
						tabData.accept(SkyblockResourcesModBlocks.NETHERITE_CROP_GENERATOR.get().asItem());
					})
					.build());

	public static void register() {
		// Static fields register tabs eagerly.
	}

	private static RegistryEntry<CreativeModeTab> register(String name, CreativeModeTab tab) {
		ResourceLocation id = ResourceLocation.fromNamespaceAndPath(SkyblockResourcesMod.MODID, name);
		CreativeModeTab registered = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, id, tab);
		return new RegistryEntry<>(id, registered);
	}
}
