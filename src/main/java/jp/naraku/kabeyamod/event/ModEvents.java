package jp.naraku.kabeyamod.event;

import jp.naraku.kabeyamod.Kabeyamod;
import jp.naraku.kabeyamod.registry.ModItems;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = Kabeyamod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class ModEvents {

    @SubscribeEvent
    public static void buildCreativeTabs(BuildCreativeModeTabContentsEvent event) {

        if (event.getTabKey() == CreativeModeTabs.INGREDIENTS) {
            event.accept(ModItems.KABEYA_INGOT);
            event.accept(ModItems.KABEYA_DUST);
            event.accept(ModItems.KABEYA_BLOCK);
            event.accept(ModItems.KABEYA_ORE);
            event.accept(ModItems.DEEPSLATE_KABEYA_ORE);
        }
    }
}