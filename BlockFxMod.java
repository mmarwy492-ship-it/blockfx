package com.example.blockfx;

import com.mojang.brigadier.arguments.StringArgumentType;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.minecraft.command.CommandSource;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;

import java.util.Arrays;

import static net.minecraft.server.command.CommandManager.argument;
import static net.minecraft.server.command.CommandManager.literal;

public class BlockFxMod implements ModInitializer {
    public static volatile FxTheme theme = FxTheme.RAINBOW;
    public static volatile boolean enabled = true;

    @Override
    public void onInitialize() {
        PlayerBlockBreakEvents.AFTER.register((world, player, pos, state, be) -> {
            if (enabled && world instanceof ServerWorld sw) FxEffects.blockBreak(sw, pos, state, theme);
        });

        ServerLivingEntityEvents.ALLOW_DAMAGE.register((entity, source, amount) -> {
            if (enabled && source.getAttacker() instanceof PlayerEntity
                    && entity.getWorld() instanceof ServerWorld sw) {
                FxEffects.hit(sw, entity, theme);
            }
            return true;
        });

        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) ->
            dispatcher.register(literal("blockfx")
                .then(literal("toggle").executes(ctx -> {
                    enabled = !enabled;
                    ctx.getSource().sendFeedback(() -> Text.literal("BlockFX: " + (enabled ? "ON" : "OFF")), false);
                    return 1;
                }))
                .then(literal("theme").then(argument("name", StringArgumentType.word())
                    .suggests((c, b) -> CommandSource.suggestMatching(
                        Arrays.stream(FxTheme.values()).map(t -> t.id), b))
                    .executes(ctx -> {
                        FxTheme t = FxTheme.byName(StringArgumentType.getString(ctx, "name"));
                        if (t == null) {
                            ctx.getSource().sendError(Text.literal("Unknown theme. Try: rainbow galaxy sakura fire ice soul"));
                            return 0;
                        }
                        theme = t;
                        ctx.getSource().sendFeedback(() -> Text.literal("Theme set to " + t.id), false);
                        return 1;
                    })))));
    }
    }
