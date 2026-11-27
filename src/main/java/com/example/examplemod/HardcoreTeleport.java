
package com.example.examplemod;

import com.mojang.brigadier.arguments.DoubleArgumentType;
import net.minecraft.commands.Commands;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.event.RegisterCommandsEvent;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;

@Mod("examplemod")
public class HardcoreTeleport {

    public HardcoreTeleport() {
    NeoForge.EVENT_BUS.register(this);
}

    @SubscribeEvent
    public static void onRegisterCommands(RegisterCommandsEvent event) {

        event.getDispatcher().register(
            Commands.literal("hardcoretp")
                .requires(source -> true)
                .then(Commands.argument("x", DoubleArgumentType.doubleArg())
                    .then(Commands.argument("y", DoubleArgumentType.doubleArg())
                        .then(Commands.argument("z", DoubleArgumentType.doubleArg())
                            .executes(context -> {

                                ServerPlayer player =
                                    context.getSource().getPlayerOrException();

                                double x = DoubleArgumentType.getDouble(context, "x");
                                double y = DoubleArgumentType.getDouble(context, "y");
                                double z = DoubleArgumentType.getDouble(context, "z");

                                player.teleportTo(x, y, z);

                                return 1;
                            })
                        )
                    )
                )
        );
    }
}
