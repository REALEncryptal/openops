package com.encryptal.openops;

import net.neoforged.neoforge.common.ModConfigSpec;

public class Config {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    public static final ModConfigSpec.ConfigValue<String> WEBHOOK_URL = BUILDER
            .comment("Discord webhook URL to send operator command logs to. Leave empty to disable.")
            .define("webhookUrl", "");

    public static final ModConfigSpec.BooleanValue LOG_TO_CONSOLE = BUILDER
            .comment("Whether to also log operator commands to the server console")
            .define("logToConsole", true);

    static final ModConfigSpec SPEC = BUILDER.build();
}
