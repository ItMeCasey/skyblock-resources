package com.itmecasey.skyblockresources.init;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.crafting.*;

import com.itmecasey.skyblockresources.SkyblockResourcesMod;
import com.itmecasey.skyblockresources.loader.RecipeLookup;
import com.itmecasey.skyblockresources.loader.RegistryEntry;
import com.itmecasey.skyblockresources.network.FabricNetwork;
import com.itmecasey.skyblockresources.recipe.CropDropsRecipe;
import com.itmecasey.skyblockresources.recipe.ResourceGeneratorRecipe;
import com.itmecasey.skyblockresources.recipe.SoilTypeRecipe;
import com.itmecasey.skyblockresources.recipe.TreeDropsRecipe;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public class SkyblockResourcesModRecipeTypes {
	private static List<RecipeHolder<?>> clientRecipes = null;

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
	}

	private static <T extends Recipe<?>> RegistryEntry<RecipeType<T>> recipeType(String registryName) {
		Identifier id = Identifier.fromNamespaceAndPath(SkyblockResourcesMod.MODID, registryName);
		RecipeType<T> type = Registry.register(BuiltInRegistries.RECIPE_TYPE, id, new RecipeType<T>() {
			@Override
			public String toString() {
				return registryName;
			}
		});
		return new RegistryEntry<>(id, type);
	}

	private static <T extends Recipe<?>> RegistryEntry<RecipeSerializer<T>> recipeSerializer(String name, RecipeSerializer<T> serializer) {
		Identifier id = Identifier.fromNamespaceAndPath(SkyblockResourcesMod.MODID, name);
		return new RegistryEntry<>(id, Registry.register(BuiltInRegistries.RECIPE_SERIALIZER, id, serializer));
	}

	/** Sends this mod's recipes to a player on join or datapack reload. */
	public static void syncToPlayer(ServerPlayer player) {
		ServerLevel level = player.level().getServer().overworld();
		RecipeMap map = RecipeLookup.recipeMap(level.recipeAccess());
		List<RecipeHolder<?>> holders = new ArrayList<>();
		holders.addAll(map.byType(RESOURCE_GENERATOR_TYPE.get()));
		holders.addAll(map.byType(TREE_DROPS_TYPE.get()));
		holders.addAll(map.byType(SOIL_TYPE_TYPE.get()));
		holders.addAll(map.byType(CROP_DROPS_TYPE.get()));
		FabricNetwork.sendToPlayer(player, new FabricNetwork.RecipeSyncPayload(holders));
	}

	@SuppressWarnings("unchecked")
	public static <I extends RecipeInput, R extends Recipe<I>> Stream<RecipeHolder<R>> getRecipes(RecipeType<R> recipeType) {
		if (clientRecipes != null) {
			List<RecipeHolder<?>> list = clientRecipes;
			return list.stream().filter(holder -> holder.value().getType() == recipeType).map(holder -> (RecipeHolder<R>) holder);
		}
		return Stream.empty();
	}

	public static class RecipeSync {
		public static void receive(List<RecipeHolder<?>> recipes) {
			clientRecipes = List.copyOf(recipes);
		}

		public static void clear() {
			clientRecipes = null;
		}
	}
}
