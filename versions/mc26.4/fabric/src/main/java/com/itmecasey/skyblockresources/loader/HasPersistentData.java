package com.itmecasey.skyblockresources.loader;

import net.minecraft.nbt.CompoundTag;

/** Implemented on generator block entities so Fabric saves/syncs persistent machine data without mixins. */
public interface HasPersistentData {
	CompoundTag skyblock$persistentData();
}
