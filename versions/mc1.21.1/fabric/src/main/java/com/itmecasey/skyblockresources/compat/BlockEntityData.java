package com.itmecasey.skyblockresources.compat;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.block.entity.BlockEntity;

import com.itmecasey.skyblockresources.loader.HasPersistentData;

/** Machine persistent NBT helper on Fabric: backed directly by {@link HasPersistentData}. */
public final class BlockEntityData {
	private BlockEntityData() {
	}

	public static CompoundTag of(BlockEntity entity) {
		if (entity instanceof HasPersistentData holder) {
			return holder.skyblock$persistentData();
		}
		return new CompoundTag();
	}
}
