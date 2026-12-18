package com.itmecasey.skyblockresources.loader;

import net.fabricmc.fabric.api.transfer.v1.fluid.FluidStorage;
import net.fabricmc.fabric.api.transfer.v1.fluid.FluidVariant;
import net.fabricmc.fabric.api.transfer.v1.item.ItemStorage;
import net.fabricmc.fabric.api.transfer.v1.item.ItemVariant;
import net.fabricmc.fabric.api.transfer.v1.storage.Storage;

/** Block capability lookups backed by Fabric Transfer API. */
public final class Capabilities {
	private Capabilities() {
	}

	public static final class Item {
		public static final BlockCapability<ResourceHandler<ItemResource>> BLOCK = (level, pos, side) -> {
			Storage<ItemVariant> storage = ItemStorage.SIDED.find(level, pos, side);
			return storage == null ? null : new ItemHandlerAdapter(storage);
		};

		private Item() {
		}
	}

	public static final class Fluid {
		public static final BlockCapability<ResourceHandler<FluidResource>> BLOCK = (level, pos, side) -> {
			Storage<FluidVariant> storage = FluidStorage.SIDED.find(level, pos, side);
			return storage == null ? null : new FluidHandlerAdapter(storage);
		};

		private Fluid() {
		}
	}

	public static final class Energy {
		public static final BlockCapability<EnergyHandler> BLOCK = (level, pos, side) -> null;

		private Energy() {
		}
	}
}
