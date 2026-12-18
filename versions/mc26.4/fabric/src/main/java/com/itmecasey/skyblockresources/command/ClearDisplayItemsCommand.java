package com.itmecasey.skyblockresources.command;

import com.mojang.brigadier.CommandDispatcher;

import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.world.level.Level;

import com.itmecasey.skyblockresources.procedures.GeneratorBlockDestroyedByExplosionProcedure;

public final class ClearDisplayItemsCommand {
	private ClearDisplayItemsCommand() {
	}

	public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
		dispatcher.register(Commands.literal("cleardisplayitems").requires(Commands.hasPermission(new net.minecraft.server.permissions.PermissionCheck.Require(net.minecraft.server.permissions.Permissions.COMMANDS_GAMEMASTER)))
				.executes(arguments -> {
					Level world = arguments.getSource().getLevel();
					double x = arguments.getSource().getPosition().x();
					double y = arguments.getSource().getPosition().y();
					double z = arguments.getSource().getPosition().z();
					GeneratorBlockDestroyedByExplosionProcedure.execute(world, x, y, z);
					return 0;
				}));
	}
}
