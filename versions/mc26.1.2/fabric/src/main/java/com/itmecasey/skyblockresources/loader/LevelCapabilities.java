package com.itmecasey.skyblockresources.loader;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.Level;

import org.jspecify.annotations.Nullable;

/** Looks up a {@link BlockCapability} at a world position and face on Fabric. */
public final class LevelCapabilities {
	private LevelCapabilities() {
	}

	@Nullable
	public static <T> T get(Level level, BlockCapability<T> capability, BlockPos pos, @Nullable Direction side) {
		return capability.find(level, pos, side);
	}
}
