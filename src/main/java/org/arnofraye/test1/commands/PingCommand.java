package org.arnofraye.test1.commands;

import net.kyori.adventure.identity.Identity;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.spongepowered.api.command.Command;
import org.spongepowered.api.command.CommandResult;
import org.spongepowered.api.event.Listener;
import org.spongepowered.api.event.lifecycle.RegisterCommandEvent;

public class PingCommand {

    public static Command.Parameterized build() {

        return Command.builder().permission("test1.comand.ping").executor(ctx -> {
            ctx.sendMessage(Identity.nil(), Component.text("Pong!", NamedTextColor.AQUA));
            return CommandResult.success();
        }).build();
    }
}
