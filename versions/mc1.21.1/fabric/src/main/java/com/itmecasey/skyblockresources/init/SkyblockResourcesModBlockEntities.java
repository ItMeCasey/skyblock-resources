package com.itmecasey.skyblockresources.init;

import java.util.List;

import net.fabricmc.fabric.api.transfer.v1.item.InventoryStorage;
import net.fabricmc.fabric.api.transfer.v1.item.ItemStorage;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.WorldlyContainer;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;

import com.itmecasey.skyblockresources.SkyblockResourcesMod;
import com.itmecasey.skyblockresources.block.entity.*;
import com.itmecasey.skyblockresources.loader.RegistryEntry;

public class SkyblockResourcesModBlockEntities {
	public static final RegistryEntry<BlockEntityType<WoodenGeneratorBlockEntity>> WOODEN_GENERATOR = register("wooden_generator", SkyblockResourcesModBlocks.WOODEN_GENERATOR, WoodenGeneratorBlockEntity::new);
	public static final RegistryEntry<BlockEntityType<StoneGeneratorBlockEntity>> STONE_GENERATOR = register("stone_generator", SkyblockResourcesModBlocks.STONE_GENERATOR, StoneGeneratorBlockEntity::new);
	public static final RegistryEntry<BlockEntityType<IronGeneratorBlockEntity>> IRON_GENERATOR = register("iron_generator", SkyblockResourcesModBlocks.IRON_GENERATOR, IronGeneratorBlockEntity::new);
	public static final RegistryEntry<BlockEntityType<DiamondGeneratorBlockEntity>> DIAMOND_GENERATOR = register("diamond_generator", SkyblockResourcesModBlocks.DIAMOND_GENERATOR, DiamondGeneratorBlockEntity::new);
	public static final RegistryEntry<BlockEntityType<NetheriteGeneratorBlockEntity>> NETHERITE_GENERATOR = register("netherite_generator", SkyblockResourcesModBlocks.NETHERITE_GENERATOR, NetheriteGeneratorBlockEntity::new);
	public static final RegistryEntry<BlockEntityType<WoodenTreeGeneratorBlockEntity>> WOODEN_TREE_GENERATOR = register("wooden_tree_generator", SkyblockResourcesModBlocks.WOODEN_TREE_GENERATOR, WoodenTreeGeneratorBlockEntity::new);
	public static final RegistryEntry<BlockEntityType<StoneTreeGeneratorBlockEntity>> STONE_TREE_GENERATOR = register("stone_tree_generator", SkyblockResourcesModBlocks.STONE_TREE_GENERATOR, StoneTreeGeneratorBlockEntity::new);
	public static final RegistryEntry<BlockEntityType<IronTreeGeneratorBlockEntity>> IRON_TREE_GENERATOR = register("iron_tree_generator", SkyblockResourcesModBlocks.IRON_TREE_GENERATOR, IronTreeGeneratorBlockEntity::new);
	public static final RegistryEntry<BlockEntityType<DiamondTreeGeneratorBlockEntity>> DIAMOND_TREE_GENERATOR = register("diamond_tree_generator", SkyblockResourcesModBlocks.DIAMOND_TREE_GENERATOR, DiamondTreeGeneratorBlockEntity::new);
	public static final RegistryEntry<BlockEntityType<NetheriteTreeGeneratorBlockEntity>> NETHERITE_TREE_GENERATOR = register("netherite_tree_generator", SkyblockResourcesModBlocks.NETHERITE_TREE_GENERATOR, NetheriteTreeGeneratorBlockEntity::new);
	public static final RegistryEntry<BlockEntityType<CropGeneratorBlockEntity>> CROP_GENERATOR = registerMulti("crop_generator", CropGeneratorBlockEntity::new,
			SkyblockResourcesModBlocks.WOODEN_CROP_GENERATOR.get(),
			SkyblockResourcesModBlocks.STONE_CROP_GENERATOR.get(),
			SkyblockResourcesModBlocks.IRON_CROP_GENERATOR.get(),
			SkyblockResourcesModBlocks.DIAMOND_CROP_GENERATOR.get(),
			SkyblockResourcesModBlocks.NETHERITE_CROP_GENERATOR.get());

	public static final List<RegistryEntry<? extends BlockEntityType<? extends BlockEntity>>> ALL = List.of(
			WOODEN_GENERATOR, STONE_GENERATOR, IRON_GENERATOR, DIAMOND_GENERATOR, NETHERITE_GENERATOR,
			WOODEN_TREE_GENERATOR, STONE_TREE_GENERATOR, IRON_TREE_GENERATOR, DIAMOND_TREE_GENERATOR, NETHERITE_TREE_GENERATOR,
			CROP_GENERATOR);

	public static void register() {
		for (RegistryEntry<? extends BlockEntityType<? extends BlockEntity>> entry : ALL) {
			ItemStorage.SIDED.registerForBlockEntity((be, dir) -> InventoryStorage.of((WorldlyContainer) be, dir), entry.get());
		}
	}

	private static <T extends BlockEntity> RegistryEntry<BlockEntityType<T>> register(String registryName, RegistryEntry<Block> block, java.util.function.BiFunction<net.minecraft.core.BlockPos, net.minecraft.world.level.block.state.BlockState, T> supplier) {
		return registerMulti(registryName, supplier, block.get());
	}

	private static <T extends BlockEntity> RegistryEntry<BlockEntityType<T>> registerMulti(String registryName, java.util.function.BiFunction<net.minecraft.core.BlockPos, net.minecraft.world.level.block.state.BlockState, T> supplier, Block... blocks) {
		ResourceLocation id = ResourceLocation.fromNamespaceAndPath(SkyblockResourcesMod.MODID, registryName);
		BlockEntityType<T> type = Registry.register(BuiltInRegistries.BLOCK_ENTITY_TYPE, id, BlockEntityType.Builder.of(supplier::apply, blocks).build(null));
		return new RegistryEntry<>(id, type);
	}
}
