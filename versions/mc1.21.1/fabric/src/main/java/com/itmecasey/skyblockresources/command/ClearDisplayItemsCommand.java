package com.itmecasey.skyblockresources.command;

import com.mojang.brigadier.CommandDispatcher;

import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;

import com.itmecasey.skyblockresources.compat.FakePlayers;
import com.itmecasey.skyblockresources.procedures.GeneratorBlockDestroyedByExplosionProcedure;

public class ClearDisplayItemsCommand {
	public static void register() {
		CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> registerCommand(dispatcher));
	}

	private static void registerCommand(CommandDispatcher<CommandSourceStack> dispatcher) {
		dispatcher.register(Commands.literal("cleardisplayitems").requires(source -> source.hasPermission(2))
				.executes(arguments -> {
					Level world = arguments.getSource().getLevel();
					double x = arguments.getSource().getPosition().x;
					double y = arguments.getSource().getPosition().y;
					double z = arguments.getSource().getPosition().z;
					Entity entity = arguments.getSource().getEntity();
					if (entity == null && world instanceof ServerLevel _servLevel)
						entity = FakePlayers.getMinecraft(_servLevel);

					GeneratorBlockDestroyedByExplosionProcedure.execute(world, x, y, z);
					return 0;
				}));
	}
}
