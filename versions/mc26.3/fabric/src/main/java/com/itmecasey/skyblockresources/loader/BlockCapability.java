package com.itmecasey.skyblockresources.loader;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.Level;

import org.jspecify.annotations.Nullable;

/** Block lookup descriptor bridging to Fabric Transfer API storages. */
@FunctionalInterface
public interface BlockCapability<T> {
	@Nullable
	T find(Level level, BlockPos pos, @Nullable Direction side);
}
