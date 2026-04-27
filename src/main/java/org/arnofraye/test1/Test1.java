package org.arnofraye.test1;

import com.google.inject.Inject;
import net.kyori.adventure.identity.Identity;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.LinearComponents;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.Style;
import net.kyori.adventure.text.format.TextDecoration;
import org.apache.logging.log4j.Logger;
import org.spongepowered.api.Server;
import org.spongepowered.api.command.Command;
import org.spongepowered.api.command.CommandResult;
import org.spongepowered.api.command.parameter.Parameter;
import org.spongepowered.api.event.Listener;
import org.spongepowered.api.event.lifecycle.ConstructPluginEvent;
import org.spongepowered.api.event.lifecycle.RegisterCommandEvent;
import org.spongepowered.api.event.lifecycle.StartingEngineEvent;
import org.spongepowered.api.event.lifecycle.StoppingEngineEvent;
import org.spongepowered.plugin.PluginContainer;
import org.spongepowered.plugin.builtin.jvm.Plugin;

/**
 * The main class of your Sponge plugin.
 *
 * <p>All methods are optional -- some common event registrations are included as a jumping-off point.</p>
 */
@Plugin("test1")
public class Test1 {

    private final PluginContainer container;
    private final Logger logger;

    @Inject
    Test1(final PluginContainer container, final Logger logger) {
        this.container = container;
        this.logger = logger;
    }

    @Listener
    public void onConstructPlugin(final ConstructPluginEvent event) {
        // Perform any one-time setup
        this.logger.info("Constructing test1");
    }

    @Listener
    public void onServerStarting(final StartingEngineEvent<Server> event) {
        // Any setup per-game instance. This can run multiple times when
        // using the integrated (singleplayer) server.
    }

    @Listener
    public void onServerStopping(final StoppingEngineEvent<Server> event) {
        // Any tear down per-game instance. This can run multiple times when
        // using the integrated (singleplayer) server.
    }

    @Listener
    public void onRegisterCommands(final RegisterCommandEvent<Command.Parameterized> event) {
    event.register(this.container, Command.builder().permission("test1.comand.ping").executor(ctx -> {
        ctx.sendMessage(Identity.nil(), Component.text("Pong!", NamedTextColor.AQUA));
        return CommandResult.success();
    }).build(),"ping");


        event.register(this.container, Command.builder().permission("test1.command.bonjour").executor(ctx -> {
            ctx.sendMessage(Identity.nil(), Component.text("Bonjour!", NamedTextColor.DARK_RED));
            return CommandResult.success();
        }).build(), "bonjour");

    event.register(this.container, Command.builder().permission("test1.command.serveur").executor(ctx -> {
        ctx.sendMessage(Identity.nil(), Component.text("Bienvenue Sur le serveur!", NamedTextColor.YELLOW));
        return CommandResult.success();
    }) .build(), "serveur");

    }
}
