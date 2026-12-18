package com.itmecasey.skyblockresources;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;

import com.itmecasey.skyblockresources.init.SkyblockResourcesModBlockEntities;
import com.itmecasey.skyblockresources.init.SkyblockResourcesModRecipeTypes;
import com.itmecasey.skyblockresources.loader.RegistryEntry;
import com.itmecasey.skyblockresources.network.FabricNetwork;

/** Client-only setup: generator overlay renderer and network receivers. */
public final class ClientSetup implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		for (RegistryEntry<? extends BlockEntityType<? extends BlockEntity>> entry : SkyblockResourcesModBlockEntities.ALL) {
			RegistryEntry<? extends BlockEntityType<? extends BlockEntity>> captured = entry;
			Registry.register(BuiltInClientRegistries.BLOCK_ENTITY_RENDERER,
					BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey(captured.get()),
					context -> captured.get() == null ? null : new GeneratorOverlayRenderer<>());
		}
		FabricNetwork.registerClient();
		ClientPlayConnectionEvents.DISCONNECT.register((handler, client) -> SkyblockResourcesModRecipeTypes.RecipeSync.clear());
		if (System.getenv("SKYRES_SHOTS") != null) {
			try {
				Class.forName("com.itmecasey.skyblockresources.devtest.BeiTour").getMethod("register").invoke(null);
			} catch (ClassNotFoundException ignored) {
			} catch (ReflectiveOperationException e) {
				throw new RuntimeException("Failed to register BeiTour", e);
			}
		}
	}
}
