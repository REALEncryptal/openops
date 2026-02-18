package com.encryptal.openops;

import net.minecraft.commands.CommandSourceStack;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.CommandEvent;

public class CommandEventHandler {

    @SubscribeEvent
    public void onCommand(CommandEvent event) {
        CommandSourceStack source = event.getParseResults().getContext().getSource();
        ServerPlayer player = source.getPlayer();

        if (player == null) {
            return;
        }

        if (!player.hasPermissions(2)) {
            return;
        }

        String playerName = player.getGameProfile().getName();
        String command = event.getParseResults().getReader().getString();
        String dimension = player.level().dimension().location().toString();

        if (Config.LOG_TO_CONSOLE.getAsBoolean()) {
            OpenOPs.LOGGER.info("[OpenOPs] {} executed: /{} in {}", playerName, command, dimension);
        }

        DiscordWebhook.send(playerName, command, dimension);
    }
}
