package com.itmecasey.skyblockresources.compat;

import java.util.Map;
import java.util.UUID;
import java.util.WeakHashMap;

import com.mojang.authlib.GameProfile;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.GameType;

/** Bare, never-added ServerPlayer with no connection for headless tests and server commands on Fabric 1.20.1. */
public final class FakePlayers {
	private static final GameProfile PROFILE = new GameProfile(UUID.fromString("41C82C87-7AfB-4024-BA57-13D2C99CAE77"), "[Minecraft]");
	private static final Map<ServerLevel, ServerPlayer> CACHE = new WeakHashMap<>();

	private FakePlayers() {
	}

	public static synchronized ServerPlayer getMinecraft(ServerLevel level) {
		return CACHE.computeIfAbsent(level, l -> new ServerPlayer(l.getServer(), l, PROFILE) {
			@Override
			public void sendSystemMessage(Component message) {
			}

			@Override
			public void sendSystemMessage(Component message, boolean overlay) {
			}

			@Override
			public void displayClientMessage(Component message, boolean overlay) {
			}

			private GameType mode = GameType.SURVIVAL;

			@Override
			public boolean setGameMode(GameType gameType) {
				this.mode = gameType;
				this.getAbilities().instabuild = gameType.isCreative();
				return true;
			}

			@Override
			public boolean isSpectator() {
				return mode == GameType.SPECTATOR;
			}

			@Override
			public boolean isCreative() {
				return mode == GameType.CREATIVE;
			}
		});
	}
}
