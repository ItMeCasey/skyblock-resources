package com.itmecasey.skyblockresources.init;

import java.util.stream.Stream;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeInput;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;

import com.itmecasey.skyblockresources.SkyblockResourcesMod;
import com.itmecasey.skyblockresources.loader.RegistryEntry;
import com.itmecasey.skyblockresources.recipe.CropDropsRecipe;
import com.itmecasey.skyblockresources.recipe.ResourceGeneratorRecipe;
import com.itmecasey.skyblockresources.recipe.SoilTypeRecipe;
import com.itmecasey.skyblockresources.recipe.TreeDropsRecipe;

public class SkyblockResourcesModRecipeTypes {
	public static final RegistryEntry<RecipeType<ResourceGeneratorRecipe>> RESOURCE_GENERATOR_TYPE = recipeType("resource_generator");
	public static final RegistryEntry<RecipeType<ResourceGeneratorRecipe>> RESOURCEGENERATOR_TYPE = RESOURCE_GENERATOR_TYPE;
	public static final RegistryEntry<RecipeType<TreeDropsRecipe>> TREE_DROPS_TYPE = recipeType("tree_drops");
	public static final RegistryEntry<RecipeType<TreeDropsRecipe>> TREEDROPS_TYPE = TREE_DROPS_TYPE;
	public static final RegistryEntry<RecipeType<SoilTypeRecipe>> SOIL_TYPE_TYPE = recipeType("soil_type");
	public static final RegistryEntry<RecipeType<SoilTypeRecipe>> SOILTYPE_TYPE = SOIL_TYPE_TYPE;
	public static final RegistryEntry<RecipeType<CropDropsRecipe>> CROP_DROPS_TYPE = recipeType("crop_drops");
	public static final RegistryEntry<RecipeType<CropDropsRecipe>> CROPDROPS_TYPE = CROP_DROPS_TYPE;
	public static final RegistryEntry<RecipeSerializer<ResourceGeneratorRecipe>> RESOURCE_GENERATOR_SERIALIZER = recipeSerializer("resource_generator", ResourceGeneratorRecipe.SERIALIZER);
	public static final RegistryEntry<RecipeSerializer<ResourceGeneratorRecipe>> RESOURCEGENERATOR_SERIALIZER = RESOURCE_GENERATOR_SERIALIZER;
	public static final RegistryEntry<RecipeSerializer<TreeDropsRecipe>> TREE_DROPS_SERIALIZER = recipeSerializer("tree_drops", TreeDropsRecipe.SERIALIZER);
	public static final RegistryEntry<RecipeSerializer<TreeDropsRecipe>> TREEDROPS_SERIALIZER = TREE_DROPS_SERIALIZER;
	public static final RegistryEntry<RecipeSerializer<SoilTypeRecipe>> SOIL_TYPE_SERIALIZER = recipeSerializer("soil_type", SoilTypeRecipe.SERIALIZER);
	public static final RegistryEntry<RecipeSerializer<SoilTypeRecipe>> SOILTYPE_SERIALIZER = SOIL_TYPE_SERIALIZER;
	public static final RegistryEntry<RecipeSerializer<CropDropsRecipe>> CROP_DROPS_SERIALIZER = recipeSerializer("crop_drops", CropDropsRecipe.SERIALIZER);
	public static final RegistryEntry<RecipeSerializer<CropDropsRecipe>> CROPDROPS_SERIALIZER = CROP_DROPS_SERIALIZER;

	public static void register() {
		// Static fields register recipe types and serializers eagerly.
	}

	private static <T extends Recipe<?>> RegistryEntry<RecipeType<T>> recipeType(String registryName) {
		ResourceLocation id = ResourceLocation.fromNamespaceAndPath(SkyblockResourcesMod.MODID, registryName);
		RecipeType<T> type = Registry.register(BuiltInRegistries.RECIPE_TYPE, id, new RecipeType<T>() {
			@Override
			public String toString() {
				return registryName;
			}
		});
		return new RegistryEntry<>(id, type);
	}

	private static <T extends Recipe<?>> RegistryEntry<RecipeSerializer<T>> recipeSerializer(String name, RecipeSerializer<T> serializer) {
		ResourceLocation id = ResourceLocation.fromNamespaceAndPath(SkyblockResourcesMod.MODID, name);
		RecipeSerializer<T> registered = Registry.register(BuiltInRegistries.RECIPE_SERIALIZER, id, serializer);
		return new RegistryEntry<>(id, registered);
	}

	/** The client's recipes of one type. 1.21.1 syncs every recipe type to the client, so no extra packet is needed. */
	public static <I extends RecipeInput, R extends Recipe<I>> Stream<RecipeHolder<R>> getRecipes(RecipeType<R> recipeType) {
		net.minecraft.client.multiplayer.ClientLevel level = net.minecraft.client.Minecraft.getInstance().level;
		if (level == null)
			return Stream.empty();
		return level.getRecipeManager().getAllRecipesFor(recipeType).stream();
	}
}
