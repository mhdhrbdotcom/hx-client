package dev.hx;

import com.mojang.brigadier.arguments.StringArgumentType;
import dev.hx.modules.AutoEat;
import dev.hx.modules.AutoSprint;
import dev.hx.modules.AutoTotem;
import dev.hx.modules.AutoWalk;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandManager;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.network.chat.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class HxClient implements ClientModInitializer {
    public static final Logger LOGGER = LoggerFactory.getLogger("hx-client");
    public static final ModuleManager MODULES = new ModuleManager();

    @Override
    public void onInitializeClient() {
        MODULES.register(new AutoSprint(), new AutoTotem(), new AutoEat(), new AutoWalk());
        ClientTickEvents.END_CLIENT_TICK.register(MODULES::tick);

        ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) ->
            dispatcher.register(ClientCommandManager.literal("hx")
                .then(ClientCommandManager.literal("list").executes(ctx -> {
                    StringBuilder sb = new StringBuilder("Moduly: ");
                    for (Module m : MODULES.all()) sb.append(m.name()).append(m.enabled() ? " [ON]  " : " [off]  ");
                    ctx.getSource().sendFeedback(Component.literal(sb.toString()));
                    return 1;
                }))
                .then(ClientCommandManager.literal("toggle")
                    .then(ClientCommandManager.argument("modul", StringArgumentType.word())
                        .suggests((c, b) -> {
                            MODULES.all().forEach(m -> b.suggest(m.name()));
                            return b.buildFuture();
                        })
                        .executes(ctx -> {
                            String n = StringArgumentType.getString(ctx, "modul");
                            var found = MODULES.find(n);
                            if (found.isEmpty()) {
                                ctx.getSource().sendFeedback(Component.literal("Nie ma modulu: " + n));
                                return 0;
                            }
                            found.get().toggle();
                            ctx.getSource().sendFeedback(Component.literal(
                                found.get().name() + (found.get().enabled() ? " wlaczony" : " wylaczony")));
                            return 1;
                        })))));
    }
}
