package com.encryptal.openops;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.common.NeoForge;

@Mod(OpenOPs.MODID)
public class OpenOPs {
    public static final String MODID = "openops";
    public static final Logger LOGGER = LogUtils.getLogger();

    public OpenOPs(IEventBus ignoredModEventBus, ModContainer modContainer) {
        NeoForge.EVENT_BUS.register(new CommandEventHandler());
        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);

        LOGGER.info("OpenOPs loaded — operator commands will be logged.");
    }
}
