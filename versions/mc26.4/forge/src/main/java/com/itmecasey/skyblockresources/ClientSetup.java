package com.itmecasey.skyblockresources;

import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraftforge.eventbus.api.bus.BusGroup;
import net.minecraftforge.registries.RegisterEvent;

import com.itmecasey.skyblockresources.init.SkyblockResourcesModBlockEntities;

/** Client-only setup: registers the generator overlay block entity renderer. */
public final class ClientSetup {
	private ClientSetup() {
	}

	public static void install(BusGroup modBus) {
		RegisterEvent.getBus(modBus).addListener(ClientSetup::registerRenderers);
	}

	private static void registerRenderers(RegisterEvent event) {
		if (!event.getRegistryKey().equals(ClientRegistries.BLOCK_ENTITY_RENDERER)) {
			return;
		}
		event.register(ClientRegistries.BLOCK_ENTITY_RENDERER, BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey(SkyblockResourcesModBlockEntities.WOODEN_GENERATOR.get()), () -> context -> new GeneratorOverlayRenderer());
		event.register(ClientRegistries.BLOCK_ENTITY_RENDERER, BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey(SkyblockResourcesModBlockEntities.STONE_GENERATOR.get()), () -> context -> new GeneratorOverlayRenderer());
		event.register(ClientRegistries.BLOCK_ENTITY_RENDERER, BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey(SkyblockResourcesModBlockEntities.IRON_GENERATOR.get()), () -> context -> new GeneratorOverlayRenderer());
		event.register(ClientRegistries.BLOCK_ENTITY_RENDERER, BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey(SkyblockResourcesModBlockEntities.DIAMOND_GENERATOR.get()), () -> context -> new GeneratorOverlayRenderer());
		event.register(ClientRegistries.BLOCK_ENTITY_RENDERER, BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey(SkyblockResourcesModBlockEntities.NETHERITE_GENERATOR.get()), () -> context -> new GeneratorOverlayRenderer());
		event.register(ClientRegistries.BLOCK_ENTITY_RENDERER, BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey(SkyblockResourcesModBlockEntities.WOODEN_TREE_GENERATOR.get()), () -> context -> new GeneratorOverlayRenderer());
		event.register(ClientRegistries.BLOCK_ENTITY_RENDERER, BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey(SkyblockResourcesModBlockEntities.STONE_TREE_GENERATOR.get()), () -> context -> new GeneratorOverlayRenderer());
		event.register(ClientRegistries.BLOCK_ENTITY_RENDERER, BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey(SkyblockResourcesModBlockEntities.IRON_TREE_GENERATOR.get()), () -> context -> new GeneratorOverlayRenderer());
		event.register(ClientRegistries.BLOCK_ENTITY_RENDERER, BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey(SkyblockResourcesModBlockEntities.DIAMOND_TREE_GENERATOR.get()), () -> context -> new GeneratorOverlayRenderer());
		event.register(ClientRegistries.BLOCK_ENTITY_RENDERER, BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey(SkyblockResourcesModBlockEntities.NETHERITE_TREE_GENERATOR.get()), () -> context -> new GeneratorOverlayRenderer());
		event.register(ClientRegistries.BLOCK_ENTITY_RENDERER, BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey(SkyblockResourcesModBlockEntities.CROP_GENERATOR.get()), () -> context -> new GeneratorOverlayRenderer());
	}
}
