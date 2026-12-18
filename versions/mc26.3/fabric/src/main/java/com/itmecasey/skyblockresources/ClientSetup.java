package com.itmecasey.skyblockresources;

import java.lang.reflect.Field;
import java.util.Map;

import com.mojang.renderpearl.api.pipeline.RenderPipeline;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.rendering.v1.BlockEntityRendererRegistry;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;

import com.itmecasey.skyblockresources.init.SkyblockResourcesModBlockEntities;
import com.itmecasey.skyblockresources.init.SkyblockResourcesModRecipeTypes;
import com.itmecasey.skyblockresources.loader.client.RegisterRenderPipelinesEvent;
import com.itmecasey.skyblockresources.network.FabricNetwork;

/** Client-only setup: generator overlay renderer, render pipelines, and network receivers. */
public final class ClientSetup implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		BlockEntityRendererRegistry.register(SkyblockResourcesModBlockEntities.WOODEN_GENERATOR.get(), context -> new GeneratorOverlayRenderer());
		BlockEntityRendererRegistry.register(SkyblockResourcesModBlockEntities.STONE_GENERATOR.get(), context -> new GeneratorOverlayRenderer());
		BlockEntityRendererRegistry.register(SkyblockResourcesModBlockEntities.IRON_GENERATOR.get(), context -> new GeneratorOverlayRenderer());
		BlockEntityRendererRegistry.register(SkyblockResourcesModBlockEntities.DIAMOND_GENERATOR.get(), context -> new GeneratorOverlayRenderer());
		BlockEntityRendererRegistry.register(SkyblockResourcesModBlockEntities.NETHERITE_GENERATOR.get(), context -> new GeneratorOverlayRenderer());
		BlockEntityRendererRegistry.register(SkyblockResourcesModBlockEntities.WOODEN_TREE_GENERATOR.get(), context -> new GeneratorOverlayRenderer());
		BlockEntityRendererRegistry.register(SkyblockResourcesModBlockEntities.STONE_TREE_GENERATOR.get(), context -> new GeneratorOverlayRenderer());
		BlockEntityRendererRegistry.register(SkyblockResourcesModBlockEntities.IRON_TREE_GENERATOR.get(), context -> new GeneratorOverlayRenderer());
		BlockEntityRendererRegistry.register(SkyblockResourcesModBlockEntities.DIAMOND_TREE_GENERATOR.get(), context -> new GeneratorOverlayRenderer());
		BlockEntityRendererRegistry.register(SkyblockResourcesModBlockEntities.NETHERITE_TREE_GENERATOR.get(), context -> new GeneratorOverlayRenderer());
		BlockEntityRendererRegistry.register(SkyblockResourcesModBlockEntities.CROP_GENERATOR.get(), context -> new GeneratorOverlayRenderer());

		RegisterRenderPipelinesEvent pipelines = new RegisterRenderPipelinesEvent(ClientSetup::registerPipeline);
		CropGeneratorOverlay.onRegisterBlockOverlayPipelines(pipelines);
		TreeGeneratorOverlay.onRegisterBlockOverlayPipelines(pipelines);
		ShowGeneratorResource.onRegisterBlockOverlayPipelines(pipelines);

		FabricNetwork.registerClient();
		ClientPlayConnectionEvents.DISCONNECT.register((handler, client) -> SkyblockResourcesModRecipeTypes.RecipeSync.clear());
	}

	@SuppressWarnings("unchecked")
	private static void registerPipeline(RenderPipeline pipeline) {
		try {
			Field table = RenderPipelines.class.getDeclaredField("PIPELINES_BY_LOCATION");
			table.setAccessible(true);
			((Map<Identifier, RenderPipeline>) table.get(null)).putIfAbsent(pipeline.getLocation(), pipeline);
		} catch (ReflectiveOperationException | RuntimeException e) {
			SkyblockResourcesMod.LOGGER.warn("Could not add pipeline {} to the pipeline table; it will be compiled on first use", pipeline.getLocation(), e);
		}
	}
}
