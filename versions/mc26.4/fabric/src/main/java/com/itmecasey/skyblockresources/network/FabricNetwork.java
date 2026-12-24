package com.itmecasey.skyblockresources.network;

import java.util.ArrayList;
import java.util.List;

import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.PlayerLookup;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.crafting.RecipeHolder;

import com.itmecasey.skyblockresources.SkyblockResourcesMod;
import com.itmecasey.skyblockresources.init.SkyblockResourcesModRecipeTypes;

/** Mod networking on Fabric 26.x: saved-data sync and recipe sync payloads. */
public final class FabricNetwork {
	private FabricNetwork() {
	}

	public static void registerCommon() {
		PayloadTypeRegistry.clientboundPlay().register(SkyblockResourcesModVariables.SavedDataSyncMessage.TYPE,
				SkyblockResourcesModVariables.SavedDataSyncMessage.STREAM_CODEC);
		PayloadTypeRegistry.clientboundPlay().register(RecipeSyncPayload.TYPE, RecipeSyncPayload.STREAM_CODEC);
	}

	public static void registerClient() {
		ClientPlayNetworking.registerGlobalReceiver(SkyblockResourcesModVariables.SavedDataSyncMessage.TYPE,
				(payload, context) -> context.client().execute(() -> SkyblockResourcesModVariables.SavedDataSyncMessage.handleData(payload)));
		ClientPlayNetworking.registerGlobalReceiver(RecipeSyncPayload.TYPE,
				(payload, context) -> context.client().execute(() -> SkyblockResourcesModRecipeTypes.RecipeSync.receive(payload.recipes())));
	}

	public static void sendToPlayer(ServerPlayer player, CustomPacketPayload payload) {
		ServerPlayNetworking.send(player, payload);
	}

	public static void sendToAll(MinecraftServer server, CustomPacketPayload payload) {
		for (ServerPlayer player : PlayerLookup.all(server)) {
			ServerPlayNetworking.send(player, payload);
		}
	}

	public static void sendToDimension(ServerLevel level, CustomPacketPayload payload) {
		for (ServerPlayer player : level.players()) {
			ServerPlayNetworking.send(player, payload);
		}
	}

	/** This mod's recipes (all four types), sent to a client so it can look them up without the server's recipe manager. */
	public record RecipeSyncPayload(List<RecipeHolder<?>> recipes) implements CustomPacketPayload {
		public static final Type<RecipeSyncPayload> TYPE = new Type<>(Identifier.fromNamespaceAndPath(SkyblockResourcesMod.MODID, "recipe_sync"));
		public static final StreamCodec<RegistryFriendlyByteBuf, RecipeSyncPayload> STREAM_CODEC = StreamCodec.of(
				(buffer, payload) -> payload.write(buffer),
				RecipeSyncPayload::read);

		@Override
		public Type<RecipeSyncPayload> type() {
			return TYPE;
		}

		public void write(RegistryFriendlyByteBuf buffer) {
			buffer.writeVarInt(recipes.size());
			for (RecipeHolder<?> holder : recipes) {
				RecipeHolder.STREAM_CODEC.encode(buffer, holder);
			}
		}

		public static RecipeSyncPayload read(RegistryFriendlyByteBuf buffer) {
			int count = buffer.readVarInt();
			List<RecipeHolder<?>> recipes = new ArrayList<>(count);
			for (int i = 0; i < count; i++) {
				recipes.add(RecipeHolder.STREAM_CODEC.decode(buffer));
			}
			return new RecipeSyncPayload(recipes);
		}
	}
}
