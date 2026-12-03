package jp.ngt.ngtlib;

import com.mojang.logging.LogUtils;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import org.slf4j.Logger;

/**
 * NGTLib entry point (NeoForge 26.3 port of KaizPatchX).
 * The 1.7.10 original is kept in legacy-1.7.10/ for reference while porting.
 */
@Mod(NGTCore.MODID)
public final class NGTCore {
    public static final String MODID = "ngtlib";
    public static final Logger LOGGER = LogUtils.getLogger();

    public NGTCore(IEventBus modEventBus, ModContainer modContainer) {
        modEventBus.addListener(this::commonSetup);
    }

    private void commonSetup(FMLCommonSetupEvent event) {
        LOGGER.info("NGTLib (KaizPatchX NeoForge port) loaded");
    }
}
