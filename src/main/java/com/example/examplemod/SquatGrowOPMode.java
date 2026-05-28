package com.example.examplemod;

import dev.wuffs.squatgrow.SquatAction;
import net.minecraft.world.entity.player.Player;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.ModContainer;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

@Mod(SquatGrowOPMode.MODID)
public class SquatGrowOPMode {

    public static final String MODID = "squatgrowopmode";

    public SquatGrowOPMode(ModContainer container) {
        container.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

    @EventBusSubscriber(modid = MODID)
    public static class Events {

        @SubscribeEvent
        public static void onPlayerTick(PlayerTickEvent.Post event) {

            Player player = event.getEntity();

            if (player.level().isClientSide()) {
                return;
            }

            if (!Config.ENABLED.get()) {
                return;
            }

            if (!player.isCrouching() || !player.onGround()) {
                return;
            }

            int delay = Config.TICKS_BETWEEN_ACTIVATIONS.get();

            if (player.tickCount % delay == 0) {
                try {
                    SquatAction.performAction(player.level(), player);
                } catch (Throwable ignored) {
                }
            }
        }
    }
}