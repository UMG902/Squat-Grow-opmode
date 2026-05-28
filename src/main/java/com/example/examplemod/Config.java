package com.example.examplemod;

import net.neoforged.neoforge.common.ModConfigSpec;

public class Config {

    public static final ModConfigSpec SPEC;

    public static final ModConfigSpec.BooleanValue ENABLED;
    public static final ModConfigSpec.IntValue TICKS_BETWEEN_ACTIVATIONS;

    static {

        ModConfigSpec.Builder builder = new ModConfigSpec.Builder();

        ENABLED = builder
                .comment("Enable Squat Grow OP Mode")
                .define("enabled", true);

        TICKS_BETWEEN_ACTIVATIONS = builder
                .comment("Ticks between activations. 1 = every tick")
                .defineInRange("ticksBetweenActivations", 1, 1, 1200);

        SPEC = builder.build();
    }
}