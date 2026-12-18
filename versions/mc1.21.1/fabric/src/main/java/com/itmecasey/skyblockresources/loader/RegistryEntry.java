package com.itmecasey.skyblockresources.loader;

import java.util.function.Supplier;

import net.minecraft.resources.ResourceLocation;

/** Holds a registered object alongside its registry ID so item/block helpers can inspect both. */
public final class RegistryEntry<T> implements Supplier<T> {
	private final ResourceLocation id;
	private final T value;

	public RegistryEntry(ResourceLocation id, T value) {
		this.id = id;
		this.value = value;
	}

	public ResourceLocation getId() {
		return id;
	}

	@Override
	public T get() {
		return value;
	}
}
