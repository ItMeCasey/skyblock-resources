package com.itmecasey.skyblockresources.procedures;

import net.fabricmc.api.EnvType;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.Minecraft;

/** Client-only key state, kept behind a nested class so dedicated servers never load Minecraft's client classes. */
public final class ClientKeys {
	private ClientKeys() {
	}

	public static boolean controlDown() {
		return FabricLoader.getInstance().getEnvironmentType() == EnvType.CLIENT && Holder.controlDown();
	}

	private static final class Holder {
		static boolean controlDown() {
			return Minecraft.getInstance().hasControlDown();
		}
	}
}
