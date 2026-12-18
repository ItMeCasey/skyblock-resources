package com.itmecasey.skyblockresources;

import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.TickTask;
import net.minecraft.world.entity.player.Player;

import com.itmecasey.skyblockresources.command.ClearDisplayItemsCommand;
import com.itmecasey.skyblockresources.configuration.ConfigurationConfiguration;
import com.itmecasey.skyblockresources.init.SkyblockResourcesModBlockEntities;
import com.itmecasey.skyblockresources.init.SkyblockResourcesModBlocks;
import com.itmecasey.skyblockresources.init.SkyblockResourcesModItems;
import com.itmecasey.skyblockresources.init.SkyblockResourcesModRecipeTypes;
import com.itmecasey.skyblockresources.init.SkyblockResourcesModTabs;
import com.itmecasey.skyblockresources.network.FabricNetwork;
import com.itmecasey.skyblockresources.network.SkyblockResourcesModVariables;

import org.jspecify.annotations.Nullable;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

import it.unimi.dsi.fastutil.ints.IntObjectImmutablePair;
import it.unimi.dsi.fastutil.ints.IntObjectPair;

public class SkyblockResourcesMod implements ModInitializer {
	public static final Logger LOGGER = LogManager.getLogger(SkyblockResourcesMod.class);
	public static final String MODID = "skyblock_resources";

	private static final Queue<IntObjectPair<Runnable>> workToBeScheduled = new ConcurrentLinkedQueue<>();
	private static final PriorityQueue<TickTask> workQueue = new PriorityQueue<>(Comparator.comparingInt(TickTask::getTick));
	private static volatile Thread serverThread;
	private static Object minecraft;
	private static MethodHandle playerHandle;

	@Override
	public void onInitialize() {
		com.itmecasey.skyblockresources.script.ModJsBridge.install();
		ConfigurationConfiguration.load();
		SkyblockResourcesModBlocks.register();
		SkyblockResourcesModBlockEntities.register();
		SkyblockResourcesModItems.register();
		SkyblockResourcesModTabs.register();
		SkyblockResourcesModRecipeTypes.register();
		FabricNetwork.registerCommon();
		SkyblockResourcesModVariables.registerEvents();
		ServerLifecycleEvents.SYNC_DATA_PACK_CONTENTS.register((player, joined) -> SkyblockResourcesModRecipeTypes.syncToPlayer(player));
		ServerLifecycleEvents.SERVER_STARTING.register(server -> serverThread = Thread.currentThread());
		ServerLifecycleEvents.SERVER_STOPPED.register(server -> {
			serverThread = null;
			workToBeScheduled.clear();
			workQueue.clear();
		});
		ServerTickEvents.END_SERVER_TICK.register(SkyblockResourcesMod::tick);
		CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> ClearDisplayItemsCommand.register(dispatcher));
		if (Boolean.getBoolean("skyblock.selftest")) {
			try {
				Class.forName("com.itmecasey.skyblockresources.gametest.HeadlessSelfTest").getMethod("register").invoke(null);
			} catch (ReflectiveOperationException e) {
				throw new RuntimeException("Failed to register HeadlessSelfTest", e);
			}
		}
	}

	public static void queueServerWork(int delay, Runnable action) {
		if (serverThread != null && Thread.currentThread() == serverThread)
			workToBeScheduled.add(new IntObjectImmutablePair<>(delay, action));
	}

	private static void tick(MinecraftServer server) {
		serverThread = Thread.currentThread();
		int currentTick = server.getTickCount();
		IntObjectPair<Runnable> work;
		while ((work = workToBeScheduled.poll()) != null) {
			workQueue.add(new TickTask(currentTick + work.leftInt(), work.right()));
		}
		while (!workQueue.isEmpty() && currentTick >= workQueue.peek().getTick()) {
			workQueue.poll().run();
		}
	}

	@Nullable
	public static Player clientPlayer() {
		if (FabricLoader.getInstance().getEnvironmentType() != EnvType.CLIENT)
			return null;
		try {
			if (minecraft == null || playerHandle == null) {
				Class<?> minecraftClass = Class.forName("net.minecraft.client.Minecraft");
				minecraft = MethodHandles.publicLookup().findStatic(minecraftClass, "getInstance", MethodType.methodType(minecraftClass)).invoke();
				playerHandle = MethodHandles.publicLookup().findGetter(minecraftClass, "player", Class.forName("net.minecraft.client.player.LocalPlayer"));
			}
			return (Player) playerHandle.invoke(minecraft);
		} catch (Throwable e) {
			LOGGER.error("Failed to get client player", e);
			return null;
		}
	}
}
