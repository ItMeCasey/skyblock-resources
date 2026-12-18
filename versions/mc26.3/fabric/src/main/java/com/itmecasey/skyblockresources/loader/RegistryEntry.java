package com.itmecasey.skyblockresources.loader;

import net.minecraft.resources.Identifier;

import java.util.function.Supplier;

/** Holds a registered object alongside its registry ID so item/block helpers can inspect both. */
public final class RegistryEntry<T> implements Supplier<T> {
	private final Identifier id;
	private final T value;

	public RegistryEntry(Identifier id, T value) {
		this.id = id;
		this.value = value;
	}

	public Identifier getId() {
		return id;
	}

	@Override
	public T get() {
		return value;
	}
}
