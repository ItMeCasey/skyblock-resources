package com.itmecasey.skyblockresources.network;

import java.util.ArrayList;
import java.util.List;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraftforge.network.ChannelBuilder;
import net.minecraftforge.network.PacketDistributor;
import net.minecraftforge.network.SimpleChannel;

import com.itmecasey.skyblockresources.SkyblockResourcesMod;
import com.itmecasey.skyblockresources.init.SkyblockResourcesModRecipeTypes;

/**
 * The mod's network channel on Forge: the saved-data sync that the machines' variables use, and the sync of this mod's
 * recipe types to clients (NeoForge's {@code OnDatapackSyncEvent.sendRecipes}, which Forge does not have).
 */
public final class ForgeNetwork {
	private static SimpleChannel channel;

	private ForgeNetwork() {
	}

	/** Builds the channel. Forge wants channels made while mods load, so the mod constructor calls this. */
	public static void register() {
		channel = ChannelBuilder.named(Identifier.fromNamespaceAndPath(SkyblockResourcesMod.MODID, "main")).networkProtocolVersion(1).simpleChannel()
				.play()
				.clientbound()
				.addMain(SkyblockResourcesModVariables.SavedDataSyncMessage.class,
						StreamCodec.ofMember(SkyblockResourcesModVariables.SavedDataSyncMessage::write, SkyblockResourcesModVariables.SavedDataSyncMessage::read),
						(message, context) -> SkyblockResourcesModVariables.SavedDataSyncMessage.handleData(message))
				.addMain(RecipeSyncMessage.class, StreamCodec.ofMember(RecipeSyncMessage::write, RecipeSyncMessage::read),
						(message, context) -> SkyblockResourcesModRecipeTypes.RecipeSync.receive(message.recipes()))
				.build();
	}

	public static void sendToPlayer(ServerPlayer player, Object message) {
		channel.send(message, PacketDistributor.PLAYER.with(player));
	}

	public static void sendToAll(Object message) {
		channel.send(message, PacketDistributor.ALL.noArg());
	}

	public static void sendToDimension(net.minecraft.server.level.ServerLevel level, Object message) {
		channel.send(message, PacketDistributor.DIMENSION.with(level.dimension()));
	}

	/** This mod's recipes (all four types), sent to a client so it can look them up without the server's recipe manager. */
	public record RecipeSyncMessage(List<RecipeHolder<?>> recipes) {
		public void write(RegistryFriendlyByteBuf buffer) {
			buffer.writeVarInt(recipes.size());
			for (RecipeHolder<?> holder : recipes) {
				RecipeHolder.STREAM_CODEC.encode(buffer, holder);
			}
		}

		public static RecipeSyncMessage read(RegistryFriendlyByteBuf buffer) {
			int count = buffer.readVarInt();
			List<RecipeHolder<?>> recipes = new ArrayList<>(count);
			for (int i = 0; i < count; i++) {
				recipes.add(RecipeHolder.STREAM_CODEC.decode(buffer));
			}
			return new RecipeSyncMessage(recipes);
		}
	}
}
