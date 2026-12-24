package com.itmecasey.skyblockresources.loader;

import java.util.List;

import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.Ingredient;

/** NeoForge adds {@code Ingredient.getValues()}; elsewhere the items it accepts are looked up in the registry. */
public final class IngredientValues {
	private IngredientValues() {
	}

	public static List<Holder<Item>> of(Ingredient ingredient) {
		return BuiltInRegistries.ITEM.listElements().filter(ingredient::acceptsItem).<Holder<Item>>map(item -> item).toList();
	}
}
