package jp.naraku.kabeyamod;

import com.mojang.logging.LogUtils;
import jp.naraku.kabeyamod.registry.ModBlocks;
import jp.naraku.kabeyamod.registry.ModItems;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

import org.slf4j.Logger;

@Mod(Kabeyamod.MOD_ID)
public class Kabeyamod {

    public static final String MOD_ID = "kabeyamod";

    private static final Logger LOGGER = LogUtils.getLogger();

    public Kabeyamod() {

        IEventBus modEventBus =
                FMLJavaModLoadingContext.get().getModEventBus();

        ModItems.ITEMS.register(modEventBus);
        ModBlocks.BLOCKS.register(modEventBus);
    }


}