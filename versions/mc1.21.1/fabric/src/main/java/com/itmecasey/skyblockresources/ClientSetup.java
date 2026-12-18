package com.itmecasey.skyblockresources;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;

import com.itmecasey.skyblockresources.compat.OverlayRender;
import com.itmecasey.skyblockresources.network.SkyblockResourcesModVariables;

/** Client-only setup: world-render overlays and network receivers. */
public final class ClientSetup implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		WorldRenderEvents.AFTER_ENTITIES.register(context -> {
			CropGeneratorOverlay.render(context);
			TreeGeneratorOverlay.render(context);
			ShowGeneratorResource.render(context);
			OverlayRender.flush();
		});
		SkyblockResourcesModVariables.registerClient();
	}
}
