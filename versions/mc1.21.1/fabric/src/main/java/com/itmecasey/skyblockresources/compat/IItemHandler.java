package com.itmecasey.skyblockresources.compat;

import net.minecraft.world.item.ItemStack;

/** Forge IItemHandler API surface over Fabric's ItemStorage on 1.21.1. */
public interface IItemHandler {
	int getSlots();

	ItemStack getStackInSlot(int slot);

	ItemStack insertItem(int slot, ItemStack stack, boolean simulate);

	ItemStack extractItem(int slot, int amount, boolean simulate);

	int getSlotLimit(int slot);
}
