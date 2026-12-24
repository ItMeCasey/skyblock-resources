package com.itmecasey.skyblockresources.recipe;

import org.jetbrains.annotations.NotNull;

import com.itmecasey.skyblockresources.loader.FluidStack;

import net.minecraft.client.Minecraft;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ItemStack;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.RegistryFriendlyByteBuf;

import com.itmecasey.skyblockresources.init.SkyblockResourcesModRecipeTypes;

import java.util.Arrays;
import java.util.List;

import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.Codec;

public record TreeDropsRecipe(Ingredient saplingItemInput, Ingredient soilItemInput, Ingredient generatorItemInput, ItemStackTemplate outputsTreeDropsOutput, double durationNumberOutput, List<DropEntry> drops) implements Recipe<RecipeInput> {
	@Override
	public @NotNull RecipeSerializer<? extends Recipe<RecipeInput>> getSerializer() {
		return SkyblockResourcesModRecipeTypes.TREE_DROPS_SERIALIZER.get();
	}

	@Override
	public @NotNull RecipeType<? extends Recipe<RecipeInput>> getType() {
		return SkyblockResourcesModRecipeTypes.TREE_DROPS_TYPE.get();
	}

	public @NotNull List<ItemStack> getSaplingResults(String output) {
		List<ItemStack> list = RecipeUtils.collectMatchingStacks(Arrays.asList(saplingItemInput, soilItemInput, generatorItemInput), stack -> RecipeUtils.isSapling(stack) && !RecipeUtils.getTreeDropEntries(Minecraft.getInstance().level, stack).isEmpty());
		if (list.isEmpty() && output.equals("outputs")) {
			ItemStack outputStack = outputsTreeDropsOutput.create();
			if (!outputStack.isEmpty() && outputStack.getItem() != Items.AIR)
				list.add(outputStack);
		}
		return list;
	}

	public @NotNull ItemStack getSaplingResult(String output) {
		List<ItemStack> list = getSaplingResults(output);
		return list.isEmpty() ? ItemStack.EMPTY : list.get(0);
	}

	public @NotNull List<ItemStack> getCropResults(String output) {
		return RecipeUtils.collectMatchingStacks(Arrays.asList(saplingItemInput, soilItemInput, generatorItemInput), stack -> RecipeUtils.isCropOrSeed(stack) && !RecipeUtils.getCropDropEntries(Minecraft.getInstance().level, stack).isEmpty());
	}

	public @NotNull ItemStack getCropResult(String output) {
		List<ItemStack> list = getCropResults(output);
		return list.isEmpty() ? ItemStack.EMPTY : list.get(0);
	}

	public @NotNull List<ItemStack> getSpawnEggResults(String output) {
		return RecipeUtils.collectMatchingStacks(Arrays.asList(saplingItemInput, soilItemInput, generatorItemInput), stack -> RecipeUtils.isSpawnEgg(stack));
	}

	public @NotNull ItemStack getSpawnEggResult(String output) {
		List<ItemStack> list = getSpawnEggResults(output);
		return list.isEmpty() ? ItemStack.EMPTY : list.get(0);
	}

	public @NotNull ItemStack getItemStackResult(String output) {
		ItemStack sapling = getSaplingResult(output);
		if (!sapling.isEmpty()) {
			return sapling;
		}
		ItemStack crop = getCropResult(output);
		if (!crop.isEmpty()) {
			return crop;
		}
		ItemStack entityDrop = getSpawnEggResult(output);
		if (!entityDrop.isEmpty()) {
			return entityDrop;
		}
		return ItemStack.EMPTY;
	}

	public @NotNull FluidStack getFluidStackResult(String output) {
		return FluidStack.EMPTY;
	}

	public boolean getBooleanResult(String output) {
		return false;
	}

	public double getDoubleResult(String output) {
		if (output.equals("duration")) {
			return durationNumberOutput;
		}
		return 0.0d;
	}

	public @NotNull String getStringResult(String output) {
		return "";
	}

	public boolean getBooleanInput(String input) {
		return false;
	}

	public double getDoubleInput(String input) {
		if (input.equals("sapling") || input.equals("sapling_count") || input.equals("count") || input.equals("amount")) {
			return (double) RecipeUtils.getItemStacks(saplingItemInput).stream().mapToInt(ItemStack::getCount).findFirst().orElse(1);
		}
		if (input.equals("soil") || input.equals("soil_count") || input.equals("count") || input.equals("amount")) {
			return (double) RecipeUtils.getItemStacks(soilItemInput).stream().mapToInt(ItemStack::getCount).findFirst().orElse(1);
		}
		if (input.equals("generator") || input.equals("generator_count") || input.equals("count") || input.equals("amount")) {
			return (double) RecipeUtils.getItemStacks(generatorItemInput).stream().mapToInt(ItemStack::getCount).findFirst().orElse(1);
		}
		return 0.0d;
	}

	public @NotNull String getStringInput(String input) {
		return "";
	}

	public static final MapCodec<TreeDropsRecipe> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(Ingredient.CODEC.fieldOf("sapling").forGetter(TreeDropsRecipe::saplingItemInput),
			Ingredient.CODEC.fieldOf("soil").forGetter(TreeDropsRecipe::soilItemInput), Ingredient.CODEC.fieldOf("generator").forGetter(TreeDropsRecipe::generatorItemInput),
			ItemStackTemplate.CODEC.fieldOf("outputs").forGetter(TreeDropsRecipe::outputsTreeDropsOutput), Codec.DOUBLE.optionalFieldOf("duration", 1200d).forGetter(TreeDropsRecipe::durationNumberOutput),
			DropEntry.CODEC.listOf().optionalFieldOf("drops", List.of()).forGetter(TreeDropsRecipe::drops)).apply(instance, TreeDropsRecipe::new));
	public static final StreamCodec<RegistryFriendlyByteBuf, TreeDropsRecipe> STREAM_CODEC = ByteBufCodecs.fromCodecWithRegistries(CODEC.codec());
	public static final RecipeSerializer<TreeDropsRecipe> SERIALIZER = new RecipeSerializer<>(CODEC, STREAM_CODEC);

	@Override
	public boolean matches(@NotNull RecipeInput pContainer, @NotNull Level level) {
		return false;
	}

	@Override
	public ItemStack assemble(@NotNull RecipeInput input) {
		return ItemStack.EMPTY;
	}

	@Override
	public String group() {
		return "";
	}

	@Override
	public boolean showNotification() {
		return false;
	}

	/** Runs in a generator, not on a crafting grid, so the recipe book has nothing to place. */
	@Override
	public boolean isSpecial() {
		return true;
	}

	@Override
	public PlacementInfo placementInfo() {
		return PlacementInfo.NOT_PLACEABLE;
	}

	@Override
	public RecipeBookCategory recipeBookCategory() {
		return RecipeBookCategories.CRAFTING_MISC;
	}
}