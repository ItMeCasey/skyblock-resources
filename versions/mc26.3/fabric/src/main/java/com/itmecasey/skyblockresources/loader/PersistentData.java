package com.itmecasey.skyblockresources.loader;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.block.entity.BlockEntity;

/** Machine persistent NBT helper on Fabric: backed directly by {@link HasPersistentData}. */
public final class PersistentData {
	private PersistentData() {
	}

	public static CompoundTag of(BlockEntity entity) {
		if (entity instanceof HasPersistentData holder) {
			return holder.skyblock$persistentData();
		}
		return new CompoundTag();
	}
}
