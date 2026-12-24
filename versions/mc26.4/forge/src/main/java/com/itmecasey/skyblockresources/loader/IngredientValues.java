package com.itmecasey.skyblockresources.loader;

import java.util.List;

import net.minecraft.core.Holder;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.Ingredient;

/** NeoForge adds {@code Ingredient.getValues()}; elsewhere {@code items()} is the only call that lists them. */
public final class IngredientValues {
	private IngredientValues() {
	}

	@SuppressWarnings("deprecation") // Minecraft has no other call that lists the items an ingredient accepts
	public static List<Holder<Item>> of(Ingredient ingredient) {
		return ingredient.items().toList();
	}
}
